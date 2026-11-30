package net.donila.friend.client;

import net.donila.friend.entity.ЗаказДобычиМеню;
import net.donila.friend.net.ЗаказДобычиПакет;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

@Environment(value = EnvType.CLIENT)
public final class ЗаказДобычиScreen extends HandledScreen<ЗаказДобычиМеню> {
    private static final int ШИРИНА = 176;
    private static final int ВЫСОТА = 190;
    private TextFieldWidget блокПоле;
    private TextFieldWidget число;
    private String изСлота = "";

    public ЗаказДобычиScreen(ЗаказДобычиМеню меню, PlayerInventory твой, Text title) {
        super(меню, твой, title);
        this.backgroundWidth = ШИРИНА;
        this.backgroundHeight = ВЫСОТА;
        this.playerInventoryTitleY = ВЫСОТА - 94;
    }

    @Override
    public void init() {
        super.init();
        this.блокПоле = new TextFieldWidget(this.textRenderer, this.x + 8, this.y + 20, 64, 16, Text.literal("блок"));
        this.блокПоле.setMaxLength(48);
        this.блокПоле.setText("stone");
        this.addDrawableChild(this.блокПоле);
        this.число = new TextFieldWidget(this.textRenderer, this.x + 8, this.y + 45, 60, 16, Text.literal("количество"));
        this.число.setMaxLength(4);
        this.число.setText("64");
        this.addDrawableChild(this.число);
        this.изСлота = "";
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        context.fill(this.x, this.y, this.x + ШИРИНА, this.y + ВЫСОТА, 0xC8101010);
        context.drawBorder(this.x, this.y, ШИРИНА, ВЫСОТА, 0xFFB89040);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Блок из слота перезаписывает поле только когда слот реально изменился.
        if (this.handler.естьОбразец() && !this.handler.блок().equals(this.изСлота)) {
            this.изСлота = this.handler.блок();
            this.блокПоле.setText(this.изСлота);
        }
        super.render(context, mouseX, mouseY, delta);
        context.drawTextWithShadow(this.textRenderer, Text.literal("Блок: имя или образец в слот"), this.x + 8, this.y + 7, 0xFFFFFF);
        context.drawTextWithShadow(this.textRenderer, Text.literal("Штук (1-128), радиус 48"), this.x + 8, this.y + 38, 0xAAAAAA);
        this.drawMouseoverTooltip(context, mouseX, mouseY);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int kx = this.x + 8;
        int ky = this.y + 70;
        int kx2 = this.x + 92;
        if (mouseX >= kx && mouseX < kx + 72 && mouseY >= ky && mouseY < ky + 20) {
            String блок = this.блокПоле.getText().trim();
            if (блок.isEmpty()) {
                блок = "stone";
            }
            int n;
            try {
                n = Integer.parseInt(this.число.getText().trim());
            }
            catch (NumberFormatException fault) {
                n = 64;
            }
            ClientPlayNetworking.send(new ЗаказДобычиПакет(блок, Math.max(1, Math.min(128, n)), false));
            this.close();
            return true;
        }
        if (mouseX >= kx2 && mouseX < kx2 + 72 && mouseY >= ky && mouseY < ky + 20) {
            ClientPlayNetworking.send(new ЗаказДобычиПакет("", 0, true));
            this.close();
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
