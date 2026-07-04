/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class agf {
    private static final Logger a = LogUtils.getLogger();

    public static void a(aqu $$0, jd $$1, String $$2, int $$3, int $$4) {
        agf.a($$0, new aan($$1, $$3, $$2, $$4));
    }

    public static void a(aqu $$0) {
        agf.a($$0, new aao());
    }

    public static void a(aqu $$0, dcd $$1) {
    }

    public static void a(aqu $$0, jd $$1) {
        agf.d($$0, $$1);
    }

    public static void b(aqu $$0, jd $$1) {
        agf.d($$0, $$1);
    }

    public static void c(aqu $$0, jd $$1) {
        agf.d($$0, $$1);
    }

    private static void d(aqu $$0, jd $$1) {
    }

    public static void a(dcw $$0, btp $$1, @Nullable eps $$2, float $$3) {
    }

    public static void a(dcw $$0, jd $$1) {
    }

    public static void a(dds $$0, ejz $$1) {
    }

    public static void a(dcw $$0, btp $$1, can $$2) {
    }

    public static void a(aqu $$0, Collection<coi> $$1) {
    }

    public static void a(btn $$0) {
    }

    public static void a(cff $$0) {
    }

    public static void a(ckz $$0) {
    }

    public static void a(dcw $$0, jm<dxz> $$1, exc $$2) {
    }

    public static void a(dcw $$0, dyb $$1) {
    }

    public static void a(dcw $$0, jd $$1, dtc $$2, dqe $$3) {
    }

    private static List<String> a(btn $$0, long $$1) {
        Map<ccs<?>, Optional<ccr<?>>> $$2 = $$0.dT().b();
        ArrayList $$3 = Lists.newArrayList();
        for (Map.Entry<ccs<?>, Optional<ccr<?>>> $$4 : $$2.entrySet()) {
            String $$13;
            ccs<?> $$5 = $$4.getKey();
            Optional<ccr<?>> $$6 = $$4.getValue();
            if ($$6.isPresent()) {
                ccr<?> $$7 = $$6.get();
                Object $$8 = $$7.c();
                if ($$5 == ccs.D) {
                    long $$9 = $$1 - (Long)$$8;
                    String $$10 = $$9 + " ticks ago";
                } else if ($$7.e()) {
                    String $$11 = agf.a((aqu)$$0.dO(), $$8) + " (ttl: " + $$7.b() + ")";
                } else {
                    String $$12 = agf.a((aqu)$$0.dO(), $$8);
                }
            } else {
                $$13 = "-";
            }
            $$3.add(lt.z.b($$5).a() + ": " + $$13);
        }
        $$3.sort(String::compareTo);
        return $$3;
    }

    private static String a(aqu $$0, @Nullable Object $$1) {
        if ($$1 == null) {
            return "-";
        }
        if ($$1 instanceof UUID) {
            return agf.a($$0, $$0.a((UUID)$$1));
        }
        if ($$1 instanceof btn) {
            bsr $$2 = (bsr)$$1;
            return age.a($$2);
        }
        if ($$1 instanceof bqw) {
            return ((bqw)$$1).ah().getString();
        }
        if ($$1 instanceof ccv) {
            return agf.a($$0, ((ccv)$$1).a());
        }
        if ($$1 instanceof bvs) {
            return agf.a($$0, ((bvs)$$1).c());
        }
        if ($$1 instanceof jl) {
            return agf.a($$0, (Object)((jl)$$1).b());
        }
        if ($$1 instanceof bvk) {
            return agf.a($$0, (Object)((bvk)$$1).b());
        }
        if ($$1 instanceof brk) {
            bsr $$3 = ((brk)$$1).d();
            return $$3 == null ? $$1.toString() : agf.a($$0, $$3);
        }
        if ($$1 instanceof Collection) {
            ArrayList $$4 = Lists.newArrayList();
            for (Object $$5 : (Iterable)$$1) {
                $$4.add(agf.a($$0, $$5));
            }
            return ((Object)$$4).toString();
        }
        return $$1.toString();
    }

    private static void a(aqu $$0, aaj $$1) {
        zn $$2 = new zn($$1);
        for (aqv $$3 : $$0.x()) {
            $$3.c.b($$2);
        }
    }

    private static /* synthetic */ void a(aqu $$0, exc $$1, akq $$2) {
        agf.a($$0, new aal($$2, $$1));
    }

    private static /* synthetic */ void a(List $$0, UUID $$1, Object2IntMap $$22) {
        String $$32 = age.a($$1);
        $$22.forEach(($$2, $$3) -> $$0.add($$32 + ": " + String.valueOf($$2) + ": " + $$3));
    }

    private static /* synthetic */ String a(String $$0) {
        return azl.a($$0, 255, true);
    }

    private static /* synthetic */ void a(List $$0, cca $$1) {
        $$0.add(new aap.a($$1.i(), $$1.h(), $$1.k().getClass().getSimpleName()));
    }

    private static /* synthetic */ String a(akq $$0) {
        return $$0.a().toString();
    }

    private static /* synthetic */ void a(aqu $$0, cet $$1) {
        agf.a($$0, $$1.f());
    }

    private static /* synthetic */ boolean a(jm $$0) {
        return true;
    }
}

