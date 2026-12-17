package com.tomea.entity;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animation.object.PlayState;
import com.geckolib.util.GeckoLibUtil;
import com.tomea.item.TomeaItems;

import com.tomea.sound.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

// PathfinderMob gives the entity walking/pathfinding AI; GeoEntity hooks it into GeckoLib's animation system
public class TomeaGolemEntity extends PathfinderMob implements GeoEntity {
    // To avoid confusion in meaning of "lookAtNearbyPlayersGoal"
    private Goal lookAtNearbyPlayersGoal;

    // Stores separate animation progress for each spawned Tomea Golem so they don't all animate in sync
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    // Pre-builds the animation triggers (these names must match the animations inside your Blockbench .animation.json)
    protected static final RawAnimation WALK_ANIM = RawAnimation.begin().thenLoop("animation.tomea_golem.walk");
    protected static final RawAnimation IDLE_ANIM = RawAnimation.begin().thenLoop("animation.tomea_golem.idle");
    protected static final RawAnimation ATTACK_ANIM = RawAnimation.begin().thenPlay("animation.tomea_golem.attack");

    public TomeaGolemEntity(Level world) {
        this(ModEntityTypes.TOMEA_GOLEM, world);
    }

    public TomeaGolemEntity(EntityType<? extends TomeaGolemEntity> entityType, Level world) {
        super(entityType, world);
    }

    // 1. Add ATTACK_DAMAGE to createTomeaGolemAttributes():
    public static AttributeSupplier.Builder createTomeaGolemAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 50.0)       // 50 hearts like a real Iron Golem
                .add(Attributes.ATTACK_DAMAGE, 10.0)     // 5 hearts punch damage
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(Attributes.TEMPT_RANGE, 10.0)
                .add(Attributes.MOVEMENT_SPEED, 0.32);
    }

    // AI Goal priority list (0 = highest priority, 4 = lowest priority)
    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new SpinAttackGoal(this, 1.0, true));
        this.goalSelector.addGoal(2, new TemptGoal(this, 1.1, Ingredient.of(TomeaItems.TOMEA_APPLE, TomeaItems.TOMEA_COIN), false));
        this.goalSelector.addGoal(3, new RandomStrollGoal(this, 0.8));
        this.lookAtNearbyPlayersGoal = new LookAtPlayerGoal(this, Player.class, 6.0F);
        this.goalSelector.addGoal(4, this.lookAtNearbyPlayersGoal);
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));

        // Neutral AI: fights back when attacked, and hunts hostile Monsters (Zombies, Skeletons, etc.)
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Monster.class, true));
    }

    // Tells GeckoLib which animation to play every frame (5 = transition blend ticks between animations)
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>("main_controller", 5, event ->
                event.isMoving() ? event.setAndContinue(WALK_ANIM) : event.setAndContinue(IDLE_ANIM)
        ));
        controllers.add(new AnimationController<>("attack_controller", 2, event -> PlayState.STOP)
                .triggerableAnim("attack", ATTACK_ANIM));
    }

    // Gives GeckoLib access to this entity's animation cache
    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    private static class SpinAttackGoal extends MeleeAttackGoal {
        private final TomeaGolemEntity golem;
        private int spinTicks = -1;
        private int cooldownTicks = 0;
        private LivingEntity pendingTarget;

        public SpinAttackGoal(TomeaGolemEntity golem, double speedModifier, boolean followingTargetEvenIfNotSeen) {
            super(golem, speedModifier, followingTargetEvenIfNotSeen);
            this.golem = golem;
        }

        @Override
        protected void checkAndPerformAttack(LivingEntity target) {
            if (this.spinTicks < 0 && this.cooldownTicks <= 0 && this.golem.isWithinMeleeAttackRange(target) && this.golem.getSensing().hasLineOfSight(target)) {
                this.pendingTarget = target;
                this.spinTicks = 30;
                this.golem.triggerAnim("attack_controller", "attack");
            }
        }

        @Override
        public void tick() {
            super.tick();
            if (this.cooldownTicks > 0) {
                this.cooldownTicks--;
            }
            if (this.spinTicks > 0) {
                this.spinTicks--;
                if (this.spinTicks == 0) {
                    if (this.pendingTarget != null && this.pendingTarget.isAlive() && this.golem.isWithinMeleeAttackRange(this.pendingTarget)) {
                        this.golem.doHurtTarget((ServerLevel) this.golem.level(), this.pendingTarget);
                        this.golem.playSound(ModSounds.TOMEA_GOLEM_ATTACK, 1.0F, 1.0F);
                    }
                    this.pendingTarget = null;
                    this.spinTicks = -1;
                    this.cooldownTicks = 20;
                }
            }
        }
    }

    // Sounds
    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.IRON_GOLEM_STEP, 1.0F, 1.0F);
    }
    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.IRON_GOLEM_HURT;
    }
    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.IRON_GOLEM_DEATH;
    }
}
