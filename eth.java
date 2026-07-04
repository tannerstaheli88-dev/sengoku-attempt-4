/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.List;
import java.util.function.BiFunction;

public class eth {
    public static final BiFunction<cuq, err, cuq> a = ($$0, $$1) -> $$0;
    public static final Codec<etf> b = lt.E.r().dispatch("function", etf::b, etg::a);
    public static final Codec<etf> c = Codec.lazyInitialized(() -> Codec.withAlternative(b, etj.b));
    public static final Codec<jm<etf>> d = akn.a(lu.bd, c);
    public static final etg<etw> e = eth.a("set_count", etw.a);
    public static final etg<ety> f = eth.a("set_item", ety.a);
    public static final etg<esv> g = eth.a("enchant_with_levels", esv.a);
    public static final etg<esu> h = eth.a("enchant_randomly", esu.a);
    public static final etg<ets> i = eth.a("set_enchantments", ets.a);
    public static final etg<etq> j = eth.a("set_custom_data", etq.a);
    public static final etg<etn> k = eth.a("set_components", etn.a);
    public static final etg<eug> l = eth.a("furnace_smelt", eug.a);
    public static final etg<esw> m = eth.a("enchanted_count_increase", esw.b);
    public static final etg<etx> n = eth.a("set_damage", etx.a);
    public static final etg<etk> o = eth.a("set_attributes", etk.a);
    public static final etg<eua> p = eth.a("set_name", eua.a);
    public static final etg<esx> q = eth.a("exploration_map", esx.f);
    public static final etg<eud> r = eth.a("set_stew_effect", eud.a);
    public static final etg<est> s = eth.a("copy_name", est.a);
    public static final etg<eto> t = eth.a("set_contents", eto.a);
    public static final etg<eti> u = eth.a("modify_contents", eti.a);
    public static final etg<esz> v = eth.a("filtered", esz.a);
    public static final etg<etc> w = eth.a("limit_count", etc.a);
    public static final etg<eso> x = eth.a("apply_bonus", eso.a);
    public static final etg<etp> y = eth.a("set_loot_table", etp.a);
    public static final etg<esp> z = eth.a("explosion_decay", esp.a);
    public static final etg<etz> A = eth.a("set_lore", etz.a);
    public static final etg<esy> B = eth.a("fill_player_head", esy.a);
    public static final etg<ess> C = eth.a("copy_custom_data", ess.a);
    public static final etg<esq> D = eth.a("copy_state", esq.a);
    public static final etg<etl> E = eth.a("set_banner_pattern", etl.a);
    public static final etg<euc> F = eth.a("set_potion", euc.a);
    public static final etg<etv> G = eth.a("set_instrument", etv.a);
    public static final etg<eta> H = eth.a("reference", eta.a);
    public static final etg<etj> I = eth.a("sequence", etj.a);
    public static final etg<esr> J = eth.a("copy_components", esr.a);
    public static final etg<etu> K = eth.a("set_fireworks", etu.a);
    public static final etg<ett> L = eth.a("set_firework_explosion", ett.a);
    public static final etg<etm> M = eth.a("set_book_cover", etm.a);
    public static final etg<euf> N = eth.a("set_written_book_pages", euf.b);
    public static final etg<eue> O = eth.a("set_writable_book_pages", eue.a);
    public static final etg<euh> P = eth.a("toggle_tooltips", euh.a);
    public static final etg<eub> Q = eth.a("set_ominous_bottle_amplifier", eub.a);
    public static final etg<etr> R = eth.a("set_custom_model_data", etr.a);

    private static <T extends etf> etg<T> a(String $$0, MapCodec<T> $$1) {
        return jz.a(lt.E, akr.b($$0), new etg<T>($$1));
    }

    public static BiFunction<cuq, err, cuq> a(List<? extends BiFunction<cuq, err, cuq>> $$0) {
        List<? extends BiFunction<cuq, err, cuq>> $$12 = List.copyOf($$0);
        return switch ($$12.size()) {
            case 0 -> a;
            case 1 -> $$12.get(0);
            case 2 -> {
                BiFunction<cuq, err, cuq> $$2 = $$12.get(0);
                BiFunction<cuq, err, cuq> $$3 = $$12.get(1);
                yield ($$2, $$3) -> (cuq)$$3.apply((cuq)$$2.apply((cuq)$$2, (err)$$3), (err)$$3);
            }
            default -> ($$1, $$2) -> {
                for (BiFunction $$3 : $$12) {
                    $$1 = (cuq)$$3.apply($$1, $$2);
                }
                return $$1;
            };
        };
    }
}

