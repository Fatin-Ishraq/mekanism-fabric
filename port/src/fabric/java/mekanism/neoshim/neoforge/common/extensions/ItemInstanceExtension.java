package mekanism.neoshim.neoforge.common.extensions;

import mekanism.neoshim.neoforge.common.ItemAbility;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.core.component.DataComponents;

/** Injected into {@link ItemInstance} (item stacks and item stack templates): forwards to the item's {@link IItemExtension} hooks. */
public interface ItemInstanceExtension {

    private ItemInstance self() {
        return (ItemInstance) this;
    }

    default boolean canPerformAction(ItemAbility itemAbility) {
        return self().typeHolder().value().canPerformAction(self(), itemAbility);
    }

    default ItemEnchantments getTagEnchantments() {
        return self().getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
    }

    default int getEnchantmentLevel(Holder<Enchantment> enchantment) {
        return self().typeHolder().value().getEnchantmentLevel(self(), enchantment);
    }

    // No getCraftingRemainder() here: Fabric API's FabricItemStack (injected into ItemStack) already declares
    // ItemStackTemplate getCraftingRemainder(). Two unrelated defaults with the same descriptor on ItemStack make the
    // JVM throw IncompatibleClassChangeError ("Conflicting default methods") on every call, e.g. when crafting or when
    // Farmer's Delight builds its cooking pot recipes. ItemStack#getCraftingRemainder() resolves to Fabric's version.
}
