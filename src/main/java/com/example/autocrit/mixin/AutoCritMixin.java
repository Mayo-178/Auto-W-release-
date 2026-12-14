package com.example.autocrit.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerInteractionManager.class)
public class AutoCritMixin {

    @Inject(method = "attackEntity", at = @At("HEAD"))
    private void autocrit$beforeAttack(PlayerEntity player, Entity target, CallbackInfo ci) {
        if (!(player instanceof ClientPlayerEntity self)) return;
        if (!(target instanceof LivingEntity) || !self.isSprinting()) return;

        // Условия крита: падаем, удар заряжен, нет помех
        boolean canCrit = self.fallDistance > 0.0f
                && !self.isOnGround()
                && !self.isClimbing()
                && !self.isTouchingWater()
                && !self.hasVehicle()
                && !self.hasStatusEffect(StatusEffects.BLINDNESS)
                && self.getAttackCooldownProgress(0.5f) > 0.9f;

        if (!canCrit) return;

        // Выключаем спринт и сообщаем серверу ДО пакета удара
        self.setSprinting(false);
        ((SprintPacketInvoker) self).autocrit$sendSprintingPacket();
    }
}
