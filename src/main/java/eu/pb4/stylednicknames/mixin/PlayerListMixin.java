package eu.pb4.stylednicknames.mixin;

import eu.pb4.stylednicknames.NicknameHolder;
import eu.pb4.stylednicknames.FabricPermissionBridge;
import net.minecraft.network.Connection;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.players.PlayerList;

import static eu.pb4.stylednicknames.StyledNicknamesMod.id;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerList.class)
public class PlayerListMixin {
    @Inject(method = "placeNewPlayer", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/players/PlayerList;sendPlayerPermissionLevel(Lnet/minecraft/server/level/ServerPlayer;)V", shift = At.Shift.AFTER))
    private void styledNicknames$loadNickname(Connection connection, ServerPlayer player, CommonListenerCookie clientData, CallbackInfo ci) {
        NicknameHolder.of(player).styledNicknames$loadData();
        if (!FabricPermissionBridge.checkPermission(player, id("use"), false)){
            NicknameHolder.of(player).styledNicknames$set(null, false);
        }
    }
}
