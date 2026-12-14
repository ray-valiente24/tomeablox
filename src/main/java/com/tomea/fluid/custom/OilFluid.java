package com.tomea.fluid.custom;

import com.tomea.block.ModBlocks;
import com.tomea.fluid.ModFluidTags;
import com.tomea.fluid.ModFluids;
import com.tomea.item.TomeaItems;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import org.jspecify.annotations.Nullable;

public abstract class OilFluid extends FlowingFluid {

    @Override
    public Fluid getFlowing() {
        return ModFluids.OIL_FLOWING;
    }

    @Override
    public Fluid getSource() {
        return ModFluids.OIL_STILL;
    }

    @Override
    public Item getBucket() {
        return TomeaItems.OIL_BUCKET;
    }

    @Override
    public boolean isSame(Fluid fluid) {
        return fluid == ModFluids.OIL_STILL || fluid == ModFluids.OIL_FLOWING;
    }

    @Override
    protected BlockState createLegacyBlock(FluidState state) {
        return ModBlocks.OIL.defaultBlockState().setValue(LiquidBlock.LEVEL, getLegacyLevel(state));
    }

    @Override
    public void animateTick(Level world, BlockPos pos, FluidState state, RandomSource random) {
        if (!state.isSource() && !state.getValue(FALLING)) {
            if (random.nextInt(64) == 0) {
                world.playLocalSound(
                        pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                        SoundEvents.WATER_AMBIENT, SoundSource.AMBIENT,
                        random.nextFloat() * 0.25F + 0.75F, random.nextFloat() * 0.5F + 0.3F, false
                );
            }
        } else if (random.nextInt(15) == 0) {
            world.addParticle(
                    ParticleTypes.SMOKE,
                    pos.getX() + random.nextDouble(),
                    pos.getY() + 1.0,
                    pos.getZ() + random.nextDouble(),
                    0.0, 0.02, 0.0
            );
        }
    }
    @Nullable
    @Override
    public ParticleOptions getDripParticle() {
        return ParticleTypes.DRIPPING_WATER;
    }

    @Override
    protected boolean canConvertToSource(ServerLevel world) {
        return false;
    }

    @Override
    protected void beforeDestroyingBlock(LevelAccessor world, BlockPos pos, BlockState state) {
        BlockEntity blockEntity = state.hasBlockEntity() ? world.getBlockEntity(pos) : null;
        Block.dropResources(state, world, pos, blockEntity);
    }

    @Override
    protected void entityInside(Level world, BlockPos pos, Entity entity, InsideBlockEffectApplier handler) {
        if (!world.isClientSide() && entity instanceof LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 1, false, false));
        }
    }

    @Override
    protected int getSlopeFindDistance(LevelReader world) {
        return 4; // How far it spreads across flat ground (4 = same as water [used to be 2])
    }

    @Override
    public int getDropOff(LevelReader world) {
        return 1; // How much fluid lvl drops per block (1 = spreads 7 blocks like water [used to be 2])
    }

    @Override
    public int getTickDelay(LevelReader world) {
        return 5; // How fast it flows in game ticks (5 = water speed, 8 = slightly thicker than water; was 15)
    }

    @Override
    public boolean canBeReplacedWith(FluidState state, BlockGetter world, BlockPos pos, Fluid fluid, Direction direction) {
        return direction == Direction.DOWN && !fluid.is(ModFluidTags.OIL);
    }

    @Override
    protected float getExplosionResistance() {
        return 100.0F;
    }

    @Override
    public Optional<SoundEvent> getPickupSound() {
        return Optional.of(SoundEvents.BUCKET_FILL);
    }

    public static class Flowing extends OilFluid {
        @Override
        protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
            super.createFluidStateDefinition(builder);
            builder.add(LEVEL);
        }

        @Override
        public int getAmount(FluidState state) {
            return state.getValue(LEVEL);
        }

        @Override
        public boolean isSource(FluidState state) {
            return false;
        }
    }

    public static class Source extends OilFluid {
        @Override
        public int getAmount(FluidState state) {
            return 8;
        }

        @Override
        public boolean isSource(FluidState state) {
            return true;
        }
    }
}