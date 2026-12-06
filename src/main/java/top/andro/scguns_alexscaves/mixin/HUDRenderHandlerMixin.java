package top.andro.scguns_alexscaves.mixin;

import com.github.alexmodguy.alexscaves.server.block.ACBlockRegistry;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import top.andro.scguns_alexscaves.init.ModItems;
import top.ribs.scguns.client.handler.HUDRenderHandler;

@Mixin(HUDRenderHandler.class)
public class HUDRenderHandlerMixin {
    @Shadow
    private static ItemStack cachedGunStack;
    @Shadow
    private static TextureAtlasSprite cachedAmmoSprite;
    @Shadow
    private static Item cachedAmmoItem;



    @WrapMethod(method = "renderAmmoTypeTexture", remap = false)
    private static void renderAmmoTypeTexture(ItemStack ammoItemStack, int x, int y, GuiGraphics guiGraphics, Minecraft mc, Operation<Void> original) {
        if (cachedGunStack.is(ModItems.REDSTONE_COMPARATOR.get())) {
            if (ammoItemStack.is(Blocks.REDSTONE_BLOCK.asItem())) {
                Item currentAmmoItem = Blocks.REDSTONE_BLOCK.asItem();

                RenderSystem.setShaderTexture(0, InventoryMenu.BLOCK_ATLAS);
                int iconSize = 16;
                guiGraphics.blit(
                        new ResourceLocation("minecraft", "textures/block/redstone_block.png"),
                        x, y,
                        0, 0,
                        iconSize, iconSize,
                        16, 16
                );
            }
        }
        else if (cachedGunStack.is(ModItems.GUANO_CANNON.get())) {
            if (ammoItemStack.is(ACBlockRegistry.GUANO_BLOCK.get().asItem())) {
                Item currentAmmoItem = ACBlockRegistry.GUANO_BLOCK.get().asItem();

                RenderSystem.setShaderTexture(0, InventoryMenu.BLOCK_ATLAS);
                int iconSize = 16;
                guiGraphics.blit(
                        new ResourceLocation("alexscaves", "textures/block/guano.png"),
                        x, y,
                        0, 0,
                        iconSize, iconSize,
                        16, 16
                );
            }
        }
        else {
            original.call(ammoItemStack, x, y, guiGraphics, mc);
        }
    }

}