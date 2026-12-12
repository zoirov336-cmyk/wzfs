package uz.wzf.visual.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import uz.wzf.visual.WzfVisualClient;
import uz.wzf.visual.config.WzfConfig;

public class WzfClickGuiScreen extends Screen {
    private final Screen parent;

    public WzfClickGuiScreen(Screen parent) {
        super(Text.literal("WZF_VISUAL 1.21.4 — ClickGUI"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        WzfConfig cfg = WzfVisualClient.CONFIG;
        int colW = 148;
        int gap = 12;
        int totalW = colW * 4 + gap * 3;
        int startX = (this.width - totalW) / 2;
        int topY = 58;

        // Column 1: Cosmetics
        addToggle(startX, topY, colW, "Olovli Qanot", () -> cfg.fieryWingsEnabled, v -> cfg.fieryWingsEnabled = v);
        addToggle(startX, topY + 26, colW, "Pet Sher (3D)", () -> cfg.lionPetEnabled, v -> cfg.lionPetEnabled = v);
        addToggle(startX, topY + 52, colW, "Yangi Yil Shlyapasi", () -> cfg.santaHatEnabled, v -> cfg.santaHatEnabled = v);
        addToggle(startX, topY + 78, colW, "Muzli Halo", () -> cfg.winterHaloEnabled, v -> cfg.winterHaloEnabled = v);
        addToggle(startX, topY + 104, colW, "Qishki Plash", () -> cfg.winterCapeEnabled, v -> cfg.winterCapeEnabled = v);

        // Column 2: New Year & Winter Atmosphere
        int c2 = startX + colW + gap;
        addToggle(c2, topY, colW, "Qor Yog'ishi", () -> cfg.snowfallEnabled, v -> cfg.snowfallEnabled = v);
        addToggle(c2, topY + 26, colW, "Qishki Osmon", () -> cfg.winterSkyTint, v -> cfg.winterSkyTint = v);
        addToggle(c2, topY + 52, colW, "Yumshoq Tuman", () -> cfg.softFog, v -> cfg.softFog = v);
        addToggle(c2, topY + 78, colW, "Sher Olov Yoli", () -> cfg.lionPetManeGlow, v -> cfg.lionPetManeGlow = v);

        // Column 3: PvP HUD & Comfort
        int c3 = startX + (colW + gap) * 2;
        addToggle(c3, topY, colW, "PvP HUD Master", () -> cfg.pvpHudEnabled, v -> cfg.pvpHudEnabled = v);
        addToggle(c3, topY + 26, colW, "Keystrokes + CPS", () -> cfg.keystrokesEnabled, v -> cfg.keystrokesEnabled = v);
        addToggle(c3, topY + 52, colW, "Armor HUD", () -> cfg.armorHudEnabled, v -> cfg.armorHudEnabled = v);
        addToggle(c3, topY + 78, colW, "FPS Ko'rsatkich", () -> cfg.fpsCounterEnabled, v -> cfg.fpsCounterEnabled = v);
        addToggle(c3, topY + 104, colW, "Past Olov (LowFire)", () -> cfg.lowFireEnabled, v -> cfg.lowFireEnabled = v);
        addToggle(c3, topY + 130, colW, "NoHurtCam", () -> cfg.noHurtCamEnabled, v -> cfg.noHurtCamEnabled = v);
        addToggle(c3, topY + 156, colW, "FullBright", () -> cfg.fullBrightEnabled, v -> cfg.fullBrightEnabled = v);

        // Column 4: FPS Boost
        int c4 = startX + (colW + gap) * 3;
        addToggle(c4, topY, colW, "Entity Culling", () -> cfg.entityCulling, v -> cfg.entityCulling = v);
        addToggle(c4, topY + 26, colW, "Block Particle Off", () -> cfg.disableBlockBreakParticles, v -> cfg.disableBlockBreakParticles = v);
        addToggle(c4, topY + 52, colW, "Tezkor Bulutlar", () -> cfg.fastClouds, v -> cfg.fastClouds = v);
        addToggle(c4, topY + 78, colW, "Ob-havo Optim.", () -> cfg.reduceWeatherOverdraw, v -> cfg.reduceWeatherOverdraw = v);

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Saqlash va Yopish"), btn -> {
            cfg.save();
            this.close();
        }).dimensions(this.width / 2 - 70, this.height - 38, 140, 22).build());
    }

    private interface BoolGetter { boolean get(); }
    private interface BoolSetter { void set(boolean v); }

    private void addToggle(int x, int y, int w, String label, BoolGetter getter, BoolSetter setter) {
        this.addDrawableChild(ButtonWidget.builder(formatLabel(label, getter.get()), btn -> {
            boolean next = !getter.get();
            setter.set(next);
            btn.setMessage(formatLabel(label, next));
            WzfVisualClient.CONFIG.save();
        }).dimensions(x, y, w, 22).build());
    }

    private Text formatLabel(String label, boolean active) {
        return Text.literal(label + ": " + (active ? "ON" : "OFF"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        context.fill(16, 16, this.width - 16, this.height - 16, 0xCC0B111A);
        context.drawCenteredTextWithShadow(this.textRenderer, "WZF_VISUAL 1.21.4 — Kosmetika, PvP & FPS Boost GUI", this.width / 2, 26, 0x38BDF8);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        if (this.client != null) this.client.setScreen(this.parent);
    }
}
