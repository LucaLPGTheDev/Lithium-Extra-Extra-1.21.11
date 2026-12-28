package dev.lucalpg.lithiumextra.module;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public abstract class ClientModule {
    private final String name;
    private boolean enabled;

    protected ClientModule(String name) {
        this.name = name;
    }

    public final String name() {
        return name;
    }

    public final boolean isEnabled() {
        return enabled;
    }

    public final void setEnabled(Minecraft client, boolean enabled) {
        if (this.enabled == enabled) return;
        this.enabled = enabled;
        if (enabled) onEnable(client);
        else onDisable(client);

        if (client.player != null) {
            client.player.displayClientMessage(
                    Component.literal("[Lithium Extra] " + name + (enabled ? " enabled" : " disabled")),
                    false
            );
        }
    }

    protected void onEnable(Minecraft client) {}
    protected void onDisable(Minecraft client) {}
    public abstract void tick(Minecraft client);
}
