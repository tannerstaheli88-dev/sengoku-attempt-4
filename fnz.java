/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Lists
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class fnz
extends fod {
    static final akr b = akr.b("container/slot");
    static final Logger c = LogUtils.getLogger();
    private static final int r = 18;
    private static final int s = 20;
    private static final int u = 1;
    private static final int v = 1;
    private static final int w = 2;
    private static final int x = 2;
    private static final akq<ddw> y = ded.b;
    public static final wz a = wz.c("flat_world_preset.unknown");
    private final fne z;
    private wz A;
    private wz B;
    private a C;
    private fim D;
    fiv E;
    eht F;

    public fnz(fne $$0) {
        super(wz.c("createWorld.customize.presets.title"));
        this.z = $$0;
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    private static ehq a(jn<dfy> $$0, String $$1, int $$2) {
        void $$13;
        int $$8;
        String $$7;
        List $$3 = Splitter.on((char)'*').limit(2).splitToList((CharSequence)$$1);
        if ($$3.size() == 2) {
            String $$4 = (String)$$3.get(1);
            try {
                int $$5 = Math.max(Integer.parseInt((String)$$3.get(0)), 0);
            }
            catch (NumberFormatException $$6) {
                c.error("Error while parsing flat world string", (Throwable)$$6);
                return null;
            }
        } else {
            $$7 = (String)$$3.get(0);
            $$8 = 1;
        }
        int $$9 = Math.min($$2 + $$8, dwy.c);
        int $$10 = $$9 - $$2;
        try {
            Optional<jm.c<dfy>> $$11 = $$0.a(akq.a(lu.f, akr.a($$7)));
        }
        catch (Exception $$12) {
            c.error("Error while parsing flat world string", (Throwable)$$12);
            return null;
        }
        if ($$13.isEmpty()) {
            c.error("Error while parsing flat world string => Unknown block, {}", (Object)$$7);
            return null;
        }
        return new ehq($$10, (dfy)((jm.c)$$13.get()).a());
    }

    private static List<ehq> a(jn<dfy> $$0, String $$1) {
        ArrayList $$2 = Lists.newArrayList();
        String[] $$3 = $$1.split(",");
        int $$4 = 0;
        for (String $$5 : $$3) {
            ehq $$6 = fnz.a($$0, $$5, $$4);
            if ($$6 == null) {
                return Collections.emptyList();
            }
            $$2.add($$6);
            $$4 += $$6.a();
        }
        return $$2;
    }

    public static eht a(jn<dfy> $$02, jn<ddw> $$1, jn<ejx> $$2, jn<eiv> $$3, String $$4, eht $$5) {
        jm.c<ddw> $$8;
        Iterator $$6 = Splitter.on((char)';').split((CharSequence)$$4).iterator();
        if (!$$6.hasNext()) {
            return eht.a($$1, $$2, $$3);
        }
        List<ehq> $$7 = fnz.a($$02, (String)$$6.next());
        if ($$7.isEmpty()) {
            return eht.a($$1, $$2, $$3);
        }
        jm<ddw> $$9 = $$8 = $$1.b(y);
        if ($$6.hasNext()) {
            String $$10 = (String)$$6.next();
            $$9 = Optional.ofNullable(akr.c($$10)).map($$0 -> akq.a(lu.aF, $$0)).flatMap($$1::a).orElseGet(() -> {
                c.warn("Invalid biome: {}", (Object)$$10);
                return $$8;
            });
        }
        return $$5.a($$7, $$5.c(), $$9);
    }

    static String a(eht $$0) {
        StringBuilder $$1 = new StringBuilder();
        for (int $$2 = 0; $$2 < $$0.e().size(); ++$$2) {
            if ($$2 > 0) {
                $$1.append(",");
            }
            $$1.append($$0.e().get($$2));
        }
        $$1.append(";");
        $$1.append($$0.d().e().map(akq::a).orElseThrow(() -> new IllegalStateException("Biome not registered")));
        return $$1.toString();
    }

    @Override
    protected void aT_() {
        this.A = wz.c("createWorld.customize.presets.share");
        this.B = wz.c("createWorld.customize.presets.list");
        this.E = new fiv(this.o, 50, 40, this.m - 100, 20, this.A);
        this.E.f(1230);
        ftk $$02 = this.z.a.m().k();
        ka.b $$1 = $$02.a();
        cpl $$2 = $$02.h().b();
        jo.b<ddw> $$3 = $$1.b(lu.aF);
        jo.b<ejx> $$42 = $$1.b(lu.aT);
        jo.b<eiv> $$5 = $$1.b(lu.aQ);
        jo.b<dfy> $$6 = $$1.b(lu.f).a($$2);
        this.E.a(fnz.a(this.z.l()));
        this.F = this.z.l();
        this.d(this.E);
        this.C = this.c(new a($$1, $$2));
        this.D = this.c(fim.a(wz.c("createWorld.customize.presets.select"), (fim $$4) -> {
            eht $$5 = fnz.a($$6, $$3, $$42, $$5, this.E.a(), this.F);
            this.z.a($$5);
            this.l.a(this.z);
        }).a(this.m / 2 - 155, this.n - 28, 150, 20).a());
        this.c(fim.a(wy.e, (fim $$0) -> this.l.a(this.z)).a(this.m / 2 + 5, this.n - 28, 150, 20).a());
        this.c(this.C.h() != null);
    }

    @Override
    public boolean a(double $$0, double $$1, double $$2, double $$3) {
        return this.C.a($$0, $$1, $$2, $$3);
    }

    @Override
    public void a(fgo $$0, int $$1, int $$2) {
        String $$3 = this.E.a();
        this.b($$0, $$1, $$2);
        this.E.a($$3);
    }

    @Override
    public void d() {
        this.l.a(this.z);
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        $$0.c().a();
        $$0.c().a(0.0f, 0.0f, 400.0f);
        $$0.a(this.o, this.k, this.m / 2, 8, 0xFFFFFF);
        $$0.b(this.o, this.A, 51, 30, 0xA0A0A0);
        $$0.b(this.o, this.B, 51, 68, 0xA0A0A0);
        $$0.c().b();
        this.E.a($$0, $$1, $$2, $$3);
    }

    public void c(boolean $$0) {
        this.D.j = $$0 || this.E.a().length() > 1;
    }

    class fnz$a
    extends fji<a> {
        public fnz$a(ka $$02, cpl $$12) {
            super(fnz.this.l, fnz.this.m, fnz.this.n - 117, 80, 24);
            for (jm<ehr> $$2 : $$02.d(lu.aN).c(awj.a)) {
                Set $$3 = $$2.a().b().e().stream().map($$0 -> $$0.b().b()).filter($$1 -> !$$1.a($$12)).collect(Collectors.toSet());
                if (!$$3.isEmpty()) {
                    c.info("Discarding flat world preset {} since it contains experimental blocks {}", (Object)$$2.e().map($$0 -> $$0.a().toString()).orElse("<unknown>"), $$3);
                    continue;
                }
                this.b(new a($$2));
            }
        }

        @Override
        public void a(@Nullable a $$0) {
            super.a($$0);
            fnz.this.c($$0 != null);
        }

        @Override
        public boolean a(int $$0, int $$1, int $$2) {
            if (super.a($$0, $$1, $$2)) {
                return true;
            }
            if (fmn.a($$0) && this.h() != null) {
                ((a)this.h()).b();
            }
            return false;
        }

        public class a
        extends fji.a<a> {
            private static final akr b = akr.b("textures/gui/container/stats_icons.png");
            private final ehr c;
            private final wz d;

            public a(jm<ehr> $$1) {
                this.c = $$1.a();
                this.d = $$1.e().map($$0 -> wz.c($$0.a().h("flat_world_preset"))).orElse(fnz.a);
            }

            @Override
            public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
                this.a($$0, $$3, $$2, this.c.a().a());
                $$0.a(fnz.this.o, this.d, $$3 + 18 + 5, $$2 + 6, 0xFFFFFF, false);
            }

            @Override
            public boolean a(double $$0, double $$1, int $$2) {
                this.b();
                return super.a($$0, $$1, $$2);
            }

            void b() {
                a.this.a(this);
                fnz.this.F = this.c.b();
                fnz.this.E.a(fnz.a(fnz.this.F));
                fnz.this.E.b(false);
            }

            private void a(fhz $$0, int $$1, int $$2, cul $$3) {
                this.a($$0, $$1 + 1, $$2 + 1);
                $$0.b(new cuq($$3), $$1 + 2, $$2 + 2);
            }

            private void a(fhz $$0, int $$1, int $$2) {
                $$0.a(b, $$1, $$2, 0, 18, 18);
            }

            @Override
            public wz a() {
                return wz.a("narrator.select", this.d);
            }
        }
    }
}

