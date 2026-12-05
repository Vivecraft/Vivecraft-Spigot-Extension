package org.vivecraft.compat_impl.mc_26_3;

import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlocksAttacks;
import net.minecraft.world.phys.BlockHitResult;
import org.vivecraft.compat_impl.mc_26_2.NMS_26_2;
import org.vivecraft.util.reflection.ReflectionConstructor;
import org.vivecraft.util.reflection.ReflectionField;
import org.vivecraft.util.reflection.ReflectionMethod;

import java.util.function.Function;

public class NMS_26_3 extends NMS_26_2 {
    private ReflectionField ServerboundUseItemPacket_paperTimestamp;
    private ReflectionConstructor ServerboundUseItemPacket_paper;
    private ReflectionField ServerboundUseItemOnPacket_paperTimestamp;
    private ReflectionConstructor ServerboundUseItemOnPacket_paper;

    @Override
    protected void initPackets() {
        super.initPackets();
        this.ServerboundUseItemPacket_paperTimestamp = ReflectionField.getRaw(ServerboundUseItemPacket.class,
            "timestamp", false);
        this.ServerboundUseItemPacket_paper = ReflectionConstructor.getRaw(false, ServerboundUseItemPacket.class,
            InteractionHand.class, int.class, float.class, float.class, long.class);
        this.ServerboundUseItemOnPacket_paperTimestamp = ReflectionField.getRaw(ServerboundUseItemOnPacket.class,
            "timestamp", false);
        this.ServerboundUseItemOnPacket_paper = ReflectionConstructor.getRaw(false, ServerboundUseItemOnPacket.class,
            InteractionHand.class, BlockHitResult.class, int.class, long.class);
    }

    @Override
    protected void initShield() {
        this.LivingEntity_blockedByItem = ReflectionMethod.getRaw(LivingEntity.class, "blockedByItem", true,
            LivingEntity.class, DamageSource.class, float.class, boolean.class);
        this.BlocksAttacks_disablePaper = ReflectionMethod.getRaw(BlocksAttacks.class, "disable", false,
            ServerLevel.class, LivingEntity.class, float.class, ItemStack.class, LivingEntity.class);
    }

    @Override
    protected Object modifyUsePacket(ServerboundUseItemPacket packet, boolean maybeSwapHands, float xRot, float yRot) {
        InteractionHand hand = packet.hand();
        if (maybeSwapHands && packet.hand() == InteractionHand.OFF_HAND) {
            hand = InteractionHand.MAIN_HAND;
        }
        // packet is now a record, can't change fields
        if (this.ServerboundUseItemPacket_paper != null && this.ServerboundUseItemPacket_paperTimestamp != null) {
            return this.ServerboundUseItemPacket_paper.newInstance(hand, packet.sequence(), yRot, xRot,
                this.ServerboundUseItemPacket_paperTimestamp.get(packet));
        } else {
            return new ServerboundUseItemPacket(hand, packet.sequence(), yRot, xRot);
        }
    }

    @Override
    protected Object modifyUseOnPacket(ServerboundUseItemOnPacket packet, boolean maybeSwapHands) {
        InteractionHand hand = packet.hand();
        if (maybeSwapHands && packet.hand() == InteractionHand.OFF_HAND) {
            hand = InteractionHand.MAIN_HAND;
        }
        // packet is now a record, can't change fields
        if (this.ServerboundUseItemOnPacket_paper != null && this.ServerboundUseItemOnPacket_paperTimestamp != null) {
            return this.ServerboundUseItemOnPacket_paper.newInstance(hand, packet.hitResult(), packet.sequence(),
                this.ServerboundUseItemOnPacket_paperTimestamp.get(packet));
        } else {
            return new ServerboundUseItemOnPacket(hand, packet.hitResult(), packet.sequence());
        }
    }

    @Override
    protected void doAttackerKnockback(
        LivingEntity attacker, LivingEntity player, DamageSource damageSource, float damage, boolean fullyBlocked)
    {
        this.LivingEntity_blockedByItem.invoke(attacker, player, damageSource, damage, fullyBlocked);
    }

    @Override
    protected BlockHitResult getHitresult(ServerboundUseItemOnPacket useItemOnPacket) {
        return useItemOnPacket.hitResult();
    }

    @Override
    protected boolean isVREnderMan(Object entity) {
        return VREnderMan.isVREnderMan(entity);
    }

    @Override
    protected Function<Entity, Entity> newVREnderman() {
        return VREnderMan.VREnderManSupplier();
    }
}
