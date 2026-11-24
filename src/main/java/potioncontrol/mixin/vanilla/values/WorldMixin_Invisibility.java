package potioncontrol.mixin.vanilla.values;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import potioncontrol.config.ConfigHandler;
import potioncontrol.config.folders.VanillaPotionConfig;

/**
 * Vanilla range multiplier is 0.7 * max(0.1, armorPieces / 4), this changes it to max(minVisibility, armorPieces * visibilityPerPiece)
 */
@Mixin(World.class)
public abstract class WorldMixin_Invisibility {
    @WrapOperation(
            method = "getNearestAttackablePlayer(DDDDDLcom/google/common/base/Function;Lcom/google/common/base/Predicate;)Lnet/minecraft/entity/player/EntityPlayer;",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/EntityPlayer;getArmorVisibility()F")
    )
    private float potioncontrol_modifyArmorVisibility(EntityPlayer instance, Operation<Float> original) {
        return VanillaPotionConfig.InvisibilityConfig.getVisibility(instance, original.call(instance));
    }

    @ModifyExpressionValue(
            method = "getNearestAttackablePlayer(DDDDDLcom/google/common/base/Function;Lcom/google/common/base/Predicate;)Lnet/minecraft/entity/player/EntityPlayer;",
            at = @At(value = "CONSTANT", args = "floatValue=0.1")
    )
    private float potioncontrol_modifyMinVisibility(float original) {
        return ConfigHandler.vanillaPotions.invisibility.minVisibility;
    }

    @ModifyExpressionValue(
            method = "getNearestAttackablePlayer(DDDDDLcom/google/common/base/Function;Lcom/google/common/base/Predicate;)Lnet/minecraft/entity/player/EntityPlayer;",
            at = @At(value = "CONSTANT", args = "floatValue=0.7")
    )
    private float potioncontrol_removeVisibilityFactor(float original) {
        return 1.0F;
    }
}
