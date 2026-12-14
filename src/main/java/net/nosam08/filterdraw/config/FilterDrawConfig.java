package net.nosam08.filterdraw.config;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class FilterDrawConfig {
    // Retain the original key and its broad matching behavior in saved filter lists.
    public static final String SERVER_CUSTOM_ENTRY = "filterdraw:hoplite_legendary";

    public static final String LIST_SAVE_PREFIX = "Save";

    public static final String DEFAULT_LIST_SAVE = LIST_SAVE_PREFIX + " 1";

    public boolean enabled = true;
    public final Map<String, String> servers = new HashMap<>();

    public String profileFor(String address) {
        for (String save : listSaves) {
            String server = servers.getOrDefault(save, "").trim();
            if (!server.isEmpty() && server.equalsIgnoreCase(address)) return save;
        }
        return activeSave();
    }

    /** Names of the saved filter lists, in cycling order. */
    public List<String> listSaves = new ArrayList<>(List.of(DEFAULT_LIST_SAVE));

    public String activeListSave = DEFAULT_LIST_SAVE;

    /** Per-save item IDs (e.g. minecraft:dirt), item tags (e.g. #minecraft:flowers), and special entries. */
    public final Map<String, List<String>> listSaveEntries = new HashMap<>();

    /** Returns the active list save, falling back to the first save, or null when none exist. */
    public String activeSave() {
        if (listSaves.contains(activeListSave)) {
            return activeListSave;
        }
        return listSaves.isEmpty() ? null : listSaves.get(0);
    }

    public List<String> saveEntries(String save) {
        return save == null ? new ArrayList<>() : listSaveEntries.computeIfAbsent(save, k -> new ArrayList<>());
    }

}
