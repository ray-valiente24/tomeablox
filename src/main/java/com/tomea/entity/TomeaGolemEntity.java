package com.tomea.entity;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;
import com.tomea.item.TomeaItems;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;

// PathfinderMob gives the entity walking/pathfinding AI; GeoEntity hooks it into GeckoLib's animation system
public class TomeaGolemEntity extends PathfinderMob implements GeoEntity {

    // Stores separate animation progress for each spawned Tomea Golem so they don't all animate in sync
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    // Pre-builds the animation triggers (these names must match the animations inside your Blockbench .animation.json)
    protected static final RawAnimation WALK_ANIM = RawAnimation.begin().thenLoop("animation.tomea_golem.walk");
    protected static final RawAnimation IDLE_ANIM = RawAnimation.begin().thenLoop("animation.tomea_golem.idle");

    public TomeaGolemEntity(Level world) {
        this(ModEntityTypes.TOMEA_GOLEM, world);
    }

    public TomeaGolemEntity(EntityType<? extends TomeaGolemEntity> entityType, Level world) {
        super(entityType, world);
    }

    // Defines base stats: 40 HP (20 hearts), 10-block tempt range, and 0.25 walking speed
    public static AttributeSupplier.Builder createTomeaGolemAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 40.0)
                .add(Attributes.TEMPT_RANGE, 10.0)
                .add(Attributes.MOVEMENT_SPEED, 0.25);
    }

    // AI Goal priority list (0 = highest priority, 4 = lowest priority)
    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this)); // Prevents drowning in water or oil
        this.goalSelector.addGoal(1, new TemptGoal(this, 1.1, Ingredient.of(TomeaItems.TOMEA_APPLE, TomeaItems.TOMEA_COIN), false)); // Follows players holding Tomea Apple or Coin
        this.goalSelector.addGoal(2, new RandomStrollGoal(this, 1.0)); // Wanders around when idle
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 6.0F)); // Turns head toward nearby players within 6 blocks
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this)); // Glances around randomly
    }

    // Tells GeckoLib which animation to play every frame (5 = transition blend ticks between animations)
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>("main_controller", 5, event ->
                event.isMoving() ? event.setAndContinue(WALK_ANIM) : event.setAndContinue(IDLE_ANIM)
        ));
    }

    // Gives GeckoLib access to this entity's animation cache
    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}
