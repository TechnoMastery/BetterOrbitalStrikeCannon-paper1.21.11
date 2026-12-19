package net.minheur.betterosc;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.jspecify.annotations.NonNull;

import java.util.UUID;

public final class ExecutorHandler implements Listener {
    private final Betterosc plugin;
    public ExecutorHandler(Betterosc plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInteract(@NonNull PlayerInteractEvent event) {
        Action action = event.getAction();
        if (action.isLeftClick()) return;

        Player player = event.getPlayer();
        ItemStack stack = event.getItem();

        if (stack == null || stack.getType().isAir()) return;

        PersistentDataContainer pdc = (PersistentDataContainer) stack.getPersistentDataContainer();

        String uuidString = pdc.get(
                new NamespacedKey(plugin, "uuid"), PersistentDataType.STRING
        );
        if (uuidString == null) return;
        UUID uuid;
        try {
            uuid = UUID.fromString(uuidString);
        } catch (IllegalArgumentException e) {
            return;
        }

        String type = pdc.get(
                new NamespacedKey(plugin, "oc_type"), PersistentDataType.STRING
        );
        if (type == null) return;

        if (stack.getType() == Material.CROSSBOW) {
            // todo: check crossbow loaded
            switch (type) { // todo: fill
                default: return;
            }
        }

        if (stack.getType() == Material.FISHING_ROD) {
            switch (type) { // todo: fill
                default: return;
            }
        }
    }

}
