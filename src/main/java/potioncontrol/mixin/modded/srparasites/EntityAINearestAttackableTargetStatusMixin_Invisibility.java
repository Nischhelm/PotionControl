package potioncontrol.mixin.modded.srparasites;

import com.dhanantry.scapeandrunparasites.entity.ai.EntityAINearestAttackableTargetStatus;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import potioncontrol.config.ConfigHandler;
import potioncontrol.config.folders.VanillaPotionConfig;

/**
 * SRP multiplies with its own penalty (default 0.7) instead of vanilla's 0.7: inviPPP * max(0.1, armorPieces / 4)
 * This changes it to inviPPP * max(minVisibility, armorPieces * visibilityPerPiece) / 0.7, so the SRP penalty stays relative to vanilla
 */
@Mixin(EntityAINearestAttackableTargetStatus.class)
public abstract class EntityAINearestAttackableTargetStatusMixin_Invisibility {
    @WrapOperation(
            method = "getNearest",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/EntityPlayer;getArmorVisibility()F", remap = true),
            remap = false
    )
    private float potioncontrol_modifyArmorVisibility(EntityPlayer instance, Operation<Float> original) {
        if (!ConfigHandler.vanillaPotions.invisibility.enabled) return original.call(instance);
        return VanillaPotionConfig.InvisibilityConfig.getVisibility(instance, original.call(instance)) / 0.7F;
    }

    @ModifyExpressionValue(
            method = "getNearest",
            at = @At(value = "CONSTANT", args = "floatValue=0.1"),
            remap = false
    )
    private float potioncontrol_modifyMinVisibility(float original) {
        if (!ConfigHandler.vanillaPotions.invisibility.enabled) return original;
        return ConfigHandler.vanillaPotions.invisibility.minVisibility / 0.7F;
    }
}
