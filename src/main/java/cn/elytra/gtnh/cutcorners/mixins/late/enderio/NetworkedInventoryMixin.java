package cn.elytra.gtnh.cutcorners.mixins.late.enderio;

import cn.elytra.gtnh.cutcorners.CutCorners;
import cn.elytra.gtnh.cutcorners.util.ModConst;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import crazypants.enderio.conduit.item.NetworkedInventory;
import me.fallenbreath.conditionalmixin.api.annotation.Condition;
import me.fallenbreath.conditionalmixin.api.annotation.Restriction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = NetworkedInventory.class, remap = false)
@Restriction(require = @Condition(ModConst.ModId.EnderIO))
public class NetworkedInventoryMixin {

    // Override the final cooldown so partial batches cannot round the configured interval down to zero.
    @ModifyExpressionValue(
        method = "itemExtracted(II)V",
        at = @At(value = "INVOKE", target = "Ljava/lang/Math;round(F)I"),
        require = 1)
    private int cc$transferInterval(int original) {
        return CutCorners.getStrategy().getEnderIoItemConduitExtractInterval(original);
    }

}
