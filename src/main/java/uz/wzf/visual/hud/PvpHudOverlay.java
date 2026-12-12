package uz.wzf.visual.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import org.lwjgl.glfw.GLFW;
import uz.wzf.visual.WzfVisualClient;
import uz.wzf.visual.config.WzfConfig;

import java.util.ArrayDeque;
import java.util.Deque;

public class PvpHudOverlay {
    private static final Deque<Long> LEFT_CLICKS = new ArrayDeque<>();
    private static final Deque<Long> RIGHT_CLICKS = new ArrayDeque<>();
    private static boolean prevLmb = false;
    private static boolean prevRmb = false;

    public static void tickInput(MinecraftClient client) {
        long now = System.currentTimeMillis();
        long handle = client.getWindow().getHandle();
        boolean lmb = GLFW.glfwGetMouseButton(handle, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        boolean rmb = GLFW.glfwGetMouseButton(handle, GLFW.GLFW_MOUSE_BUTTON_RIGHT) == GLFW.GLFW_PRESS;
        if (lmb && !prevLmb) LEFT_CLICKS.addLast(now);
        if (rmb && !prevRmb) RIGHT_CLICKS.addLast(now);
        prevLmb = lmb;
        prevRmb = rmb;

        while (!LEFT_CLICKS.isEmpty() && now - LEFT_CLICKS.peekFirst() > 1000L) LEFT_CLICKS.pollFirst();
        while (!RIGHT_CLICKS.isEmpty() && now - RIGHT_CLICKS.peekFirst() > 1000L) RIGHT_CLICKS.pollFirst();
    }

    public static void render(DrawContext ctx, MinecraftClient client) {
        WzfConfig cfg = WzfVisualClient.CONFIG;
        if (!cfg.pvpHudEnabled || client.player == null) return;

        int accent = "ember".equals(cfg.guiAccent) ? 0xFFF97316 : 0xFF38BDF8;

        if (cfg.fpsCounterEnabled) {
            String fpsText = "WZF FPS: " + client.getCurrentFps();
            ctx.fill(8, 8, 92, 24, 0xAA0B111A);
            ctx.drawTextWithShadow(client.textRenderer, fpsText, 13, 12, accent);
        }

        if (cfg.keystrokesEnabled) {
            int kx = 8;
            int ky = 30;
            drawKey(ctx, client, "W", kx + 22, ky, 20, 20, client.options.forwardKey.isPressed(), accent);
            drawKey(ctx, client, "A", kx, ky + 22, 20, 20, client.options.leftKey.isPressed(), accent);
            drawKey(ctx, client, "S", kx + 22, ky + 22, 20, 20, client.options.backKey.isPressed(), accent);
            drawKey(ctx, client, "D", kx + 44, ky + 22, 20, 20, client.options.rightKey.isPressed(), accent);
            drawKey(ctx, client, "SPACE", kx, ky + 44, 64, 16, client.options.jumpKey.isPressed(), accent);

            if (cfg.showCps) {
                String cpsLabel = "LMB " + LEFT_CLICKS.size() + " | RMB " + RIGHT_CLICKS.size();
                ctx.fill(kx, ky + 62, kx + 64, ky + 76, 0xAA0B111A);
                ctx.drawCenteredTextWithShadow(client.textRenderer, cpsLabel, kx + 32, ky + 65, 0xFFE2E8F0);
            }
        }

        if (cfg.armorHudEnabled) {
            int ax = ctx.getScaledWindowWidth() - 28;
            int ay = ctx.getScaledWindowHeight() / 2 - 40;
            int idx = 0;
            for (ItemStack armor : client.player.getArmorItems()) {
                if (!armor.isEmpty()) {
                    int y = ay + idx * 18;
                    ctx.drawItem(armor, ax, y);
                    ctx.drawStackOverlay(client.textRenderer, armor, ax, y);
                    idx++;
                }
            }
        }
    }

    private static void drawKey(DrawContext ctx, MinecraftClient client, String label, int x, int y, int w, int h, boolean pressed, int accent) {
        ctx.fill(x, y, x + w, y + h, pressed ? (0xCC000000 | (accent & 0x00FFFFFF)) : 0xAA0B111A);
        ctx.drawCenteredTextWithShadow(client.textRenderer, label, x + w / 2, y + (h - 8) / 2, pressed ? 0xFF0B111A : 0xFFF1F5F9);
    }
}
