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
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.fluid.Fluids;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;

public final class PotentSulfurBlock extends Block {
    private static final Direction[] HORIZONTAL_DIRECTIONS = {
            Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST
    };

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
            // Magma geysers erupt intermittently; lava geysers are checked on every random tick.
            if (lavaBelow || random.nextInt(4) == 0) {
                world.spawnParticles(ParticleTypes.SPLASH,
                        surface.getX() + 0.5, surface.getY(), surface.getZ() + 0.5,
                        24, 0.35, 0.35, 0.35, 0.12);
                world.spawnParticles(ParticleTypes.CLOUD,
                        surface.getX() + 0.5, surface.getY(), surface.getZ() + 0.5,
                        8, 0.25, 0.1, 0.25, 0.02);
                Box area = new Box(surface).expand(1.5, 2.0, 1.5);
                for (LivingEntity entity : world.getEntitiesByClass(LivingEntity.class, area, LivingEntity::isAlive)) {
                    entity.addVelocity(0.0, 0.65 + waterBlocks * 0.08, 0.0);
                }
            }
            return;
        }

        // Nausea gas follows connected surface water, up to three blocks from the source.
        spreadGasAcrossWater(world, surface.down());
    }

    private static void spreadGasAcrossWater(ServerWorld world, BlockPos firstWater) {
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        Map<BlockPos, Integer> distances = new HashMap<>();
        queue.add(firstWater);
        distances.put(firstWater, 0);

        while (!queue.isEmpty()) {
            BlockPos waterPos = queue.removeFirst();
            int distance = distances.get(waterPos);
            if (!isWaterSource(world, waterPos)) {
                continue;
            }

            BlockPos gasPos = waterPos.up();
            world.spawnParticles(ParticleTypes.CLOUD,
                    gasPos.getX() + 0.5, gasPos.getY() + 0.1, gasPos.getZ() + 0.5,
                    3, 0.35, 0.12, 0.35, 0.008);

            Box gasArea = new Box(gasPos).expand(0.45, 0.65, 0.45);
            for (LivingEntity entity : world.getEntitiesByClass(LivingEntity.class, gasArea, LivingEntity::isAlive)) {
                entity.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 60, 0, false, false, true));
            }

            if (distance >= 3) {
                continue;
            }
            for (Direction direction : HORIZONTAL_DIRECTIONS) {
                BlockPos next = waterPos.offset(direction);
                if (!distances.containsKey(next) && isWaterSource(world, next)) {
                    distances.put(next, distance + 1);
                    queue.addLast(next);
                }
            }
        }
    }

    private static boolean isWaterSource(World world, BlockPos pos) {
        return world.getBlockState(pos).getFluidState().isStill()
                && world.getBlockState(pos).getFluidState().isOf(Fluids.WATER);
    }

    private static int countWaterAbove(World world, BlockPos pos) {
        int count = 0;
        for (int i = 1; i <= 4; i++) {
            if (isWaterSource(world, pos.up(i))) {
                count++;
            } else {
                break;
            }
        }
        return count;
    }
}
