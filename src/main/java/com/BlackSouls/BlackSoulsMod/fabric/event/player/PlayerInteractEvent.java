package com.BlackSouls.BlackSoulsMod.fabric.event.player;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class PlayerInteractEvent extends PlayerEvent {
    private final Level level;
    private final InteractionHand hand;
    private InteractionResult cancellationResult = InteractionResult.PASS;

    public PlayerInteractEvent(Player player, Level level, InteractionHand hand) {
        super(player);
        this.level = level;
        this.hand = hand;
    }

    public Level getLevel() {
        return level;
    }

    public ItemStack getItemStack() {
        return getEntity().getItemInHand(hand);
    }

    public InteractionResult getCancellationResult() {
        return cancellationResult;
    }

    public void setCancellationResult(InteractionResult cancellationResult) {
        this.cancellationResult = cancellationResult;
    }

    public static class RightClickBlock extends PlayerInteractEvent {
        private final BlockPos pos;

        public RightClickBlock(Player player, Level level, InteractionHand hand, BlockPos pos) {
            super(player, level, hand);
            this.pos = pos;
        }

        public BlockPos getPos() {
            return pos;
        }
    }
}
