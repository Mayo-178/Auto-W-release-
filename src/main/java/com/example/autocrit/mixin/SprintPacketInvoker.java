package com.example.autocrit.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ClientPlayerEntity.class)
public interface SprintPacketInvoker {
    @Invoker("sendSprintingPacket")
    void autocrit$sendSprintingPacket();
}
