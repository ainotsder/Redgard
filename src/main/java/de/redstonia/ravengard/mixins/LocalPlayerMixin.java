package de.redstonia.ravengard.mixins;

import de.redstonia.ravengard.Redgard;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin {

	@Final
    @Shadow
    public ClientPacketListener connection;

	@Inject(method = "drop", at = @At("HEAD"), cancellable = true)
	private void redgard$drop(final boolean all, CallbackInfoReturnable<Boolean> callback) {
		if(!Redgard.isInsideRavengard())
			return;
		ServerboundPlayerActionPacket.Action action = 
				all ? ServerboundPlayerActionPacket.Action.DROP_ALL_ITEMS : ServerboundPlayerActionPacket.Action.DROP_ITEM;
		this.connection.send(new ServerboundPlayerActionPacket(action, BlockPos.ZERO, Direction.DOWN));
		callback.setReturnValue(true);
	}
}
