package cn.elytra.gtnh.cutcorners.mixins.late.gregtech.mte;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import cn.elytra.gtnh.cutcorners.CutCorners;
import cn.elytra.gtnh.cutcorners.util.ModConst;
import gregtech.api.interfaces.ITexture;
import gregtech.api.metatileentity.implementations.MTEBasicMachine;
import gtPlusPlus.xmod.gregtech.common.tileentities.machines.basic.MTEAutoChisel;
import me.fallenbreath.conditionalmixin.api.annotation.Condition;
import me.fallenbreath.conditionalmixin.api.annotation.Restriction;

@Mixin(value = MTEAutoChisel.class, remap = false)
@Restriction(require = @Condition(ModConst.ModId.GregTech))
public abstract class MTEAutoChiselMixin extends MTEBasicMachine {

    public MTEAutoChiselMixin(int aID, String aName, String aNameRegional, int aTier, int aAmperage,
        String aDescription, int aInputSlotCount, int aOutputSlotCount, ITexture... aOverlays) {
        super(aID, aName, aNameRegional, aTier, aAmperage, aDescription, aInputSlotCount, aOutputSlotCount, aOverlays);
    }

    @Inject(
        method = "checkRecipe",
        at = @At(
            value = "INVOKE",
            target = "LgtPlusPlus/xmod/gregtech/common/tileentities/machines/basic/MTEAutoChisel;calculateOverclockedNess(II)V",
            shift = At.Shift.AFTER))
    private void cc$updateDuration(CallbackInfoReturnable<Integer> cir) {
        // update the progress time.
        mMaxProgresstime = CutCorners.getStrategy().getMaxProgressTime(this, mMaxProgresstime);
    }

}
