package com.shioh.sengoku.item;

import com.shioh.sengoku.registry.TagRegistry;
import com.shioh.sengoku.util.AllowDenyPass;
import net.minecraft.core.Holder;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;

public class TantoItem extends SweeplessItem {
  public TantoItem(Tier tier, float attackDamage, float attackSpeed, double reach, Item.Properties properties) {
    super(tier, BlockTags.SWORD_EFFICIENT, attackDamage, attackSpeed, reach, properties);
  }

  /**
   * Stealth one-shot cooldown in ticks, scaled by tier material.
   * Wooden tantos are meant to be a weak/early option, so they get a much longer cooldown.
   */
  public long getStealthOneShotCooldownTicks() {
    Tier t = this.getTier();
    if (t == net.minecraft.world.item.Tiers.WOOD) return 600L;      // 30s
    if (t == net.minecraft.world.item.Tiers.STONE) return 400L;     // 20s
    if (t == net.minecraft.world.item.Tiers.IRON) return 200L;      // 10s
    if (t == net.minecraft.world.item.Tiers.GOLD) return 200L;      // 10s
    if (t == net.minecraft.world.item.Tiers.DIAMOND) return 100L;   // 5s
    if (t == net.minecraft.world.item.Tiers.NETHERITE) return 80L;  // 4s
    return 100L; // fallback default
  }

  @Override
  public AllowDenyPass bw$canEnchant(ItemStack itemstack, Holder<Enchantment> enchantment) {
    if (enchantment.is(Enchantments.SWIFT_SNEAK)) {
      return AllowDenyPass.ALLOW;
    }
    // The item can't be enchanted by enchantments listed here
    return enchantment.is(TagRegistry.MIGHT_ENCHANTABLE) || enchantment.is(TagRegistry.SWEEPING_EDGE_ENCHANTABLE) ? AllowDenyPass.DENY : AllowDenyPass.PASS;
  }
}
