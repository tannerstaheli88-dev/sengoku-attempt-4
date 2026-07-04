/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DSL$TypeReference
 */
import com.mojang.datafixers.DSL;

public class bgr {
    public static final DSL.TypeReference a = bgr.a("level");
    public static final DSL.TypeReference b = bgr.a("player");
    public static final DSL.TypeReference c = bgr.a("chunk");
    public static final DSL.TypeReference d = bgr.a("hotbar");
    public static final DSL.TypeReference e = bgr.a("options");
    public static final DSL.TypeReference f = bgr.a("structure");
    public static final DSL.TypeReference g = bgr.a("stats");
    public static final DSL.TypeReference h = bgr.a("saved_data/command_storage");
    public static final DSL.TypeReference i = bgr.a("saved_data/chunks");
    public static final DSL.TypeReference j = bgr.a("saved_data/map_data");
    public static final DSL.TypeReference k = bgr.a("saved_data/idcounts");
    public static final DSL.TypeReference l = bgr.a("saved_data/raids");
    public static final DSL.TypeReference m = bgr.a("saved_data/random_sequences");
    public static final DSL.TypeReference n = bgr.a("saved_data/structure_feature_indices");
    public static final DSL.TypeReference o = bgr.a("saved_data/scoreboard");
    public static final DSL.TypeReference p = bgr.a("advancements");
    public static final DSL.TypeReference q = bgr.a("poi_chunk");
    public static final DSL.TypeReference r = bgr.a("entity_chunk");
    public static final DSL.TypeReference s = bgr.a("block_entity");
    public static final DSL.TypeReference t = bgr.a("item_stack");
    public static final DSL.TypeReference u = bgr.a("block_state");
    public static final DSL.TypeReference v = bgr.a("flat_block_state");
    public static final DSL.TypeReference w = bgr.a("data_components");
    public static final DSL.TypeReference x = bgr.a("villager_trade");
    public static final DSL.TypeReference y = bgr.a("particle");
    public static final DSL.TypeReference z = bgr.a("entity_name");
    public static final DSL.TypeReference A = bgr.a("entity_tree");
    public static final DSL.TypeReference B = bgr.a("entity");
    public static final DSL.TypeReference C = bgr.a("block_name");
    public static final DSL.TypeReference D = bgr.a("item_name");
    public static final DSL.TypeReference E = bgr.a("game_event_name");
    public static final DSL.TypeReference F = bgr.a("untagged_spawner");
    public static final DSL.TypeReference G = bgr.a("structure_feature");
    public static final DSL.TypeReference H = bgr.a("objective");
    public static final DSL.TypeReference I = bgr.a("team");
    public static final DSL.TypeReference J = bgr.a("recipe");
    public static final DSL.TypeReference K = bgr.a("biome");
    public static final DSL.TypeReference L = bgr.a("multi_noise_biome_source_parameter_list");
    public static final DSL.TypeReference M = bgr.a("world_gen_settings");

    public static DSL.TypeReference a(final String $$0) {
        return new DSL.TypeReference(){

            public String typeName() {
                return $$0;
            }

            public String toString() {
                return "@" + $$0;
            }
        };
    }
}

