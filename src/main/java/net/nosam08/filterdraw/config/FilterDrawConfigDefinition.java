package net.nosam08.filterdraw.config;

import java.util.ArrayList;
import java.util.List;
import main.walksy.lib.api.WalksyLibConfig;
import main.walksy.lib.api.config.Config;
import main.walksy.lib.api.config.PathUtils;
import main.walksy.lib.api.config.option.Category;
import main.walksy.lib.api.config.option.OptionGroup;
import main.walksy.lib.api.config.option.Options;
import net.nosam08.filterdraw.FilterDrawClient;

public class FilterDrawConfigDefinition implements WalksyLibConfig {

    @Override
    public Config define() {
        final FilterDrawConfig def = new FilterDrawConfig();
        final FilterDrawConfig cfg = FilterDrawClient.CONFIG;

        final OptionGroup general = OptionGroup.builder("General")
            .option(Options.ofBoolean("Enable Filter Draw",
                () -> cfg.enabled, def.enabled, v -> cfg.enabled = v)
                .description("Quick-move matching stacks once when a chest opens.")
                .build())
            .build();

        final OptionGroup listGroup = OptionGroup.builder("List Saves")
            .option(Options.ofString("Active Save",
                () -> cfg.activeListSave, def.activeListSave, v -> cfg.activeListSave = v)
                .visibility(() -> false)
                .build())
            .option(Options.ofPageList("Saves",
                () -> cfg.listSaves, new ArrayList<>(def.listSaves), v -> cfg.listSaves = new ArrayList<>(v))
                .newEntryName(FilterDrawConfig.LIST_SAVE_PREFIX)
                .options(save -> List.of(
                    Options.ofBoolean("Active",
                        () -> save.equals(cfg.activeSave()), false, v -> {
                            if (v) {
                                cfg.activeListSave = save;
                            }
                        })
                        .description("Use this save when no server address matches.")
                        .build(),
                    Options.ofString("Server Address",
                        () -> cfg.servers.getOrDefault(save, ""), "", v -> cfg.servers.put(save, v))
                        .description("Optional. Enter the multiplayer address exactly as saved, including any port. The first match overrides Active.")
                        .build(),
                    Options.ofSelectionList("Filtered Items & Tags",
                        () -> cfg.saveEntries(save), new ArrayList<>(),
                        v -> cfg.listSaveEntries.put(save, new ArrayList<>(v)), FilterEntries.INSTANCE)
                        .description("Choose items, tags, Hoplite Legendaries, or Hoplite Items. Use minecraft:player_head for all player heads.")
                        .noSpaces()
                        .build(),
                    Options.ofButton("Clear Filter List", () -> cfg.saveEntries(save).clear())
                        .description("Remove every entry from this save.")
                        .build()
                ))
                .onRemoved(save -> {
                    cfg.servers.remove(save);
                    cfg.listSaveEntries.remove(save);
                })
                .onRenamed((from, to) -> {
                    String server = cfg.servers.remove(from);
                    if (server != null) cfg.servers.put(to, server);
                    List<String> entries = cfg.listSaveEntries.remove(from);
                    if (entries != null) {
                        cfg.listSaveEntries.put(to, entries);
                    }
                    if (from.equals(cfg.activeListSave)) {
                        cfg.activeListSave = to;
                    }
                })
                .description("Add a named save for each server or switch manually with Active.")
                .build())
            .build();

        return Config.builder()
            .path(PathUtils.ofConfigDir("filterdraw"))
            .category(Category.builder("General").group(general).build())
            .category(Category.builder("List Saves").group(listGroup).build())
            .build();
    }
}
