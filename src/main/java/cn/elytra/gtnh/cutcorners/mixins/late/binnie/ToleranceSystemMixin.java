package cn.elytra.gtnh.cutcorners.mixins.late.binnie;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import binnie.genetics.api.IGene;
import binnie.genetics.machine.acclimatiser.ToleranceSystem;
import cn.elytra.gtnh.cutcorners.CutCorners;
import cn.elytra.gtnh.cutcorners.util.ModConst;
import me.fallenbreath.conditionalmixin.api.annotation.Condition;
import me.fallenbreath.conditionalmixin.api.annotation.Restriction;
import net.minecraft.item.ItemStack;

@Mixin(value = ToleranceSystem.class, remap = false)
@Restriction(require = @Condition(ModConst.ModId.Binnie_Genetics))
public class ToleranceSystemMixin {

    @ModifyExpressionValue(method = "alter", at = @At(value = "INVOKE", target = "Ljava/util/Random;nextFloat()F"))
    private float cc$bypassFailure(float original) {
        if (CutCorners.getStrategy().isBinnieAcclimatiserAlwaysSuccess()) {
            return 0F;
        }
        return original;
    }

    @WrapOperation(
        method = "alter",
        at = @At(
            value = "INVOKE",
            target = "Lbinnie/genetics/machine/inoculator/Inoculator;setGene(Lbinnie/genetics/api/IGene;Lnet/minecraft/item/ItemStack;I)V"))
    private void cc$setBothGene(IGene gene, ItemStack target, int chromoN, Operation<Void> original) {
        // set both gene to the new higher value so that it won't "fail".
        if (CutCorners.getStrategy().isBinnieAcclimatiserAlwaysSuccess()) {
            original.call(gene, target, 0);
            original.call(gene, target, 1);
        } else {
            original.call(gene, target, chromoN);
        }
    }

}
