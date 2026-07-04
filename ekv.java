/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.logging.LogUtils
 *  org.apache.commons.lang3.mutable.MutableObject
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.apache.commons.lang3.mutable.MutableObject;
import org.slf4j.Logger;

public class ekv {
    static final Logger a = LogUtils.getLogger();

    public static Optional<ejr.b> a(ejr.a $$02, jm<elb> $$1, Optional<akr> $$22, int $$3, jd $$4, boolean $$5, Optional<dyy.a> $$6, int $$7, elf $$8, ekr $$9, end $$10) {
        int $$31;
        jd $$23;
        ka $$11 = $$02.a();
        duz $$12 = $$02.b();
        enu $$13 = $$02.e();
        dcy $$14 = $$02.i();
        dzx $$15 = $$02.f();
        jz<elb> $$16 = $$11.d(lu.aU);
        dmm $$172 = dmm.a($$15);
        elb $$18 = $$1.e().flatMap($$2 -> $$16.e($$8.lookup((akq<elb>)$$2))).orElse($$1.a());
        ekz $$19 = $$18.a($$15);
        if ($$19 == eks.b) {
            return Optional.empty();
        }
        if ($$22.isPresent()) {
            akr $$20 = $$22.get();
            Optional<jd> $$21 = ekv.a($$19, $$20, $$4, $$172, $$13, $$15);
            if ($$21.isEmpty()) {
                a.error("No starting jigsaw {} found in start pool {}", (Object)$$20, (Object)$$1.e().map($$0 -> $$0.a().toString()).orElse("<unregistered>"));
                return Optional.empty();
            }
            jd $$222 = $$21.get();
        } else {
            $$23 = $$4;
        }
        jd $$24 = $$23.b($$4);
        jd $$25 = $$4.b($$24);
        ejn $$26 = new ejn($$13, $$19, $$25, $$19.g(), $$172, $$19.a($$13, $$25, $$172), $$10);
        ejj $$27 = $$26.f();
        int $$28 = ($$27.k() + $$27.h()) / 2;
        int $$29 = ($$27.m() + $$27.j()) / 2;
        if ($$6.isPresent()) {
            int $$30 = $$4.v() + $$12.b($$28, $$29, $$6.get(), $$14, $$02.d());
        } else {
            $$31 = $$25.v();
        }
        int $$32 = $$27.i() + $$26.d();
        $$26.a(0, $$31 - $$32, 0);
        int $$33 = $$31 + $$24.v();
        return Optional.of(new ejr.b(new jd($$28, $$33, $$29), $$17 -> {
            ArrayList $$18 = Lists.newArrayList();
            $$18.add($$26);
            if ($$3 <= 0) {
                return;
            }
            ewx $$19 = new ewx($$28 - $$7, Math.max($$33 - $$7, $$14.I_() + $$9.b()), $$29 - $$7, $$28 + $$7 + 1, Math.min($$33 + $$7 + 1, $$14.am() - $$9.c()), $$29 + $$7 + 1);
            exv $$20 = exs.a(exs.a($$19), exs.a(ewx.a($$27)), exg.e);
            ekv.a($$02.d(), $$3, $$5, $$12, $$13, $$14, $$15, $$16, $$26, $$18, $$20, $$8, $$10);
            $$18.forEach($$17::a);
        }));
    }

    private static Optional<jd> a(ekz $$0, akr $$1, jd $$2, dmm $$3, enu $$4, dzx $$5) {
        List<ent.c> $$6 = $$0.a($$4, $$2, $$3, $$5);
        Optional<jd> $$7 = Optional.empty();
        for (ent.c $$8 : $$6) {
            akr $$9 = akr.c(Objects.requireNonNull($$8.c(), () -> String.valueOf($$8) + " nbt was null").l("name"));
            if (!$$1.equals($$9)) continue;
            $$7 = Optional.of($$8.a());
            break;
        }
        return $$7;
    }

    private static void a(dzm $$0, int $$1, boolean $$2, duz $$3, enu $$4, dcy $$5, ayw $$6, jz<elb> $$7, ejn $$8, List<ejn> $$9, exv $$10, elf $$11, end $$12) {
        b $$13 = new b($$7, $$1, $$3, $$4, $$9, $$6);
        $$13.a($$8, (MutableObject<exv>)new MutableObject((Object)$$10), 0, $$2, $$5, $$0, $$11, $$12);
        while ($$13.g.hasNext()) {
            a $$14 = (a)$$13.g.next();
            $$13.a($$14.a, $$14.b, $$14.c, $$2, $$5, $$0, $$11, $$12);
        }
    }

