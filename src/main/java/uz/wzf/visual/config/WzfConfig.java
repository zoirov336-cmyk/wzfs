package uz.wzf.visual.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class WzfConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance()
            .getConfigDir().resolve("wzf_visual.json");

    public String modName = "WZF_VISUAL";

    // Cosmetics & New Year Seasonal
    public boolean fieryWingsEnabled = true;
    public float fieryWingsScale = 1.15f;
    public float fieryWingsFlapSpeed = 1.10f;
    public float fieryWingsFlameIntensity = 0.90f;

    public boolean lionPetEnabled = false;
    public float lionPetDistance = 1.45f;
    public boolean lionPetManeGlow = true;
    public boolean lionPetOrbitMode = false;

    public boolean santaHatEnabled = true;
    public boolean santaHatPomPomBounce = true;
    public boolean winterHaloEnabled = true;
    public float winterHaloSpeed = 1.00f;
    public boolean winterCapeEnabled = true;

    // Winter Atmosphere
    public boolean snowfallEnabled = false;
    public int snowfallDensity = 75;
    public float snowfallWindSpeed = 1.00f;
    public boolean winterSkyTint = true;
    public boolean softFog = true;

    // PvP HUD & Comfort
    public boolean pvpHudEnabled = true;
    public boolean keystrokesEnabled = true;
    public boolean showCps = true;
    public boolean armorHudEnabled = true;
    public boolean fpsCounterEnabled = true;
    public boolean lowFireEnabled = true;
    public float lowFireScale = 0.45f;
    public boolean noHurtCamEnabled = true;
    public boolean fullBrightEnabled = true;

    // FPS Optimization
    public String fpsPreset = "maximum";
    public int particleLimit = 120;
    public boolean entityCulling = true;
    public boolean disableBlockBreakParticles = true;
    public boolean fastClouds = true;
    public boolean smoothFpsStabilizer = true;
    public boolean reduceWeatherOverdraw = true;
    public String guiAccent = "arctic";

    public static WzfConfig loadOrCreate() {
        if (Files.exists(CONFIG_PATH)) {
            try {
                String raw = Files.readString(CONFIG_PATH);
                WzfConfig loaded = GSON.fromJson(raw, WzfConfig.class);
                if (loaded != null) return loaded;
            } catch (IOException ignored) {}
        }
        WzfConfig cfg = new WzfConfig();
        cfg.save();
        return cfg;
    }

    public void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            Files.writeString(CONFIG_PATH, GSON.toJson(this));
        } catch (IOException ignored) {}
    }
}
