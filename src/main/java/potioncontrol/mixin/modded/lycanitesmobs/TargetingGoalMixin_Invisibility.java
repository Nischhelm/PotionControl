package potioncontrol.mixin.modded.lycanitesmobs;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.lycanitesmobs.core.entity.goals.targeting.TargetingGoal;
import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import potioncontrol.config.ConfigHandler;
import potioncontrol.config.folders.VanillaPotionConfig;

/**
 * Same as WorldMixin_Invisibility for Lycanites' copy of the vanilla calculation in its target selector lambda
 */
@Mixin(TargetingGoal.class)
public abstract class TargetingGoalMixin_Invisibility {
    @WrapOperation(
            method = "lambda$new$0",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/EntityPlayer;getArmorVisibility()F", remap = true),
            remap = false
    )
    private float potioncontrol_modifyArmorVisibility(EntityPlayer instance, Operation<Float> original) {
        if (!ConfigHandler.vanillaPotions.invisibility.enabled) return original.call(instance);
        return VanillaPotionConfig.InvisibilityConfig.getVisibility(instance, original.call(instance));
    }

    @ModifyExpressionValue(
            method = "lambda$new$0",
            at = @At(value = "CONSTANT", args = "floatValue=0.1"),
            remap = false
    )
    private float potioncontrol_modifyMinVisibility(float original) {
        if (!ConfigHandler.vanillaPotions.invisibility.enabled) return original;
        return ConfigHandler.vanillaPotions.invisibility.minVisibility;
    }

    @ModifyExpressionValue(
            method = "lambda$new$0",
            at = @At(value = "CONSTANT", args = "floatValue=0.7"),
            remap = false
    )
    private float potioncontrol_removeVisibilityFactor(float original) {
        if (!ConfigHandler.vanillaPotions.invisibility.enabled) return original;
        return 1.0F;
    }
}
