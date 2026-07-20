package com.BlackSouls.BlackSoulsMod.fabric.event;

import net.minecraft.world.item.ItemStack;

public class AnvilUpdateEvent extends Event {
    private final ItemStack left;
    private final ItemStack right;
    private ItemStack output = ItemStack.EMPTY;
    private int materialCost;
    private int cost;

    public AnvilUpdateEvent(ItemStack left, ItemStack right) {
        this.left = left;
        this.right = right;
    }

    public ItemStack getLeft() {
        return left;
    }

    public ItemStack getRight() {
        return right;
    }

    public ItemStack getOutput() {
        return output;
    }

    public void setOutput(ItemStack output) {
        this.output = output;
    }

    public int getMaterialCost() {
        return materialCost;
    }

    public void setMaterialCost(int materialCost) {
        this.materialCost = materialCost;
    }

    public int getCost() {
        return cost;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }
}
