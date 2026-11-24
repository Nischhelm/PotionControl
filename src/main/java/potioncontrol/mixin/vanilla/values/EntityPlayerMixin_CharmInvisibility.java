package potioncontrol.mixin.vanilla.values;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Charm ASM-injects a check into getArmorVisibility that doesn't count leather armor while invisible.
 * Disabled so every worn piece counts, leather can be set to 0 via Visibility per Armor Piece Overrides instead.
 * Charm's rendering of invisible leather armor is a separate hook and stays.
 */
@Mixin(EntityPlayer.class)
public abstract class EntityPlayerMixin_CharmInvisibility {
    @WrapOperation(
            method = "getArmorVisibility",
            at = @At(value = "INVOKE", target = "Lsvenhjol/charm/base/ASMHooks;isArmorInvisible(Lnet/minecraft/entity/Entity;Lnet/minecraft/item/ItemStack;)Z", remap = false),
            require = 0
    )
    private boolean potioncontrol_disableCharmLeatherInvisibility(Entity entity, ItemStack stack, Operation<Boolean> original) {
        return false;
    }
}
