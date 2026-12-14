package net.nosam08.filterdraw;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ClickType;
import net.nosam08.filterdraw.config.FilterDrawConfig;
import java.lang.ref.WeakReference;

public class FilterDrawClient implements ClientModInitializer {
    public static final FilterDrawConfig CONFIG = new FilterDrawConfig();
    private static final FilterMatcher MATCHER = new FilterMatcher();
    private static WeakReference<ChestMenu> last = new WeakReference<>(null);

    @Override
    public void onInitializeClient() {
        // WalksyLib loads the config. The packet hook handles the initial contents.
    }

    public static void onContents(int id) {
        Minecraft client = Minecraft.getInstance();
        var player = client.player;
        if (player == null || client.gameMode == null || !(client.screen instanceof ContainerScreen screen)
                || !(player.containerMenu instanceof ChestMenu menu) || screen.getMenu() != menu
                || menu.containerId != id || last.get() == menu) return;

        // A server correction may resend the entire menu. Never repeat the transfer.
        last = new WeakReference<>(menu);
        if (!CONFIG.enabled || player.isSpectator() || !menu.getCarried().isEmpty()) return;
        var server = client.getCurrentServer();
        String profile = CONFIG.profileFor(server == null ? "" : server.ip);
        if (profile == null) return;
        MATCHER.updateIfNeeded(CONFIG.saveEntries(profile));
        for (int i = 0; i < menu.getRowCount() * 9; i++) {
            var slot = menu.getSlot(i);
            if (slot.mayPickup(player) && MATCHER.matches(slot.getItem())) {
                client.gameMode.handleInventoryMouseClick(id, i, 0, ClickType.QUICK_MOVE, player);
            }
        }
    }
}
