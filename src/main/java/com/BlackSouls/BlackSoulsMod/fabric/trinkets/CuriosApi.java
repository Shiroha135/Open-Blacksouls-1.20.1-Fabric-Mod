package com.BlackSouls.BlackSoulsMod.fabric.trinkets;

import com.google.common.collect.Multimap;
import dev.emi.trinkets.api.TrinketComponent;
import dev.emi.trinkets.api.TrinketInventory;
import dev.emi.trinkets.api.TrinketsApi;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

public final class CuriosApi {
    private CuriosApi() {
    }

    public static Optional<InventoryHandler> getCuriosInventory(LivingEntity entity) {
        return TrinketsApi.getTrinketComponent(entity).map(InventoryHandler::new);
    }

    public static final class InventoryHandler {
        private final TrinketComponent component;

        private InventoryHandler(TrinketComponent component) {
            this.component = component;
        }

        public List<SlotResult> findCurios(Item item) {
            return findCurios(stack -> stack.is(item));
        }

        public List<SlotResult> findCurios(Predicate<ItemStack> predicate) {
            return this.component.getEquipped(predicate).stream()
                    .map(tuple -> new SlotResult(tuple.getA(), tuple.getB()))
                    .toList();
        }

        public Multimap<String, AttributeModifier> getModifiers() {
            return this.component.getModifiers();
        }

        public void addTransientSlotModifiers(Multimap<String, AttributeModifier> modifiers) {
            this.component.addTemporaryModifiers(modifiers);
        }

        public void removeSlotModifiers(Multimap<String, AttributeModifier> modifiers) {
            this.component.removeModifiers(modifiers);
        }

        public Optional<StacksHandler> getStacksHandler(String slotName) {
            for (Map<String, TrinketInventory> group : this.component.getInventory().values()) {
                TrinketInventory inventory = group.get(slotName);
                if (inventory != null) {
                    return Optional.of(new StacksHandler(inventory));
                }
            }
            return Optional.empty();
        }
    }

    public static final class StacksHandler {
        private final TrinketInventory inventory;
        private final StackAccess stacks;

        private StacksHandler(TrinketInventory inventory) {
            this.inventory = inventory;
            this.stacks = new StackAccess(inventory);
        }

        public int getSlots() {
            return this.inventory.getContainerSize();
        }

        public StackAccess getStacks() {
            return this.stacks;
        }
    }

    public static final class StackAccess {
        private final TrinketInventory inventory;

        private StackAccess(TrinketInventory inventory) {
            this.inventory = inventory;
        }

        public ItemStack getStackInSlot(int slot) {
            return this.inventory.getItem(slot);
        }

        public void setStackInSlot(int slot, ItemStack stack) {
            this.inventory.setItem(slot, stack);
        }
    }
}
