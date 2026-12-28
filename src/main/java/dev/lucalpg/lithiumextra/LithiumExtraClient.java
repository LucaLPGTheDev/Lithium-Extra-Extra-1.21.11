package dev.lucalpg.lithiumextra;

import com.mojang.blaze3d.platform.InputConstants;
import dev.lucalpg.lithiumextra.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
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

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleModules.consumeClick()) {
                MODULES.toggleAll(client);
            }
            MODULES.tick(client);
        });
    }
}
