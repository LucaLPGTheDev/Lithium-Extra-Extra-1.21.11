package dev.lucalpg.lithiumextra.module.impl;

import dev.lucalpg.lithiumextra.module.ClientModule;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;

import java.util.Locale;

public final class CartModule extends ClientModule {
    private int sampleTicks;

    public CartModule() {
        super("Cart");
    }

    @Override
    public void tick(Minecraft client) {
        if (client.player == null || client.level == null) return;

        Entity vehicle = client.player.getVehicle();
        if (!(vehicle instanceof AbstractMinecart cart)) return;

        if (++sampleTicks < 10) return;
        sampleTicks = 0;

        BlockPos underCart = BlockPos.containing(cart.getX(), cart.getY() - 0.1, cart.getZ());
        BlockPos railPos = findRail(client, underCart);
        String rail = railPos == null ? "none" : formatBlockPos(railPos);

        String position = String.format(
                Locale.ROOT, "%.2f, %.2f, %.2f",
                cart.getX(), cart.getY(), cart.getZ()
        );
        String velocity = String.format(
                Locale.ROOT, "%.3f, %.3f, %.3f",
                cart.getDeltaMovement().x,
                cart.getDeltaMovement().y,
                cart.getDeltaMovement().z
        );

        client.player.displayClientMessage(
                Component.literal("[Cart] XYZ " + position + " | velocity " + velocity + " | rail " + rail),
                true
        );
    }

    private static BlockPos findRail(Minecraft client, BlockPos center) {
        for (int dy = 1; dy >= -1; dy--) {
            BlockPos candidate = center.offset(0, dy, 0);
            if (client.level.getBlockState(candidate).is(BlockTags.RAILS)) return candidate;
        }
        return null;
    }

    private static String formatBlockPos(BlockPos pos) {
        return pos.getX() + ", " + pos.getY() + ", " + pos.getZ();
    }
}
