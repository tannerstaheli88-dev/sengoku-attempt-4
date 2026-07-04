/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class eve {
    public static final evd a = eve.a("inverted", euz.a);
    public static final evd b = eve.a("any_of", euq.a);
    public static final evd c = eve.a("all_of", eup.a);
    public static final evd d = eve.a("random_chance", evh.a);
    public static final evd e = eve.a("random_chance_with_enchanted_bonus", evi.a);
    public static final evd f = eve.a("entity_properties", evf.a);
    public static final evd g = eve.a("killed_by_player", evg.a);
    public static final evd h = eve.a("entity_scores", eux.a);
    public static final evd i = eve.a("block_state_property", evb.a);
    public static final evd j = eve.a("match_tool", evj.a);
    public static final evd k = eve.a("table_bonus", eur.a);
    public static final evd l = eve.a("survives_explosion", euy.a);
    public static final evd m = eve.a("damage_source_properties", euv.a);
    public static final evd n = eve.a("location_check", eva.a);
    public static final evd o = eve.a("weather_check", evm.a);
    public static final evd p = eve.a("reference", eut.a);
    public static final evd q = eve.a("time_check", evk.a);
    public static final evd r = eve.a("value_check", evl.a);
    public static final evd s = eve.a("enchantment_active_check", euw.a);

    private static evd a(String $$0, MapCodec<? extends evc> $$1) {
        return jz.a(lt.F, akr.b($$0), new evd($$1));
    }
}

