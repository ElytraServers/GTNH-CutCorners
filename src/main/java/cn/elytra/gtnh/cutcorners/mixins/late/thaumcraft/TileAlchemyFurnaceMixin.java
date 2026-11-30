package cn.elytra.gtnh.cutcorners.mixins.late.thaumcraft;

import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import cn.elytra.gtnh.cutcorners.CutCorners;
import cn.elytra.gtnh.cutcorners.util.ModConst;
import me.fallenbreath.conditionalmixin.api.annotation.Condition;
import me.fallenbreath.conditionalmixin.api.annotation.Restriction;
import thaumcraft.common.tiles.TileAlchemyFurnace;

@Mixin(value = TileAlchemyFurnace.class, remap = false)
@Restriction(require = @Condition(ModConst.ModId.Thaumcraft))
public abstract class TileAlchemyFurnaceMixin {

    @Redirect(
        method = "canSmelt",
        at = @At(
            value = "FIELD",
            target = "Lthaumcraft/common/tiles/TileAlchemyFurnace;smeltTime:I",
            opcode = Opcodes.PUTFIELD))
    private void gtnhcc$overwriteSmeltingTime(TileAlchemyFurnace furnace, int smeltTime) {
        // furnace.smeltTime = ThaumcraftHandler.handle(furnace, smeltTime);
        furnace.smeltTime = CutCorners.getStrategy().getThaumcraftFurnaceSmeltingTime(smeltTime);
    }

    @ModifyExpressionValue(
        method = "updateEntity",
        remap = true,
        at = @At(
            value = "FIELD",
            target = "Lthaumcraft/common/tiles/TileAlchemyFurnace;count:I",
            opcode = Opcodes.GETFIELD))
    private int cc$interval(int original) {
        return CutCorners.getStrategy().isAlchemyFurnaceAccelerated() ? 0 : original;
    }
}
