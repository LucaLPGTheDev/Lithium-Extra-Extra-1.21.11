package dev.lucalpg.lithiumextra.module;

import dev.lucalpg.lithiumextra.module.impl.CartModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.List;

public final class ModuleManager {
    private final CartModule cartModule = new CartModule();
    private final List<ClientModule> modules = List.of(cartModule);

    public void toggleAll(Minecraft client) {
        boolean enable = modules.stream().anyMatch(module -> !module.isEnabled());
        modules.forEach(module -> module.setEnabled(client, enable));
    }

    public void tick(Minecraft client) {
        for (ClientModule module : modules) {
            if (module.isEnabled()) module.tick(client);
        }
    }

    public void cycleDisplayMode() {
        cartModule.cycleDisplayMode();
    }

    public void renderHud(Minecraft client, GuiGraphics graphics) {
        if (cartModule.isEnabled()) cartModule.renderHud(client, graphics);
    }

    public List<ClientModule> modules() {
        return modules;
    }
}
