package dev.ahmed1348494.chaoscubedbackport;

import net.minecraft.block.Block;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public final class SulfurCubeEntity extends SlimeEntity {
    private static final TrackedData<String> HELD_BLOCK =
            DataTracker.registerData(SulfurCubeEntity.class, TrackedDataHandlerRegistry.STRING);

    public SulfurCubeEntity(EntityType<? extends SlimeEntity> type, World world) {
        super(type, world);
        this.setSize(2, true);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(HELD_BLOCK, "");
    }

    public boolean hasAbsorbedBlock() {
        return !this.dataTracker.get(HELD_BLOCK).isEmpty();
    }

    public Block getAbsorbedBlock() {
        String id = this.dataTracker.get(HELD_BLOCK);
        if (id.isEmpty()) return net.minecraft.block.Blocks.AIR;
        return Registries.BLOCK.get(Identifier.tryParse(id));
    }

    private void setAbsorbedBlock(Block block) {
        this.dataTracker.set(HELD_BLOCK, Registries.BLOCK.getId(block).toString());
        this.setAiDisabled(true);
    }

    private void removeAbsorbedBlock(PlayerEntity player) {
        Block block = getAbsorbedBlock();
        if (block == net.minecraft.block.Blocks.AIR) return;
        ItemStack returned = new ItemStack(block);
        if (!player.getInventory().insertStack(returned)) {
            this.dropStack(returned);
        }
        this.dataTracker.set(HELD_BLOCK, "");
        this.setAiDisabled(false);
    }

    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack held = player.getStackInHand(hand);

        if (hasAbsorbedBlock() && held.isOf(Items.SHEARS)) {
            if (!this.getWorld().isClient) {
                removeAbsorbedBlock(player);
                held.damage(1, player);
            }
            return ActionResult.SUCCESS;
        }

        if (!hasAbsorbedBlock() && held.getItem() instanceof BlockItem blockItem) {
            Block block = blockItem.getBlock();
            if (block.getDefaultState().isAir() || block == net.minecraft.block.Blocks.BEDROCK
                    || block == net.minecraft.block.Blocks.BARRIER) {
                return ActionResult.PASS;
            }
            if (!this.getWorld().isClient) {
                setAbsorbedBlock(block);
                if (!player.isCreative()) held.decrement(1);
            }
            return ActionResult.SUCCESS;
        }

        return super.interactMob(player, hand);
    }

    @Override
    protected void writeCustomData(WriteView view) {
        super.writeCustomData(view);
        view.putString("AbsorbedBlock", this.dataTracker.get(HELD_BLOCK));
    }

    @Override
    protected void readCustomData(ReadView view) {
        super.readCustomData(view);
        String id = view.getString("AbsorbedBlock", "");
        this.dataTracker.set(HELD_BLOCK, id);
        this.setAiDisabled(!id.isEmpty());
    }

    /**
     * Sulfur Cubes are adapted to the hot environments around sulfur deposits.
     * They cannot be damaged by fire or lava.
     */
    @Override
    public boolean isFireImmune() {
        return true;
    }
}
