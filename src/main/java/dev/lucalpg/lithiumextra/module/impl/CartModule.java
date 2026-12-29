package dev.lucalpg.lithiumextra.module.impl;

import dev.lucalpg.lithiumextra.module.ClientModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CartModule extends ClientModule {
    public enum DisplayMode {
        FULL,
        COMPACT,
        PLAYER_ONLY
    }

    private DisplayMode displayMode = DisplayMode.FULL;
    private String playerCoordinates = "unavailable";
    private String cartCoordinates = "not riding";
    private String cartVelocity = "not riding";
    private String railCoordinates = "not found";
    private boolean ridingMinecart;

    public CartModule() {
        super("Cart");
    }

    @Override
    public void tick(Minecraft client) {
        if (client.player == null || client.level == null) {
            clearWorldSnapshot();
            return;
        }

        var player = client.player;
        playerCoordinates = formatCoordinates(player.getX(), player.getY(), player.getZ());

        if (!(player.getVehicle() instanceof AbstractMinecart cart)) {
            ridingMinecart = false;
            cartCoordinates = "not riding";
            cartVelocity = "not riding";
            railCoordinates = "not found";
            return;
        }

        ridingMinecart = true;
        cartCoordinates = formatCoordinates(cart.getX(), cart.getY(), cart.getZ());
        cartVelocity = formatVelocity(
                cart.getDeltaMovement().x,
                cart.getDeltaMovement().y,
                cart.getDeltaMovement().z
        );

        BlockPos rail = findNearestRail(client, cart.getX(), cart.getY() - 0.1, cart.getZ());
        railCoordinates = rail == null ? "not found nearby" : formatBlockPos(rail);
    }

    public void cycleDisplayMode() {
        DisplayMode[] modes = DisplayMode.values();
        displayMode = modes[(displayMode.ordinal() + 1) % modes.length];
    }

    public void renderHud(Minecraft client, GuiGraphics graphics) {
        if (client.player == null || client.level == null) return;

        List<String> lines = new ArrayList<>();
        lines.add("Lithium Extra++ | Cart: ENABLED");
        lines.add("Display: " + displayMode.name());

        switch (displayMode) {
            case FULL -> {
                lines.add("Player XYZ: " + playerCoordinates);
                lines.add("Minecart: " + (ridingMinecart ? "RIDING" : "NOT RIDING"));
                lines.add("Cart XYZ: " + cartCoordinates);
                lines.add("Velocity: " + cartVelocity);
                lines.add("Rail: " + (railCoordinates.equals("not found nearby") ? "NOT DETECTED" : "DETECTED"));
                lines.add("Rail XYZ: " + railCoordinates);
            }
            case COMPACT -> {
                lines.add("Player: " + playerCoordinates);
                lines.add("Cart: " + (ridingMinecart ? cartCoordinates : "not riding"));
                lines.add("Rail: " + railCoordinates);
            }
            case PLAYER_ONLY -> lines.add("Player XYZ: " + playerCoordinates);
        }

        int width = 0;
        for (String line : lines) width = Math.max(width, client.font.width(line));
        int left = 8;
        int top = 8;
        int lineHeight = 11;
        int bottom = top + lines.size() * lineHeight + 8;

        graphics.fill(left - 4, top - 4, left + width + 4, bottom, 0xA0000000);
        for (int i = 0; i < lines.size(); i++) {
            graphics.drawString(client.font, lines.get(i), left, top + i * lineHeight, 0xFFFFFFFF, true);
        }
    }

    private static BlockPos findNearestRail(Minecraft client, double x, double y, double z) {
        BlockPos origin = BlockPos.containing(x, y, z);
        BlockPos nearest = null;
        double nearestDistance = Double.MAX_VALUE;

        // Search a small 5x3x5 area so slight cart/block alignment differences
        // do not cause the rail directly below the cart to be missed.
        for (int dx = -2; dx <= 2; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                for (int dz = -2; dz <= 2; dz++) {
                    BlockPos candidate = origin.offset(dx, dy, dz);
                    if (!client.level.getBlockState(candidate).is(BlockTags.RAILS)) continue;

                    double centerX = candidate.getX() + 0.5;
                    double centerY = candidate.getY() + 0.5;
                    double centerZ = candidate.getZ() + 0.5;
                    double distance = square(centerX - x) + square(centerY - y) + square(centerZ - z);

                    if (distance < nearestDistance) {
                        nearestDistance = distance;
                        nearest = candidate;
                    }
                }
            }
        }
        return nearest;
    }

    private void clearWorldSnapshot() {
        playerCoordinates = "unavailable";
        cartCoordinates = "not riding";
        cartVelocity = "not riding";
        railCoordinates = "not found";
        ridingMinecart = false;
    }

    private static double square(double value) {
        return value * value;
    }

    private static String formatCoordinates(double x, double y, double z) {
        return String.format(Locale.ROOT, "%.2f, %.2f, %.2f", x, y, z);
    }

    private static String formatVelocity(double x, double y, double z) {
        return String.format(Locale.ROOT, "%.3f, %.3f, %.3f", x, y, z);
    }

    private static String formatBlockPos(BlockPos pos) {
        return pos.getX() + ", " + pos.getY() + ", " + pos.getZ();
    }
}
