package gg.catclient;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.client.gui.widget.ButtonWidget;

public class CatMenuScreen extends Screen {
    private int tab = 0;
    public CatMenuScreen() { super(Text.literal("Cat Client")); }

    @Override protected void init() {
        int cx = width / 2;
        addDrawableChild(ButtonWidget.builder(Text.literal("MODS"), b -> { tab = 0; clearAndInit(); })
            .dimensions(cx - 154, 48, 96, 22).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("COSMETICS"), b -> { tab = 1; clearAndInit(); })
            .dimensions(cx - 50, 48, 104, 22).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("SOCIAL"), b -> { tab = 2; clearAndInit(); })
            .dimensions(cx + 62, 48, 92, 22).build());
        if (tab == 1) {
            addDrawableChild(ButtonWidget.builder(Text.literal("Buy • Cat Ears (5)"), b -> CatData.buy("cat_ears", 5))
                .dimensions(cx - 90, 112, 180, 22).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Buy • Star Wings (15)"), b -> CatData.buy("star_wings", 15))
                .dimensions(cx - 90, 140, 180, 22).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Buy • Logo Cape (25)"), b -> CatData.buy("logo_cape", 25))
                .dimensions(cx - 90, 168, 180, 22).build());
        }
    }

    @Override public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);
        int cx = width / 2;
        ctx.fill(cx - 170, 24, cx + 170, height - 24, 0xE8171B2B);
        ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("✦ CAT CLIENT ✦"), cx, 30, 0xFFFFB8D2);
        ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("CAT POINTS  •  " + CatData.points), cx, 82, 0xFFB8F3FF);
        if (tab == 0) {
            ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("Client modules"), cx, 112, 0xFFFFFFFF);
            ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("50-module framework: coming in future updates"), cx, 134, 0xFFB9C4D8);
            ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("Fabric client • Right Shift to open"), cx, 158, 0xFFB9C4D8);
        } else if (tab == 1) {
            ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("Cosmetic shop — earn 1 point per active play minute"), cx, 102, 0xFFFFFFFF);
            ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("Equipped: " + CatData.equipped), cx, 202, 0xFFFFD1E2);
        } else {
            ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("Friends & hosted worlds"), cx, 120, 0xFFFFFFFF);
            ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("Online friends / world relay require a server service."), cx, 144, 0xFFB9C4D8);
        }
        super.render(ctx, mouseX, mouseY, delta);
    }
    @Override public boolean shouldPause() { return false; }
}
