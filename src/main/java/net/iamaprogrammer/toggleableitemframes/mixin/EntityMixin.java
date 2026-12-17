package net.iamaprogrammer.toggleableitemframes.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.iamaprogrammer.toggleableitemframes.ToggleableItemFramesClient;
import net.iamaprogrammer.toggleableitemframes.config.CoreConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @ModifyReturnValue(method = "isInvisible", at = @At("RETURN"))
    private boolean toggleableitemframes$modifyItemFrameVisibility(boolean invisible) {
        if (!((Object) this instanceof ItemFrame frame) || !frame.level().isClientSide()) {
            return invisible;
        }

        CoreConfig config = ToggleableItemFramesClient.config;
        LocalPlayer player = Minecraft.getInstance().player;
        if (config.shouldShowInvisibleFramesWhenHeld() && player != null
                && (player.isHolding(Items.ITEM_FRAME) || player.isHolding(Items.GLOW_ITEM_FRAME))) {
            return false;
        }

        return invisible || config.isInvisibleIfNotSupportedByServer() && !ToggleableItemFramesClient.serverSupported;
    }
}
