package potioncontrol.mixin.vanilla.values;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import potioncontrol.config.ConfigHandler;
import potioncontrol.config.folders.VanillaPotionConfig;

/**
 * Vanilla range multiplier is 0.7 * max(0.1, armorPieces / 4), this changes it to max(minVisibility, armorPieces * visibilityPerPiece)
 */
@Mixin(targets = "net.minecraft.entity.ai.EntityAIFindEntityNearestPlayer$1")
public abstract class EntityAIFindEntityNearestPlayerMixin_Invisibility {
    @WrapOperation(
            method = "apply(Lnet/minecraft/entity/Entity;)Z",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/EntityPlayer;getArmorVisibility()F")
    )
    private float potioncontrol_modifyArmorVisibility(EntityPlayer instance, Operation<Float> original) {
        return VanillaPotionConfig.InvisibilityConfig.getVisibility(instance, original.call(instance));
    }

    @ModifyExpressionValue(
            method = "apply(Lnet/minecraft/entity/Entity;)Z",
            at = @At(value = "CONSTANT", args = "floatValue=0.1")
    )
    private float potioncontrol_modifyMinVisibility(float original) {
        return ConfigHandler.vanillaPotions.invisibility.minVisibility;
    }

    @ModifyExpressionValue(
            method = "apply(Lnet/minecraft/entity/Entity;)Z",
            at = @At(value = "CONSTANT", args = "floatValue=0.7")
    )
    private float potioncontrol_removeVisibilityFactor(float original) {
        return 1.0F;
    }
}
