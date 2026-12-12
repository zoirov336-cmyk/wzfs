package uz.wzf.visual;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import uz.wzf.visual.config.WzfConfig;
import uz.wzf.visual.cosmetics.LionPetRenderer;
import uz.wzf.visual.cosmetics.WinterSnowRenderer;
import uz.wzf.visual.gui.WzfClickGuiScreen;
import uz.wzf.visual.hud.PvpHudOverlay;

public class WzfVisualClient implements ClientModInitializer {
    public static final String MOD_ID = "wzf_visual";
    public static WzfConfig CONFIG;
    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        CONFIG = WzfConfig.loadOrCreate();

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.wzf_visual.open_gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.wzf_visual"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            while (openGuiKey.wasPressed()) {
                client.setScreen(new WzfClickGuiScreen(client.currentScreen));
            }
            LionPetRenderer.tick(client);
            WinterSnowRenderer.tick(client);
            PvpHudOverlay.tickInput(client);
        });

        HudRenderCallback.EVENT.register((drawContext, renderTickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.options.hudHidden || client.player == null) return;
            PvpHudOverlay.render(drawContext, client);
        });

        WorldRenderEvents.AFTER_ENTITIES.register(context -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.world == null) return;
            LionPetRenderer.render(context);
            WinterSnowRenderer.render(context);
        });
    }
}
