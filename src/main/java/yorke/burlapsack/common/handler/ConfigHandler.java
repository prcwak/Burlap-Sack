package yorke.burlapsack.common.handler;

import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.ArrayList;
import java.util.List;

public class ConfigHandler {

    public static ModConfigSpec CONFIG;
    public static ModConfigSpec.ConfigValue<List<? extends String>> sackBlacklist;
    private static final ModConfigSpec.Builder CONFIG_BUILDER = new ModConfigSpec.Builder();

    static {
        buildConfig();
        CONFIG = CONFIG_BUILDER.build();
    }

    private static void buildConfig() {
        CONFIG_BUILDER.push("General");
        CONFIG_BUILDER.comment("A list of entity IDs to blacklist from the Burlap Sack. eg [\"llama\", \"chicken\", \"pig\"]");
        sackBlacklist = CONFIG_BUILDER.defineList("blacklist", new ArrayList<String>(), o -> o instanceof String);
        CONFIG_BUILDER.pop();
    }

}