    public static boolean a(aqu $$02, jm<elb> $$1, akr $$2, int $$3, jd $$4, boolean $$5) {
        duz $$6 = $$02.l().g();
        enu $$7 = $$02.q();
        ddq $$8 = $$02.a();
        ayw $$9 = $$02.E_();
        ejr.a $$10 = new ejr.a($$02.H_(), $$6, $$6.d(), $$02.l().i(), $$7, $$02.C(), new dcd($$4), $$02, $$0 -> true);
        Optional<ejr.b> $$11 = ekv.a($$10, $$1, Optional.of($$2), $$3, $$4, false, Optional.empty(), 128, elf.a, els.d, els.e);
        if ($$11.isPresent()) {
            ekj $$12 = $$11.get().a();
            for (ejv $$13 : $$12.a().c()) {
                if (!($$13 instanceof ejn)) continue;
                ejn $$14 = (ejn)$$13;
                $$14.a((dds)$$02, $$8, $$6, $$9, ejj.a(), $$4, $$5);
            }
            return true;
        }
        return false;
    }

    static final class b {
        private final jz<elb> a;
        private final int b;
        private final duz c;
        private final enu d;
        private final List<? super ejn> e;
        private final ayw f;
        final ayz<a> g = new ayz();

        b(jz<elb> $$0, int $$1, duz $$2, enu $$3, List<? super ejn> $$4, ayw $$5) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
            this.e = $$4;
            this.f = $$5;
        }

