package de.redstonia.ravengard.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.redstonia.ravengard.Settings;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin {

	@Shadow
	private ClientPacketListener connection;

	@Inject(method = "drop", at = @At("HEAD"), cancellable = true)
	private void redgard$drop(final boolean all, CallbackInfoReturnable<Boolean> callback) {
		if(!Settings.disableClientSidedDrop || false/*TODO: Add check if the player is actually within ravengard*/)
			return;
		ServerboundPlayerActionPacket.Action action = 
				all ? ServerboundPlayerActionPacket.Action.DROP_ALL_ITEMS : ServerboundPlayerActionPacket.Action.DROP_ITEM;
		this.connection.send(new ServerboundPlayerActionPacket(action, BlockPos.ZERO, Direction.DOWN));
		callback.setReturnValue(true);
	}
}
