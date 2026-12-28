package dev.lucalpg.lithiumextra.module;

import dev.lucalpg.lithiumextra.module.impl.CartModule;
import net.minecraft.client.Minecraft;

import java.util.List;

public final class ModuleManager {
    private final List<ClientModule> modules = List.of(new CartModule());

    public void toggleAll(Minecraft client) {
        boolean enable = modules.stream().anyMatch(module -> !module.isEnabled());
        modules.forEach(module -> module.setEnabled(client, enable));
    }

    public void tick(Minecraft client) {
        for (ClientModule module : modules) {
            if (module.isEnabled()) module.tick(client);
        }
    }

    public List<ClientModule> modules() {
        return modules;
    }
}
