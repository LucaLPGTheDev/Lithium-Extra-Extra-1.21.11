package dev.lucalpg.lithiumextra;

import com.mojang.blaze3d.platform.InputConstants;
import dev.lucalpg.lithiumextra.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public final class LithiumExtraClient implements ClientModInitializer {
    private static final ModuleManager MODULES = new ModuleManager();

    @Override
    public void onInitializeClient() {
        KeyMapping toggleModules = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.lithium_extra_extra.open_debug_menu",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_SEMICOLON,
                KeyMapping.Category.MISC
        ));
        KeyMapping cycleDisplay = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.lithium_extra_extra.cycle_diagnostic_display",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_F8,
                KeyMapping.Category.MISC
        ));

        // One shared tick handler owns all module and keybind updates.
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleModules.consumeClick()) {
                MODULES.toggleAll(client);
            }
            while (cycleDisplay.consumeClick()) {
                MODULES.cycleDisplayMode();
            }
            MODULES.tick(client);
        });

        // Use the current Fabric HUD API rather than the deprecated HudRenderCallback.
        HudElementRegistry.attachElementBefore(
                VanillaHudElements.CHAT,
                Identifier.fromNamespaceAndPath("lithium_extra_extra", "diagnostics"),
                (graphics, deltaTracker) -> MODULES.renderHud(net.minecraft.client.Minecraft.getInstance(), graphics)
        );
    }
}