        void a(ejn $$02, MutableObject<exv> $$1, int $$22, boolean $$3, dcy $$4, dzm $$5, elf $$6, end $$7) {
            ekz $$8 = $$02.b();
            jd $$9 = $$02.c();
            dmm $$10 = $$02.a();
            elb.a $$11 = $$8.f();
            boolean $$12 = $$11 == elb.a.b;
            MutableObject $$13 = new MutableObject();
            ejj $$14 = $$02.f();
            int $$15 = $$14.i();
            block0: for (ent.c $$16 : $$8.a(this.d, $$9, $$10, this.f)) {
                ekz $$31;
                MutableObject<exv> $$28;
                ji $$17 = dka.m($$16.b());
                jd $$18 = $$16.a();
                jd $$19 = $$18.a($$17);
                int $$20 = $$18.v() - $$15;
                int $$21 = -1;
                akq<elb> $$222 = ekv$b.a($$16, $$6);
                Optional<jm.c<elb>> $$23 = this.a.b($$222);
                if ($$23.isEmpty()) {
                    a.warn("Empty or non-existent pool: {}", (Object)$$222.a());
                    continue;
                }
                jm $$24 = $$23.get();
                if (((elb)$$24.a()).b() == 0 && !$$24.a(qx.a)) {
                    a.warn("Empty or non-existent pool: {}", (Object)$$222.a());
                    continue;
                }
                jm<elb> $$25 = ((elb)$$24.a()).a();
                if ($$25.a().b() == 0 && !$$25.a(qx.a)) {
                    a.warn("Empty or non-existent fallback pool: {}", (Object)$$25.e().map($$0 -> $$0.a().toString()).orElse("<unregistered>"));
                    continue;
                }
                boolean $$26 = $$14.b($$19);
                if ($$26) {
                    MutableObject $$27 = $$13;
                    if ($$13.getValue() == null) {
                        $$13.setValue((Object)exs.a(ewx.a($$14)));
                    }
                } else {
                    $$28 = $$1;
                }
                ArrayList $$29 = Lists.newArrayList();
                if ($$22 != this.b) {
                    $$29.addAll(((elb)$$24.a()).b(this.f));
                }
                $$29.addAll($$25.a().b(this.f));
                int $$30 = $$16.c() != null ? $$16.c().h("placement_priority") : 0;
                Iterator iterator = $$29.iterator();
                while (iterator.hasNext() && ($$31 = (ekz)iterator.next()) != eks.b) {
                    for (dmm $$32 : dmm.b(this.f)) {
                        int $$36;
                        List<ent.c> $$33 = $$31.a(this.d, jd.c, $$32, this.f);
                        ejj $$34 = $$31.a(this.d, jd.c, $$32);
                        if (!$$3 || $$34.e() > 16) {
                            boolean $$35 = false;
                        } else {
                            $$36 = $$33.stream().mapToInt($$2 -> {
                                if (!$$34.b($$2.a().a(dka.m($$2.b())))) {
                                    return 0;
                                }
                                akq<elb> $$3 = ekv$b.a($$2, $$6);
                                Optional<jm.c<elb>> $$4 = this.a.b($$3);
                                Optional<jm> $$5 = $$4.map($$0 -> ((elb)$$0.a()).a());
                                int $$6 = $$4.map($$0 -> ((elb)$$0.a()).a(this.d)).orElse(0);
                                int $$7 = $$5.map($$0 -> ((elb)$$0.a()).a(this.d)).orElse(0);
                                return Math.max($$6, $$7);
                            }).max().orElse(0);
                        }
                        for (ent.c $$37 : $$33) {
                            int $$58;
                            int $$54;
                            int $$47;
                            if (!dka.a($$16, $$37)) continue;
                            jd $$38 = $$37.a();
                            jd $$39 = $$19.b($$38);
                            ejj $$40 = $$31.a(this.d, $$39, $$32);
                            int $$41 = $$40.i();
                            elb.a $$42 = $$31.f();
                            boolean $$43 = $$42 == elb.a.b;
                            int $$44 = $$38.v();
                            int $$45 = $$20 - $$44 + dka.m($$16.b()).k();
                            if ($$12 && $$43) {
                                int $$46 = $$15 + $$45;
                            } else {
                                if ($$21 == -1) {
                                    $$21 = this.c.b($$18.u(), $$18.w(), dyy.a.a, $$4, $$5);
                                }
                                $$47 = $$21 - $$44;
                            }
                            int $$48 = $$47 - $$41;
                            ejj $$49 = $$40.b(0, $$48, 0);
                            jd $$50 = $$39.b(0, $$48, 0);
                            if ($$36 > 0) {
                                int $$51 = Math.max($$36 + 1, $$49.l() - $$49.i());
                                $$49.a(new jd($$49.h(), $$49.i() + $$51, $$49.j()));
                            }
                            if (exs.c((exv)$$28.getValue(), exs.a(ewx.a($$49).h(0.25)), exg.c)) continue;
                            $$28.setValue((Object)exs.b((exv)$$28.getValue(), exs.a(ewx.a($$49)), exg.e));
                            int $$52 = $$02.d();
                            if ($$43) {
                                int $$53 = $$52 - $$45;
                            } else {
                                $$54 = $$31.g();
                            }
                            ejn $$55 = new ejn(this.d, $$31, $$50, $$54, $$32, $$49, $$7);
                            if ($$12) {
                                int $$56 = $$15 + $$20;
                            } else if ($$43) {
                                int $$57 = $$47 + $$44;
                            } else {
                                if ($$21 == -1) {
                                    $$21 = this.c.b($$18.u(), $$18.w(), dyy.a.a, $$4, $$5);
                                }
                                $$58 = $$21 + $$45 / 2;
                            }
                            $$02.a(new eku($$19.u(), (int)($$58 - $$20 + $$52), $$19.w(), $$45, $$42));
                            $$55.a(new eku($$18.u(), $$58 - $$44 + $$54, $$18.w(), -$$45, $$11));
                            this.e.add($$55);
                            if ($$22 + 1 > this.b) continue block0;
                            a $$59 = new a($$55, $$28, $$22 + 1);
                            this.g.a($$59, $$30);
                            continue block0;
                        }
                    }
                }
            }
        }

        private static akq<elb> a(ent.c $$0, elf $$1) {
            ub $$2 = Objects.requireNonNull($$0.c(), () -> String.valueOf($$0) + " nbt was null");
            akq<elb> $$3 = qx.b($$2.l("pool"));
            return $$1.lookup($$3);
        }
    }

    static final class a
    extends Record {
        final ejn a;
        final MutableObject<exv> b;
        final int c;

        a(ejn $$0, MutableObject<exv> $$1, int $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "piece;free;depth", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "piece;free;depth", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "piece;free;depth", "a", "b", "c"}, this, $$0);
        }

        public ejn a() {
            return this.a;
        }

        public MutableObject<exv> b() {
            return this.b;
        }

        public int c() {
            return this.c;
        }
    }
}

