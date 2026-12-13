package mod.azure.doom.client.gui;

import mod.azure.doom.MCDoom;
import mod.azure.doom.network.CraftingPacket;
import mod.azure.doom.recipes.GunTableRecipe;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class GunTableScreen extends AbstractContainerScreen<GunTableScreenHandler> {
    private static final Identifier TEXTURE = MCDoom.modResource("textures/gui/gun_table_gui.png");
    private final WidgetButtonPage[] offers = new WidgetButtonPage[7];
    private int selectedIndex;
    private int indexStartOffset;
    private boolean scrolling;

    public GunTableScreen(GunTableScreenHandler handler, Inventory inventory, Component title) {
        super(handler, inventory, title, 300, 166);
        this.inventoryLabelX = 107;
    }

    private void syncRecipeIndex() {
        this.menu.setRecipeIndex(this.selectedIndex);
        this.menu.switchTo(this.selectedIndex);
        CraftingPacket.send(this.selectedIndex);
    }

    @Override
    protected void init() {
        super.init();
        int i = (this.width - this.imageWidth) / 2;
        int j = (this.height - this.imageHeight) / 2;
        int k = j + 18;

        for (int l = 0; l < 7; ++l) {
            this.offers[l] = this.addRenderableWidget(new WidgetButtonPage(i, k, l, button -> {
                if (button instanceof WidgetButtonPage widgetButtonPage) {
                    this.selectedIndex = widgetButtonPage.getIndex() + this.indexStartOffset;
                    this.syncRecipeIndex();
                }
            }));
            k += 20;
        }
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
        graphics.text(this.font, this.title, (75 + this.imageWidth / 2 - this.font.width(this.title) / 2), 6, 0xFF404040, false);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractBackground(graphics, mouseX, mouseY, delta);
        int i = ((this.width - this.imageWidth) / 2) - 5;
        int j = (this.height - this.imageHeight) / 2;
        graphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, i, j, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 512, 256);
        var recipes = this.menu.getRecipes();
        if (!recipes.isEmpty())
            this.renderScrollbar(graphics, (this.width - this.imageWidth) / 2, j, recipes);
    }

    private void renderScrollbar(GuiGraphicsExtractor graphics, int x, int y, List<RecipeHolder<GunTableRecipe>> tradeOffers) {
        int i = tradeOffers.size() + 1 - 7;
        if (i > 1) {
            int j = 139 - (27 + (i - 1) * 139 / i);
            int k = 1 + j / i + 139 / i;
            int m = Math.min(113, this.indexStartOffset * k);
            if (this.indexStartOffset == i - 1) {
                m = 113;
            }

            graphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, x + 113, y + 18 + m, 0.0F, 199.0F, 6, 27, 512, 256);
        } else {
            graphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, x + 113, y + 18, 6.0F, 199.0F, 6, 27, 512, 256);
        }
    }

    @Override
    public void extractContents(@NotNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractContents(graphics, mouseX, mouseY, delta);
        List<RecipeHolder<GunTableRecipe>> tradeOfferList = this.menu.getRecipes();
        if (tradeOfferList.isEmpty())
            return;

        int i = (this.width - this.imageWidth) / 2;
        int j = (this.height - this.imageHeight) / 2;
        int yPos = j + 17;
        int xPos = i + 3;
        int m = 0;
        for (RecipeHolder<GunTableRecipe> recipeHolder : tradeOfferList) {
            if (this.canScroll(tradeOfferList.size()) && (m < this.indexStartOffset || m >= 7 + this.indexStartOffset)) {
                ++m;
                continue;
            }
            GunTableRecipe gunTableRecipe = recipeHolder.value();
            ItemStack output = gunTableRecipe.output();
            int n = yPos + 2;
            this.renderIngredients(graphics, gunTableRecipe, xPos, n);
            graphics.fakeItem(output, i + 24 + 68, n);
            graphics.itemDecorations(this.font, output, i + 24 + 68, n);
            yPos += 20;
            ++m;
        }

        for (WidgetButtonPage widgetButtonPage : this.offers) {
            if (widgetButtonPage.isHovered())
                widgetButtonPage.extractToolTip(graphics, mouseX, mouseY);
            widgetButtonPage.visible = widgetButtonPage.index < tradeOfferList.size();
        }
    }

    private void renderIngredients(GuiGraphicsExtractor graphics, GunTableRecipe gunTableRecipe, int x, int y) {
        for (int i = 0; i < gunTableRecipe.ingredients().size(); i++) {
            var display = gunTableRecipe.getIngredientForSlot(i).items().findFirst();
            if (display.isEmpty())
                continue;
            ItemStack stack = new ItemStack(display.get(), gunTableRecipe.countRequired(i));
            graphics.fakeItem(stack, x, y);
            graphics.itemDecorations(this.font, stack, x, y);
            x += 16;
        }
    }

    private boolean canScroll(int listSize) {
        return listSize > 7;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        int i = this.menu.getRecipes().size();
        if (this.canScroll(i)) {
            int j = i - 7;
            this.indexStartOffset = Mth.clamp((int) (this.indexStartOffset - scrollY), 0, j);
        }
        return true;
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double deltaX, double deltaY) {
        int i = this.menu.getRecipes().size();
        if (this.scrolling) {
            int j = this.topPos + 18;
            int k = j + 139;
            int l = i - 7;
            float f = ((float) event.y() - j - 13.5F) / ((k - j) - 27.0F);
            f = f * l + 0.5F;
            this.indexStartOffset = Mth.clamp((int) f, 0, l);
            return true;
        }
        return super.mouseDragged(event, deltaX, deltaY);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        this.scrolling = false;
        var i = (this.width - this.imageWidth) / 2;
        var j = (this.height - this.imageHeight) / 2;
        if (this.canScroll(this.menu.getRecipes().size()) && event.x() > (i + 94) && event.x() < (i + 94 + 6) && event.y() > (j + 18) && event.y() <= (j + 18 + 139 + 1))
            this.scrolling = true;
        return super.mouseClicked(event, doubleClick);
    }

    class WidgetButtonPage extends Button.Plain {

        final int index;

        public WidgetButtonPage(int x, int y, int index, OnPress onPress) {
            super(x, y, 112, 20, CommonComponents.EMPTY, onPress, DEFAULT_NARRATION);
            this.index = index;
            this.visible = false;
        }

        public int getIndex() {
            return this.index;
        }

        public void extractToolTip(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
            List<RecipeHolder<GunTableRecipe>> recipes = menu.getRecipes();
            if (!this.isHovered || recipes.size() <= this.index + indexStartOffset)
                return;
            var recipe = recipes.get(this.index + indexStartOffset).value();
            if (mouseX > this.getX() + 65) {
                graphics.setTooltipForNextFrame(font, recipe.output(), mouseX, mouseY);
            } else {
                int slot = (mouseX - this.getX() - 3) / 16;
                if (slot >= 0 && slot < recipe.ingredients().size())
                    recipe.getIngredientForSlot(slot).items().findFirst()
                            .ifPresent(item -> graphics.setTooltipForNextFrame(font, new ItemStack(item), mouseX, mouseY));
            }
        }
    }
}
