/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.DynamicOps
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  it.unimi.dsi.fastutil.longs.LongSet
 *  it.unimi.dsi.fastutil.shorts.ShortList
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.shorts.ShortList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class dwi {
    private static final Codec<dvq<dtc>> h = dvq.a(dfy.q, dtc.b, dvq.d.d, dga.a.o());
    private static final Logger i = LogUtils.getLogger();
    private static final String j = "UpgradeData";
    private static final String k = "block_ticks";
    private static final String l = "fluid_ticks";
    public static final String a = "xPos";
    public static final String b = "zPos";
    public static final String c = "Heightmaps";
    public static final String d = "isLightOn";
    public static final String e = "sections";
    public static final String f = "BlockLight";
    public static final String g = "SkyLight";

    public static dvs a(aqu $$02, ces $$1, dws $$22, dcd $$3, ub $$4) {
        dvs $$39;
        eab $$32;
        dcd $$5 = new dcd($$4.h(a), $$4.h(b));
        if (!Objects.equals($$3, $$5)) {
            i.error("Chunk file at {} is in the wrong location; relocating. (Expected {}, got {})", new Object[]{$$3, $$3, $$5});
            $$02.o().a($$5, $$3, $$22);
        }
        dvv $$6 = $$4.b(j, 10) ? new dvv($$4.p(j), $$02) : dvv.a;
        boolean $$7 = $$4.q(d);
        uh $$8 = $$4.c(e, 10);
        int $$9 = $$02.an();
        dvj[] $$10 = new dvj[$$9];
        boolean $$11 = $$02.D_().g();
        aqs $$12 = $$02.l();
        eot $$13 = ((dvc)$$12).p();
        jz<ddw> $$14 = $$02.H_().d(lu.aF);
        Codec<dvr<jm<ddw>>> $$15 = dwi.a($$14);
        boolean $$16 = false;
        for (int $$17 = 0; $$17 < $$8.size(); ++$$17) {
            boolean $$28;
            ub $$18 = $$8.a($$17);
            byte $$19 = $$18.f("Y");
            int $$20 = $$02.f($$19);
            if ($$20 >= 0 && $$20 < $$10.length) {
                dvj $$25;
                dvq<jm<ddw>> $$24;
                dvq<dtc> $$222;
                if ($$18.b("block_states", 10)) {
                    dvq $$21 = (dvq)h.parse((DynamicOps)up.a, (Object)$$18.p("block_states")).promotePartial($$2 -> dwi.a($$3, $$19, $$2)).getOrThrow(a::new);
                } else {
                    $$222 = new dvq<dtc>(dfy.q, dga.a.o(), dvq.d.d);
                }
                if ($$18.b("biomes", 10)) {
                    dvr $$23 = (dvr)$$15.parse((DynamicOps)up.a, (Object)$$18.p("biomes")).promotePartial($$2 -> dwi.a($$3, $$19, $$2)).getOrThrow(a::new);
                } else {
                    $$24 = new dvq<jm<ddw>>($$14.u(), $$14.g(ded.b), dvq.d.e);
                }
                $$10[$$20] = $$25 = new dvj($$222, $$24);
                kf $$26 = kf.a($$3, (int)$$19);
                $$1.a($$26, $$25);
            }
            boolean $$27 = $$18.b(f, 7);
            boolean bl2 = $$28 = $$11 && $$18.b(g, 7);
            if (!$$27 && !$$28) continue;
            if (!$$16) {
                $$13.b($$3, true);
                $$16 = true;
            }
            if ($$27) {
                $$13.a(ddf.b, kf.a($$3, (int)$$19), new dvd($$18.m(f)));
            }
            if (!$$28) continue;
            $$13.a(ddf.a, kf.a($$3, (int)$$19), new dvd($$18.m(g)));
        }
        long $$29 = $$4.i("InhabitedTime");
        dwd $$30 = dwi.a($$4);
        if ($$4.b("blending_data", 10)) {
            eab $$31 = eab.e.parse(new Dynamic((DynamicOps)up.a, (Object)$$4.p("blending_data"))).resultOrPartial(arg_0 -> ((Logger)i).error(arg_0)).orElse(null);
        } else {
            $$32 = null;
        }
        if ($$30 == dwd.b) {
            eyo<dfy> $$33 = eyo.a($$4.c(k, 10), (String $$0) -> lt.e.b(akr.c($$0)), $$3);
            eyo<epd> $$34 = eyo.a($$4.c(l, 10), (String $$0) -> lt.c.b(akr.c($$0)), $$3);
            dvi $$35 = new dvi($$02.E(), $$3, $$6, $$33, $$34, $$29, $$10, dwi.a($$02, $$4), $$32);
        } else {
            eyr<dfy> $$36 = eyr.a($$4.c(k, 10), (String $$0) -> lt.e.b(akr.c($$0)), $$3);
            eyr<epd> $$37 = eyr.a($$4.c(l, 10), (String $$0) -> lt.c.b(akr.c($$0)), $$3);
            dvs $$38 = new dvs($$3, $$6, $$10, $$36, $$37, $$02, $$14, $$32);
            $$39 = $$38;
            $$39.b($$29);
            if ($$4.b("below_zero_retrogen", 10)) {
                dym.a.parse(new Dynamic((DynamicOps)up.a, (Object)$$4.p("below_zero_retrogen"))).resultOrPartial(arg_0 -> ((Logger)i).error(arg_0)).ifPresent($$38::a);
            }
            dvz $$40 = dvz.a($$4.l("Status"));
            $$38.a($$40);
            if ($$40.a(dvz.k)) {
                $$38.a($$13);
            }
        }
        $$39.b($$7);
        ub $$41 = $$4.p(c);
        EnumSet<dyy.a> $$42 = EnumSet.noneOf(dyy.a.class);
        for (dyy.a $$43 : ((duy)$$39).j().e()) {
            String $$44 = $$43.a();
            if ($$41.b($$44, 12)) {
                $$39.a($$43, $$41.o($$44));
                continue;
            }
            $$42.add($$43);
        }
        dyy.a($$39, $$42);
        ub $$45 = $$4.p("structures");
        $$39.a(dwi.a(ekh.a($$02), $$45, $$02.C()));
        $$39.b(dwi.a($$02.H_(), $$3, $$45));
        if ($$4.q("shouldSave")) {
            $$39.a(true);
        }
        uh $$46 = $$4.c("PostProcessing", 9);
        for (int $$47 = 0; $$47 < $$46.size(); ++$$47) {
            uh $$48 = $$46.b($$47);
            for (int $$49 = 0; $$49 < $$48.size(); ++$$49) {
                ((duy)$$39).a($$48.d($$49), $$47);
            }
        }
        if ($$30 == dwd.b) {
            return new dvh((dvi)((Object)$$39), false);
        }
        dvs $$50 = $$39;
        uh $$51 = $$4.c("entities", 10);
        for (int $$52 = 0; $$52 < $$51.size(); ++$$52) {
            $$50.b($$51.a($$52));
        }
        uh $$53 = $$4.c("block_entities", 10);
        for (int $$54 = 0; $$54 < $$53.size(); ++$$54) {
            ub $$55 = $$53.a($$54);
            $$39.a($$55);
        }
        ub $$56 = $$4.p("CarvingMasks");
        for (String $$57 : $$56.e()) {
            dyu.a $$58 = dyu.a.valueOf($$57);
            $$50.a($$58, new dux($$56.o($$57), $$39.I_()));
        }
        return $$50;
    }

    private static void a(dcd $$0, int $$1, String $$2) {
        i.error("Recoverable errors when loading section [{}, {}, {}]: {}", new Object[]{$$0.e, $$1, $$0.f, $$2});
    }

    private static Codec<dvr<jm<ddw>>> a(jz<ddw> $$0) {
        return dvq.b($$0.u(), $$0.s(), dvq.d.e, $$0.g(ded.b));
    }

    public static ub a(aqu $$0, duy $$12) {
        dvv $$6;
        dym $$5;
        dcd $$2 = $$12.f();
        ub $$3 = uq.e(new ub());
        $$3.a(a, $$2.e);
        $$3.a("yPos", $$12.ao());
        $$3.a(b, $$2.f);
        $$3.a("LastUpdate", $$0.Z());
        $$3.a("InhabitedTime", $$12.u());
        $$3.a("Status", lt.l.b($$12.j()).toString());
        eab $$4 = $$12.t();
        if ($$4 != null) {
            eab.e.encodeStart((DynamicOps)up.a, (Object)$$4).resultOrPartial(arg_0 -> ((Logger)i).error(arg_0)).ifPresent($$1 -> $$3.a("blending_data", (uy)$$1));
        }
        if (($$5 = $$12.x()) != null) {
            dym.a.encodeStart((DynamicOps)up.a, (Object)$$5).resultOrPartial(arg_0 -> ((Logger)i).error(arg_0)).ifPresent($$1 -> $$3.a("below_zero_retrogen", (uy)$$1));
        }
        if (!($$6 = $$12.r()).a()) {
            $$3.a(j, $$6.b());
        }
        dvj[] $$7 = $$12.d();
        uh $$8 = new uh();
        aqx $$9 = $$0.l().a();
        jz<ddw> $$10 = $$0.H_().d(lu.aF);
        Codec<dvr<jm<ddw>>> $$11 = dwi.a($$10);
        boolean $$122 = $$12.v();
        for (int $$13 = $$9.d(); $$13 < $$9.e(); ++$$13) {
            int $$14 = $$12.f($$13);
            boolean $$15 = $$14 >= 0 && $$14 < $$7.length;
            dvd $$16 = $$9.a(ddf.b).a(kf.a($$2, $$13));
            dvd $$17 = $$9.a(ddf.a).a(kf.a($$2, $$13));
            if (!$$15 && $$16 == null && $$17 == null) continue;
            ub $$18 = new ub();
            if ($$15) {
                dvj $$19 = $$7[$$14];
                $$18.a("block_states", (uy)h.encodeStart((DynamicOps)up.a, $$19.h()).getOrThrow());
                $$18.a("biomes", (uy)$$11.encodeStart((DynamicOps)up.a, $$19.i()).getOrThrow());
            }
            if ($$16 != null && !$$16.d()) {
                $$18.a(f, $$16.a());
            }
            if ($$17 != null && !$$17.d()) {
                $$18.a(g, $$17.a());
            }
            if ($$18.g()) continue;
            $$18.a("Y", (byte)$$13);
            $$8.add($$18);
        }
        $$3.a(e, $$8);
        if ($$122) {
            $$3.a(d, true);
        }
        uh $$20 = new uh();
        for (jd $$21 : $$12.c()) {
            ub $$22 = $$12.a($$21, $$0.H_());
            if ($$22 == null) continue;
            $$20.add($$22);
        }
        $$3.a("block_entities", $$20);
        if ($$12.j().d() == dwd.a) {
            dvs $$23 = (dvs)$$12;
            uh $$24 = new uh();
            $$24.addAll($$23.E());
            $$3.a("entities", $$24);
            ub $$25 = new ub();
            for (dyu.a $$26 : dyu.a.values()) {
                dux $$27 = $$23.a($$26);
                if ($$27 == null) continue;
                $$25.a($$26.toString(), $$27.a());
            }
            $$3.a("CarvingMasks", $$25);
        }
        dwi.a($$0, $$3, $$12.q());
        $$3.a("PostProcessing", dwi.a($$12.n()));
        ub $$28 = new ub();
        for (Map.Entry<dyy.a, dyy> $$29 : $$12.e()) {
            if (!$$12.j().e().contains($$29.getKey())) continue;
            $$28.a($$29.getKey().a(), new ui($$29.getValue().a()));
        }
        $$3.a(c, $$28);
        $$3.a("structures", dwi.a(ekh.a($$0), $$2, $$12.g(), $$12.h()));
        return $$3;
    }

    private static void a(aqu $$02, ub $$1, duy.a $$2) {
        long $$3 = $$02.A_().c();
        $$1.a(k, $$2.a().b($$3, $$0 -> lt.e.b((dfy)$$0).toString()));
        $$1.a(l, $$2.b().b($$3, $$0 -> lt.c.b((epd)$$0).toString()));
    }

    public static dwd a(@Nullable ub $$0) {
        if ($$0 != null) {
            return dvz.a($$0.l("Status")).d();
        }
        return dwd.a;
    }

    @Nullable
    private static dvi.c a(aqu $$0, ub $$1) {
        uh $$2 = dwi.a($$1, "entities");
        uh $$32 = dwi.a($$1, "block_entities");
        if ($$2 == null && $$32 == null) {
            return null;
        }
        return $$3 -> {
            if ($$2 != null) {
                $$0.a(bsx.a($$2, (dcw)$$0));
            }
            if ($$32 != null) {
                for (int $$4 = 0; $$4 < $$32.size(); ++$$4) {
                    ub $$5 = $$32.a($$4);
                    boolean $$6 = $$5.q("keepPacked");
                    if ($$6) {
                        $$3.a($$5);
                        continue;
                    }
                    jd $$7 = dqh.b($$5);
                    dqh $$8 = dqh.a($$7, $$3.a_($$7), $$5, $$0.H_());
                    if ($$8 == null) continue;
                    $$3.a($$8);
                }
            }
        };
    }

    @Nullable
    private static uh a(ub $$0, String $$1) {
        uh $$2 = $$0.c($$1, 10);
        return $$2.isEmpty() ? null : $$2;
    }

    private static ub a(ekh $$0, dcd $$1, Map<ejr, ejz> $$2, Map<ejr, LongSet> $$3) {
        ub $$4 = new ub();
        ub $$5 = new ub();
        jz<ejr> $$6 = $$0.b().d(lu.aR);
        for (Map.Entry<ejr, ejz> $$7 : $$2.entrySet()) {
            akr $$8 = $$6.b($$7.getKey());
            $$5.a($$8.toString(), $$7.getValue().a($$0, $$1));
        }
        $$4.a("starts", $$5);
        ub $$9 = new ub();
        for (Map.Entry<ejr, LongSet> $$10 : $$3.entrySet()) {
            if ($$10.getValue().isEmpty()) continue;
            akr $$11 = $$6.b($$10.getKey());
            $$9.a($$11.toString(), new ui($$10.getValue()));
        }
        $$4.a("References", $$9);
        return $$4;
    }

    private static Map<ejr, ejz> a(ekh $$0, ub $$1, long $$2) {
        HashMap $$3 = Maps.newHashMap();
        jz<ejr> $$4 = $$0.b().d(lu.aR);
        ub $$5 = $$1.p("starts");
        for (String $$6 : $$5.e()) {
            akr $$7 = akr.c($$6);
            ejr $$8 = $$4.a($$7);
            if ($$8 == null) {
                i.error("Unknown structure start: {}", (Object)$$7);
                continue;
            }
            ejz $$9 = ejz.a($$0, $$5.p($$6), $$2);
            if ($$9 == null) continue;
            $$3.put($$8, $$9);
        }
        return $$3;
    }

    private static Map<ejr, LongSet> a(ka $$0, dcd $$1, ub $$22) {
        HashMap $$3 = Maps.newHashMap();
        jz<ejr> $$4 = $$0.d(lu.aR);
        ub $$5 = $$22.p("References");
        for (String $$6 : $$5.e()) {
            akr $$7 = akr.c($$6);
            ejr $$8 = $$4.a($$7);
            if ($$8 == null) {
                i.warn("Found reference to unknown structure '{}' in chunk {}, discarding", (Object)$$7, (Object)$$1);
                continue;
            }
            long[] $$9 = $$5.o($$6);
            if ($$9.length == 0) continue;
            $$3.put($$8, new LongOpenHashSet(Arrays.stream($$9).filter($$2 -> {
                dcd $$3 = new dcd($$2);
                if ($$3.a($$1) > 8) {
                    i.warn("Found invalid structure reference [ {} @ {} ] for chunk {}.", new Object[]{$$7, $$3, $$1});
                    return false;
                }
                return true;
            }).toArray()));
        }
        return $$3;
    }

    public static uh a(ShortList[] $$0) {
        uh $$1 = new uh();
        for (ShortList $$2 : $$0) {
            uh $$3 = new uh();
            if ($$2 != null) {
                for (Short $$4 : $$2) {
                    $$3.add(ut.a($$4));
                }
            }
            $$1.add($$3);
        }
        return $$1;
    }

    public static class a
    extends um {
        public a(String $$0) {
            super($$0);
        }
    }
}

