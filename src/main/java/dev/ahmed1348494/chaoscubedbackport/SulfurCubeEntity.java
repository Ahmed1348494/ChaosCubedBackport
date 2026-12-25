package dev.ahmed1348494.chaoscubedbackport;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundEvents;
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
        return getAbsorbedBlock() != Blocks.AIR;
    }

    public Block getAbsorbedBlock() {
        String id = this.dataTracker.get(HELD_BLOCK);
        if (id.isEmpty()) return Blocks.AIR;

        Identifier identifier = Identifier.tryParse(id);
        if (identifier == null || !Registries.BLOCK.containsId(identifier)) {
            return Blocks.AIR;
        }
        return Registries.BLOCK.get(identifier);
    }

    private void setAbsorbedBlock(Block block) {
        this.dataTracker.set(HELD_BLOCK, Registries.BLOCK.getId(block).toString());
    }

    private void removeAbsorbedBlock(PlayerEntity player) {
        Block block = getAbsorbedBlock();
        if (block == Blocks.AIR) {
            this.dataTracker.set(HELD_BLOCK, "");
            return;
        }

        ItemStack returned = new ItemStack(block);
        if (!player.getInventory().insertStack(returned)) {
            player.dropItem(returned, false);
        }
        this.dataTracker.set(HELD_BLOCK, "");
        this.playSound(SoundEvents.BLOCK_SLIME_BLOCK_PLACE, 0.7F, 0.85F);
    }

    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        ItemStack held = player.getStackInHand(hand);

        if (hasAbsorbedBlock() && held.isOf(Items.SHEARS)) {
            if (!this.getEntityWorld().isClient()) {
                removeAbsorbedBlock(player);
                held.damage(1, player);
            }
            return ActionResult.SUCCESS;
        }

        if (!hasAbsorbedBlock() && held.getItem() instanceof BlockItem blockItem) {
            Block block = blockItem.getBlock();
            // Block entities contain inventories or custom data that this simple
            // block-only storage cannot preserve. Refuse them rather than deleting data.
            if (block.getDefaultState().isAir() || block == Blocks.BEDROCK
                    || block == Blocks.BARRIER || block.getDefaultState().hasBlockEntity()) {
                return ActionResult.PASS;
            }
            if (!this.getEntityWorld().isClient()) {
                setAbsorbedBlock(block);
                this.playSound(SoundEvents.BLOCK_SLIME_BLOCK_PLACE, 0.7F, 1.15F);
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
        Identifier identifier = Identifier.tryParse(id);
        if (identifier == null || !Registries.BLOCK.containsId(identifier)) {
            id = "";
        }
        this.dataTracker.set(HELD_BLOCK, id);
    }

    @Override
    public boolean isFireImmune() {
        return true;
    }
}
