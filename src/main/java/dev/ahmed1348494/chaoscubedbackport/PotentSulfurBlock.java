package dev.ahmed1348494.chaoscubedbackport;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public final class PotentSulfurBlock extends Block {
    public PotentSulfurBlock(Settings settings) {
        super(settings.ticksRandomly());
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        int waterBlocks = countWaterAbove(world, pos);
        if (waterBlocks == 0) {
            return;
        }

        BlockPos surface = pos.up(waterBlocks + 1);
        boolean magmaBelow = world.getBlockState(pos.down()).isOf(Blocks.MAGMA_BLOCK);
        boolean lavaBelow = world.getBlockState(pos.down()).isOf(Blocks.LAVA);

        // Bubbles rise through the water column above Potent Sulfur.
        world.spawnParticles(ParticleTypes.BUBBLE_COLUMN_UP,
                pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5,
                8, 0.25, Math.max(0.2, waterBlocks * 0.25), 0.25, 0.02);

        if (magmaBelow || lavaBelow) {
            // Magma geysers erupt intermittently; lava geysers erupt on every random tick.
            if (lavaBelow || random.nextInt(4) == 0) {
                world.spawnParticles(ParticleTypes.CLOUD,
                        surface.getX() + 0.5, surface.getY(), surface.getZ() + 0.5,
                        18, 0.35, 0.15, 0.35, 0.04);
                Box area = new Box(surface).expand(1.5, 2.0, 1.5);
                for (LivingEntity entity : world.getEntitiesByClass(LivingEntity.class, area, LivingEntity::isAlive)) {
                    entity.addVelocity(0.0, 0.65 + waterBlocks * 0.08, 0.0);
                }
            }
            return;
        }

        // A water-covered Potent Sulfur pool releases a short-lived nausea gas at the surface.
        Box gasArea = new Box(surface).expand(3.0, 1.0, 3.0);
        for (LivingEntity entity : world.getEntitiesByClass(LivingEntity.class, gasArea, LivingEntity::isAlive)) {
            entity.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 60, 0, false, false, true));
        }
        world.spawnParticles(ParticleTypes.CLOUD,
                surface.getX() + 0.5, surface.getY(), surface.getZ() + 0.5,
                5, 0.7, 0.1, 0.7, 0.01);
    }

    private static int countWaterAbove(World world, BlockPos pos) {
        int count = 0;
        for (int i = 1; i <= 4; i++) {
            if (world.getBlockState(pos.up(i)).getFluidState().isStill()
                    && world.getBlockState(pos.up(i)).getFluidState().isOf(net.minecraft.fluid.Fluids.WATER)) {
                count++;
            } else {
                break;
            }
        }
        return count;
    }
}
