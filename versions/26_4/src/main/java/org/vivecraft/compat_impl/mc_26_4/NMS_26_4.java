package org.vivecraft.compat_impl.mc_26_4;

import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlocksAttacks;
import org.jetbrains.annotations.Nullable;
import org.vivecraft.compat_impl.mc_26_3.NMS_26_3;

import java.util.Optional;

public class NMS_26_4 extends NMS_26_3 {

    @Override
    @Nullable
    protected Optional<Float> doZeroDamageKnockback(
        ItemStack stack, BlocksAttacks blocksAttacks, DamageSource damageSource, double angle)
    {
        return stack.is(ItemTags.KNOCKS_BACK_PLAYERS_EVEN_WITH_ZERO_DAMAGE) ?
            blocksAttacks.resolveBlockedDamage(damageSource, 1.0F, angle).map(d -> 0.0F)
            : Optional.empty();
    }

    @Override
    protected Optional<Float> resolveBlockedDamage(
        BlocksAttacks blocksAttacks, DamageSource damageSource, float damage, double angle)
    {
        return blocksAttacks.resolveBlockedDamage(damageSource, damage, angle);
    }
}
