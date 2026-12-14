import net.nosam08.filterdraw.config.FilterDrawConfig;

public class ProfileTest {
    public static void main(String[] args) {
        var config = new FilterDrawConfig();
        config.listSaves.add("Survival");
        config.servers.put("Survival", "play.example.org:25566");
        config.saveEntries("Survival").add("minecraft:diamond");
        assert config.profileFor("PLAY.example.org:25566").equals("Survival");
        assert config.profileFor("play.example.org").equals("Save 1");
        assert config.saveEntries(config.profileFor("")).isEmpty();
        config.activeListSave = "Survival";
        assert config.profileFor("").equals("Survival");
        config.listSaves.remove("Survival");
        assert config.profileFor("play.example.org:25566").equals("Save 1");
        config.listSaves.clear();
        assert config.profileFor("") == null;
    }
}
