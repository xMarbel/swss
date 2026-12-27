package com.example.mixin;

import net.minecraft.client.gui.screens.inventory.tooltip.TooltipRenderUtil;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(TooltipRenderUtil.class)
public class TooltipMixin {
    // null = zwykla ciemna ramka zamiast specjalnej
    @ModifyVariable(method = "renderTooltipBackground", at = @At("HEAD"), argsOnly = true)
    private static ResourceLocation signswap$zwyklaRamka(ResourceLocation styl) {
        return null;
    }
}
