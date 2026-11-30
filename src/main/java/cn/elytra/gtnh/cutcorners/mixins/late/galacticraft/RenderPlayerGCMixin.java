package cn.elytra.gtnh.cutcorners.mixins.late.galacticraft;

import org.spongepowered.asm.mixin.Mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;

import cn.elytra.gtnh.cutcorners.CutCorners;
import micdoodle8.mods.galacticraft.core.client.render.entities.RenderPlayerGC;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;

@Mixin(value = RenderPlayerGC.class, remap = false)
public class RenderPlayerGCMixin {

    @WrapMethod(method = "renderModelS")
    private static void cc$render(RendererLivingEntity inst, EntityLivingBase par1EntityLivingBase, float par2,
        float par3, float par4, float par5, float par6, float par7, Operation<Void> original) {
        if (CutCorners.getStrategy().isDisableGalacticraftThermalPaddingRendering()) {
            return;
        }
        original.call(inst, par1EntityLivingBase, par2, par3, par4, par5, par6, par7);
    }

}
