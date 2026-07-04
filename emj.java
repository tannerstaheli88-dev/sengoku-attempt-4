/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import java.util.List;
import javax.annotation.Nullable;

public class emj {
    private static final int b = 3;
    private static final int c = 3;
    private static final int d = 50;
    private static final int e = 10;
    private static final boolean f = true;
    public static final int a = 64;
    private static final f[] g = new f[]{new f(n.class, 40, 0), new f(h.class, 5, 5), new f(d.class, 20, 0), new f(i.class, 20, 0), new f(j.class, 10, 6), new f(o.class, 5, 5), new f(l.class, 5, 5), new f(c.class, 5, 4), new f(a.class, 5, 4), new f(e.class, 10, 2){

        @Override
        public boolean a(int $$0) {
            return super.a($$0) && $$0 > 4;
        }
    }, new f(g.class, 20, 1){

        @Override
        public boolean a(int $$0) {
            return super.a($$0) && $$0 > 5;
        }
    }};
    private static List<f> h;
    static Class<? extends p> i;
    private static int j;
    static final k k;

    public static void a() {
        h = Lists.newArrayList();
        for (f $$0 : g) {
            $$0.c = 0;
            h.add($$0);
        }
        i = null;
    }

    private static boolean b() {
        boolean $$0 = false;
        j = 0;
        for (f $$1 : h) {
            if ($$1.d > 0 && $$1.c < $$1.d) {
                $$0 = true;
            }
            j += $$1.b;
        }
        return $$0;
    }

    private static p a(Class<? extends p> $$0, ejw $$1, ayw $$2, int $$3, int $$4, int $$5, @Nullable ji $$6, int $$7) {
        p $$8 = null;
        if ($$0 == n.class) {
            $$8 = n.a($$1, $$2, $$3, $$4, $$5, $$6, $$7);
        } else if ($$0 == h.class) {
            $$8 = emj$h.a($$1, $$2, $$3, $$4, $$5, $$6, $$7);
        } else if ($$0 == d.class) {
            $$8 = emj$d.a($$1, $$2, $$3, $$4, $$5, $$6, $$7);
        } else if ($$0 == i.class) {
            $$8 = emj$i.a($$1, $$2, $$3, $$4, $$5, $$6, $$7);
        } else if ($$0 == j.class) {
            $$8 = emj$j.a($$1, $$2, $$3, $$4, $$5, $$6, $$7);
        } else if ($$0 == o.class) {
            $$8 = o.a($$1, $$2, $$3, $$4, $$5, $$6, $$7);
        } else if ($$0 == l.class) {
            $$8 = l.a($$1, $$2, $$3, $$4, $$5, $$6, $$7);
        } else if ($$0 == c.class) {
            $$8 = emj$c.a($$1, $$2, $$3, $$4, $$5, $$6, $$7);
        } else if ($$0 == a.class) {
            $$8 = emj$a.a($$1, $$2, $$3, $$4, $$5, $$6, $$7);
        } else if ($$0 == e.class) {
            $$8 = emj$e.a($$1, $$2, $$3, $$4, $$5, $$6, $$7);
        } else if ($$0 == g.class) {
            $$8 = emj$g.a($$1, $$3, $$4, $$5, $$6, $$7);
        }
        return $$8;
    }

    private static p a(m $$0, ejw $$1, ayw $$2, int $$3, int $$4, int $$5, ji $$6, int $$7) {
        if (!emj.b()) {
            return null;
        }
        if (i != null) {
            p $$8 = emj.a(i, $$1, $$2, $$3, $$4, $$5, $$6, $$7);
            i = null;
            if ($$8 != null) {
                return $$8;
            }
        }
        int $$9 = 0;
        block0: while ($$9 < 5) {
            ++$$9;
            int $$10 = $$2.a(j);
            for (f $$11 : h) {
                if (($$10 -= $$11.b) >= 0) continue;
                if (!$$11.a($$7) || $$11 == $$0.a) continue block0;
                p $$12 = emj.a($$11.a, $$1, $$2, $$3, $$4, $$5, $$6, $$7);
                if ($$12 == null) continue;
                ++$$11.c;
                $$0.a = $$11;
                if (!$$11.a()) {
                    h.remove($$11);
                }
                return $$12;
            }
        }
        ejj $$13 = emj$b.a($$1, $$2, $$3, $$4, $$5, $$6);
        if ($$13 != null && $$13.i() > 1) {
            return new b($$7, $$13, $$6);
        }
        return null;
    }

    static ejv b(m $$0, ejw $$1, ayw $$2, int $$3, int $$4, int $$5, @Nullable ji $$6, int $$7) {
        if ($$7 > 50) {
            return null;
        }
        if (Math.abs($$3 - $$0.f().h()) > 112 || Math.abs($$5 - $$0.f().j()) > 112) {
            return null;
        }
        p $$8 = emj.a($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7 + 1);
        if ($$8 != null) {
            $$1.a($$8);
            $$0.c.add($$8);
        }
        return $$8;
    }

    static {
        k = new k();
    }

    static class f {
        public final Class<? extends p> a;
        public final int b;
        public int c;
        public final int d;

        public f(Class<? extends p> $$0, int $$1, int $$2) {
            this.a = $$0;
            this.b = $$1;
            this.d = $$2;
        }

        public boolean a(int $$0) {
            return this.d == 0 || this.c < this.d;
        }

        public boolean a() {
            return this.d == 0 || this.c < this.d;
        }
    }

    public static class n
    extends p {
        private static final int a = 5;
        private static final int b = 5;
        private static final int c = 7;
        private final boolean d;
        private final boolean i;

        public n(int $$0, ayw $$1, ejj $$2, ji $$3) {
            super(eki.E, $$0, $$2);
            this.a($$3);
            this.h = this.b($$1);
            this.d = $$1.a(2) == 0;
            this.i = $$1.a(2) == 0;
        }

        public n(ub $$0) {
            super(eki.E, $$0);
            this.d = $$0.q("Left");
            this.i = $$0.q("Right");
        }

        @Override
        protected void a(ekh $$0, ub $$1) {
            super.a($$0, $$1);
            $$1.a("Left", this.d);
            $$1.a("Right", this.i);
        }

        @Override
        public void a(ejv $$0, ejw $$1, ayw $$2) {
            this.a((m)$$0, $$1, $$2, 1, 1);
            if (this.d) {
                this.b((m)$$0, $$1, $$2, 1, 2);
            }
            if (this.i) {
                this.c((m)$$0, $$1, $$2, 1, 2);
            }
        }

        public static n a(ejw $$0, ayw $$1, int $$2, int $$3, int $$4, ji $$5, int $$6) {
            ejj $$7 = ejj.a($$2, $$3, $$4, -1, -1, 0, 5, 5, 7, $$5);
            if (!n.a($$7) || $$0.a($$7) != null) {
                return null;
            }
            return new n($$6, $$1, $$7, $$5);
        }

        @Override
        public void a(dds $$0, ddq $$1, duz $$2, ayw $$3, ejj $$4, dcd $$5, jd $$6) {
            this.a($$0, $$4, 0, 0, 0, 4, 4, 6, true, $$3, k);
            this.a($$0, $$3, $$4, this.h, 1, 1, 0);
            this.a($$0, $$3, $$4, p.a.a, 1, 1, 6);
            dtc $$7 = (dtc)dga.cq.o().a(dpb.g, ji.f);
            dtc $$8 = (dtc)dga.cq.o().a(dpb.g, ji.e);
            this.a($$0, $$4, $$3, 0.1f, 1, 2, 1, $$7);
            this.a($$0, $$4, $$3, 0.1f, 3, 2, 1, $$8);
            this.a($$0, $$4, $$3, 0.1f, 1, 2, 5, $$7);
            this.a($$0, $$4, $$3, 0.1f, 3, 2, 5, $$8);
            if (this.d) {
                this.a($$0, $$4, 0, 1, 2, 0, 3, 4, e, e, false);
            }
            if (this.i) {
                this.a($$0, $$4, 4, 1, 2, 4, 3, 4, e, e, false);
            }
        }
    }

    public static class h
    extends p {
        protected static final int a = 9;
        protected static final int b = 5;
        protected static final int c = 11;

        public h(int $$0, ayw $$1, ejj $$2, ji $$3) {
            super(eki.z, $$0, $$2);
            this.a($$3);
            this.h = this.b($$1);
        }

        public h(ub $$0) {
            super(eki.z, $$0);
        }

        @Override
        public void a(ejv $$0, ejw $$1, ayw $$2) {
            this.a((m)$$0, $$1, $$2, 1, 1);
        }

        public static h a(ejw $$0, ayw $$1, int $$2, int $$3, int $$4, ji $$5, int $$6) {
            ejj $$7 = ejj.a($$2, $$3, $$4, -1, -1, 0, 9, 5, 11, $$5);
            if (!emj$h.a($$7) || $$0.a($$7) != null) {
                return null;
            }
            return new h($$6, $$1, $$7, $$5);
        }

        @Override
        public void a(dds $$0, ddq $$1, duz $$2, ayw $$3, ejj $$4, dcd $$5, jd $$6) {
            this.a($$0, $$4, 0, 0, 0, 8, 4, 10, true, $$3, k);
            this.a($$0, $$3, $$4, this.h, 1, 1, 0);
            this.a($$0, $$4, 1, 1, 10, 3, 3, 10, e, e, false);
            this.a($$0, $$4, 4, 1, 1, 4, 3, 1, false, $$3, k);
            this.a($$0, $$4, 4, 1, 3, 4, 3, 3, false, $$3, k);
            this.a($$0, $$4, 4, 1, 7, 4, 3, 7, false, $$3, k);
            this.a($$0, $$4, 4, 1, 9, 4, 3, 9, false, $$3, k);
            for (int $$7 = 1; $$7 <= 3; ++$$7) {
                this.a($$0, (dtc)((dtc)dga.eW.o().a(djz.a, true)).a(djz.c, true), 4, $$7, 4, $$4);
                this.a($$0, (dtc)((dtc)((dtc)dga.eW.o().a(djz.a, true)).a(djz.c, true)).a(djz.b, true), 4, $$7, 5, $$4);
                this.a($$0, (dtc)((dtc)dga.eW.o().a(djz.a, true)).a(djz.c, true), 4, $$7, 6, $$4);
                this.a($$0, (dtc)((dtc)dga.eW.o().a(djz.d, true)).a(djz.b, true), 5, $$7, 5, $$4);
                this.a($$0, (dtc)((dtc)dga.eW.o().a(djz.d, true)).a(djz.b, true), 6, $$7, 5, $$4);
                this.a($$0, (dtc)((dtc)dga.eW.o().a(djz.d, true)).a(djz.b, true), 7, $$7, 5, $$4);
            }
            this.a($$0, (dtc)((dtc)dga.eW.o().a(djz.a, true)).a(djz.c, true), 4, 3, 2, $$4);
            this.a($$0, (dtc)((dtc)dga.eW.o().a(djz.a, true)).a(djz.c, true), 4, 3, 8, $$4);
            dtc $$8 = (dtc)dga.dy.o().a(die.b, ji.e);
            dtc $$9 = (dtc)((dtc)dga.dy.o().a(die.b, ji.e)).a(die.f, dty.a);
            this.a($$0, $$8, 4, 1, 2, $$4);
            this.a($$0, $$9, 4, 2, 2, $$4);
            this.a($$0, $$8, 4, 1, 8, $$4);
            this.a($$0, $$9, 4, 2, 8, $$4);
        }
    }

    public static class d
    extends q {
        public d(int $$0, ayw $$1, ejj $$2, ji $$3) {
            super(eki.w, $$0, $$2);
            this.a($$3);
            this.h = this.b($$1);
        }

        public d(ub $$0) {
            super(eki.w, $$0);
        }

        @Override
        public void a(ejv $$0, ejw $$1, ayw $$2) {
            ji $$3 = this.i();
            if ($$3 == ji.c || $$3 == ji.f) {
                this.b((m)$$0, $$1, $$2, 1, 1);
            } else {
                this.c((m)$$0, $$1, $$2, 1, 1);
            }
        }

        public static d a(ejw $$0, ayw $$1, int $$2, int $$3, int $$4, ji $$5, int $$6) {
            ejj $$7 = ejj.a($$2, $$3, $$4, -1, -1, 0, 5, 5, 5, $$5);
            if (!emj$d.a($$7) || $$0.a($$7) != null) {
                return null;
            }
            return new d($$6, $$1, $$7, $$5);
        }

        @Override
        public void a(dds $$0, ddq $$1, duz $$2, ayw $$3, ejj $$4, dcd $$5, jd $$6) {
            this.a($$0, $$4, 0, 0, 0, 4, 4, 4, true, $$3, k);
            this.a($$0, $$3, $$4, this.h, 1, 1, 0);
            ji $$7 = this.i();
            if ($$7 == ji.c || $$7 == ji.f) {
                this.a($$0, $$4, 0, 1, 1, 0, 3, 3, e, e, false);
            } else {
                this.a($$0, $$4, 4, 1, 1, 4, 3, 3, e, e, false);
            }
        }
    }

    public static class i
    extends q {
        public i(int $$0, ayw $$1, ejj $$2, ji $$3) {
            super(eki.A, $$0, $$2);
            this.a($$3);
            this.h = this.b($$1);
        }

        public i(ub $$0) {
            super(eki.A, $$0);
        }

        @Override
        public void a(ejv $$0, ejw $$1, ayw $$2) {
            ji $$3 = this.i();
            if ($$3 == ji.c || $$3 == ji.f) {
                this.c((m)$$0, $$1, $$2, 1, 1);
            } else {
                this.b((m)$$0, $$1, $$2, 1, 1);
            }
        }

        public static i a(ejw $$0, ayw $$1, int $$2, int $$3, int $$4, ji $$5, int $$6) {
            ejj $$7 = ejj.a($$2, $$3, $$4, -1, -1, 0, 5, 5, 5, $$5);
            if (!emj$i.a($$7) || $$0.a($$7) != null) {
                return null;
            }
            return new i($$6, $$1, $$7, $$5);
        }

        @Override
        public void a(dds $$0, ddq $$1, duz $$2, ayw $$3, ejj $$4, dcd $$5, jd $$6) {
            this.a($$0, $$4, 0, 0, 0, 4, 4, 4, true, $$3, k);
            this.a($$0, $$3, $$4, this.h, 1, 1, 0);
            ji $$7 = this.i();
            if ($$7 == ji.c || $$7 == ji.f) {
                this.a($$0, $$4, 4, 1, 1, 4, 3, 3, e, e, false);
            } else {
                this.a($$0, $$4, 0, 1, 1, 0, 3, 3, e, e, false);
            }
        }
    }

    public static class j
    extends p {
        protected static final int a = 11;
        protected static final int b = 7;
        protected static final int c = 11;
        protected final int d;

        public j(int $$0, ayw $$1, ejj $$2, ji $$3) {
            super(eki.B, $$0, $$2);
            this.a($$3);
            this.h = this.b($$1);
            this.d = $$1.a(5);
        }

        public j(ub $$0) {
            super(eki.B, $$0);
            this.d = $$0.h("Type");
        }

        @Override
        protected void a(ekh $$0, ub $$1) {
            super.a($$0, $$1);
            $$1.a("Type", this.d);
        }

        @Override
        public void a(ejv $$0, ejw $$1, ayw $$2) {
            this.a((m)$$0, $$1, $$2, 4, 1);
            this.b((m)$$0, $$1, $$2, 1, 4);
            this.c((m)$$0, $$1, $$2, 1, 4);
        }

        public static j a(ejw $$0, ayw $$1, int $$2, int $$3, int $$4, ji $$5, int $$6) {
            ejj $$7 = ejj.a($$2, $$3, $$4, -4, -1, 0, 11, 7, 11, $$5);
            if (!emj$j.a($$7) || $$0.a($$7) != null) {
                return null;
            }
            return new j($$6, $$1, $$7, $$5);
        }

        @Override
        public void a(dds $$0, ddq $$1, duz $$2, ayw $$3, ejj $$4, dcd $$5, jd $$6) {
            this.a($$0, $$4, 0, 0, 0, 10, 6, 10, true, $$3, k);
            this.a($$0, $$3, $$4, this.h, 4, 1, 0);
            this.a($$0, $$4, 4, 1, 10, 6, 3, 10, e, e, false);
            this.a($$0, $$4, 0, 1, 4, 0, 3, 6, e, e, false);
            this.a($$0, $$4, 10, 1, 4, 10, 3, 6, e, e, false);
            switch (this.d) {
                default: {
                    break;
                }
                case 0: {
                    this.a($$0, dga.eH.o(), 5, 1, 5, $$4);
                    this.a($$0, dga.eH.o(), 5, 2, 5, $$4);
                    this.a($$0, dga.eH.o(), 5, 3, 5, $$4);
                    this.a($$0, (dtc)dga.cq.o().a(dpb.g, ji.e), 4, 3, 5, $$4);
                    this.a($$0, (dtc)dga.cq.o().a(dpb.g, ji.f), 6, 3, 5, $$4);
                    this.a($$0, (dtc)dga.cq.o().a(dpb.g, ji.d), 5, 3, 4, $$4);
                    this.a($$0, (dtc)dga.cq.o().a(dpb.g, ji.c), 5, 3, 6, $$4);
                    this.a($$0, dga.jE.o(), 4, 1, 4, $$4);
                    this.a($$0, dga.jE.o(), 4, 1, 5, $$4);
                    this.a($$0, dga.jE.o(), 4, 1, 6, $$4);
                    this.a($$0, dga.jE.o(), 6, 1, 4, $$4);
                    this.a($$0, dga.jE.o(), 6, 1, 5, $$4);
                    this.a($$0, dga.jE.o(), 6, 1, 6, $$4);
                    this.a($$0, dga.jE.o(), 5, 1, 4, $$4);
                    this.a($$0, dga.jE.o(), 5, 1, 6, $$4);
                    break;
                }
                case 1: {
                    for (int $$7 = 0; $$7 < 5; ++$$7) {
                        this.a($$0, dga.eH.o(), 3, 1, 3 + $$7, $$4);
                        this.a($$0, dga.eH.o(), 7, 1, 3 + $$7, $$4);
                        this.a($$0, dga.eH.o(), 3 + $$7, 1, 3, $$4);
                        this.a($$0, dga.eH.o(), 3 + $$7, 1, 7, $$4);
                    }
                    this.a($$0, dga.eH.o(), 5, 1, 5, $$4);
                    this.a($$0, dga.eH.o(), 5, 2, 5, $$4);
                    this.a($$0, dga.eH.o(), 5, 3, 5, $$4);
                    this.a($$0, dga.G.o(), 5, 4, 5, $$4);
                    break;
                }
                case 2: {
                    for (int $$8 = 1; $$8 <= 9; ++$$8) {
                        this.a($$0, dga.m.o(), 1, 3, $$8, $$4);
                        this.a($$0, dga.m.o(), 9, 3, $$8, $$4);
                    }
                    for (int $$9 = 1; $$9 <= 9; ++$$9) {
                        this.a($$0, dga.m.o(), $$9, 3, 1, $$4);
                        this.a($$0, dga.m.o(), $$9, 3, 9, $$4);
                    }
                    this.a($$0, dga.m.o(), 5, 1, 4, $$4);
                    this.a($$0, dga.m.o(), 5, 1, 6, $$4);
                    this.a($$0, dga.m.o(), 5, 3, 4, $$4);
                    this.a($$0, dga.m.o(), 5, 3, 6, $$4);
                    this.a($$0, dga.m.o(), 4, 1, 5, $$4);
                    this.a($$0, dga.m.o(), 6, 1, 5, $$4);
                    this.a($$0, dga.m.o(), 4, 3, 5, $$4);
                    this.a($$0, dga.m.o(), 6, 3, 5, $$4);
                    for (int $$10 = 1; $$10 <= 3; ++$$10) {
                        this.a($$0, dga.m.o(), 4, $$10, 4, $$4);
                        this.a($$0, dga.m.o(), 6, $$10, 4, $$4);
                        this.a($$0, dga.m.o(), 4, $$10, 6, $$4);
                        this.a($$0, dga.m.o(), 6, $$10, 6, $$4);
                    }
                    this.a($$0, dga.cq.o(), 5, 3, 5, $$4);
                    for (int $$11 = 2; $$11 <= 8; ++$$11) {
                        this.a($$0, dga.n.o(), 2, 3, $$11, $$4);
                        this.a($$0, dga.n.o(), 3, 3, $$11, $$4);
                        if ($$11 <= 3 || $$11 >= 7) {
                            this.a($$0, dga.n.o(), 4, 3, $$11, $$4);
                            this.a($$0, dga.n.o(), 5, 3, $$11, $$4);
                            this.a($$0, dga.n.o(), 6, 3, $$11, $$4);
                        }
                        this.a($$0, dga.n.o(), 7, 3, $$11, $$4);
                        this.a($$0, dga.n.o(), 8, 3, $$11, $$4);
                    }
                    dtc $$12 = (dtc)dga.cO.o().a(dke.b, ji.e);
                    this.a($$0, $$12, 9, 1, 3, $$4);
                    this.a($$0, $$12, 9, 2, 3, $$4);
                    this.a($$0, $$12, 9, 3, 3, $$4);
                    this.a($$0, $$4, $$3, 3, 4, 8, ern.x);
                }
            }
        }
    }

    public static class o
    extends p {
        private static final int a = 5;
        private static final int b = 11;
        private static final int c = 8;

        public o(int $$0, ayw $$1, ejj $$2, ji $$3) {
            super(eki.F, $$0, $$2);
            this.a($$3);
            this.h = this.b($$1);
        }

        public o(ub $$0) {
            super(eki.F, $$0);
        }

        @Override
        public void a(ejv $$0, ejw $$1, ayw $$2) {
            this.a((m)$$0, $$1, $$2, 1, 1);
        }

        public static o a(ejw $$0, ayw $$1, int $$2, int $$3, int $$4, ji $$5, int $$6) {
            ejj $$7 = ejj.a($$2, $$3, $$4, -1, -7, 0, 5, 11, 8, $$5);
            if (!o.a($$7) || $$0.a($$7) != null) {
                return null;
            }
            return new o($$6, $$1, $$7, $$5);
        }

        @Override
        public void a(dds $$0, ddq $$1, duz $$2, ayw $$3, ejj $$4, dcd $$5, jd $$6) {
            this.a($$0, $$4, 0, 0, 0, 4, 10, 7, true, $$3, k);
            this.a($$0, $$3, $$4, this.h, 1, 7, 0);
            this.a($$0, $$3, $$4, p.a.a, 1, 1, 7);
            dtc $$7 = (dtc)dga.cQ.o().a(dnt.b, ji.d);
            for (int $$8 = 0; $$8 < 6; ++$$8) {
                this.a($$0, $$7, 1, 6 - $$8, 1 + $$8, $$4);
                this.a($$0, $$7, 2, 6 - $$8, 1 + $$8, $$4);
                this.a($$0, $$7, 3, 6 - $$8, 1 + $$8, $$4);
                if ($$8 >= 5) continue;
                this.a($$0, dga.eH.o(), 1, 5 - $$8, 1 + $$8, $$4);
                this.a($$0, dga.eH.o(), 2, 5 - $$8, 1 + $$8, $$4);
                this.a($$0, dga.eH.o(), 3, 5 - $$8, 1 + $$8, $$4);
            }
        }
    }

    public static class l
    extends p {
        private static final int a = 5;
        private static final int b = 11;
        private static final int c = 5;
        private final boolean d;

        public l(eki $$0, int $$1, int $$2, int $$3, ji $$4) {
            super($$0, $$1, l.a($$2, 64, $$3, $$4, 5, 11, 5));
            this.d = true;
            this.a($$4);
            this.h = p.a.a;
        }

        public l(int $$0, ayw $$1, ejj $$2, ji $$3) {
            super(eki.C, $$0, $$2);
            this.d = false;
            this.a($$3);
            this.h = this.b($$1);
        }

        public l(eki $$0, ub $$1) {
            super($$0, $$1);
            this.d = $$1.q("Source");
        }

        public l(ub $$0) {
            this(eki.C, $$0);
        }

        @Override
        protected void a(ekh $$0, ub $$1) {
            super.a($$0, $$1);
            $$1.a("Source", this.d);
        }

        @Override
        public void a(ejv $$0, ejw $$1, ayw $$2) {
            if (this.d) {
                i = c.class;
            }
            this.a((m)$$0, $$1, $$2, 1, 1);
        }

        public static l a(ejw $$0, ayw $$1, int $$2, int $$3, int $$4, ji $$5, int $$6) {
            ejj $$7 = ejj.a($$2, $$3, $$4, -1, -7, 0, 5, 11, 5, $$5);
            if (!l.a($$7) || $$0.a($$7) != null) {
                return null;
            }
            return new l($$6, $$1, $$7, $$5);
        }

        @Override
        public void a(dds $$0, ddq $$1, duz $$2, ayw $$3, ejj $$4, dcd $$5, jd $$6) {
            this.a($$0, $$4, 0, 0, 0, 4, 10, 4, true, $$3, k);
            this.a($$0, $$3, $$4, this.h, 1, 7, 0);
            this.a($$0, $$3, $$4, p.a.a, 1, 1, 4);
            this.a($$0, dga.eH.o(), 2, 6, 1, $$4);
            this.a($$0, dga.eH.o(), 1, 5, 1, $$4);
            this.a($$0, dga.jE.o(), 1, 6, 1, $$4);
            this.a($$0, dga.eH.o(), 1, 5, 2, $$4);
            this.a($$0, dga.eH.o(), 1, 4, 3, $$4);
            this.a($$0, dga.jE.o(), 1, 5, 3, $$4);
            this.a($$0, dga.eH.o(), 2, 4, 3, $$4);
            this.a($$0, dga.eH.o(), 3, 3, 3, $$4);
            this.a($$0, dga.jE.o(), 3, 4, 3, $$4);
            this.a($$0, dga.eH.o(), 3, 3, 2, $$4);
            this.a($$0, dga.eH.o(), 3, 2, 1, $$4);
            this.a($$0, dga.jE.o(), 3, 3, 1, $$4);
            this.a($$0, dga.eH.o(), 2, 2, 1, $$4);
            this.a($$0, dga.eH.o(), 1, 1, 1, $$4);
            this.a($$0, dga.jE.o(), 1, 2, 1, $$4);
            this.a($$0, dga.eH.o(), 1, 1, 2, $$4);
            this.a($$0, dga.jE.o(), 1, 1, 3, $$4);
        }
    }

    public static class c
    extends p {
        protected static final int a = 10;
        protected static final int b = 9;
        protected static final int c = 11;
        private final boolean d;
        private final boolean i;
        private final boolean j;
        private final boolean k;

        public c(int $$0, ayw $$1, ejj $$2, ji $$3) {
            super(eki.v, $$0, $$2);
            this.a($$3);
            this.h = this.b($$1);
            this.d = $$1.h();
            this.i = $$1.h();
            this.j = $$1.h();
            this.k = $$1.a(3) > 0;
        }

        public c(ub $$0) {
            super(eki.v, $$0);
            this.d = $$0.q("leftLow");
            this.i = $$0.q("leftHigh");
            this.j = $$0.q("rightLow");
            this.k = $$0.q("rightHigh");
        }

        @Override
        protected void a(ekh $$0, ub $$1) {
            super.a($$0, $$1);
            $$1.a("leftLow", this.d);
            $$1.a("leftHigh", this.i);
            $$1.a("rightLow", this.j);
            $$1.a("rightHigh", this.k);
        }

        @Override
        public void a(ejv $$0, ejw $$1, ayw $$2) {
            int $$3 = 3;
            int $$4 = 5;
            ji $$5 = this.i();
            if ($$5 == ji.e || $$5 == ji.c) {
                $$3 = 8 - $$3;
                $$4 = 8 - $$4;
            }
            this.a((m)$$0, $$1, $$2, 5, 1);
            if (this.d) {
                this.b((m)$$0, $$1, $$2, $$3, 1);
            }
            if (this.i) {
                this.b((m)$$0, $$1, $$2, $$4, 7);
            }
            if (this.j) {
                this.c((m)$$0, $$1, $$2, $$3, 1);
            }
            if (this.k) {
                this.c((m)$$0, $$1, $$2, $$4, 7);
            }
        }

        public static c a(ejw $$0, ayw $$1, int $$2, int $$3, int $$4, ji $$5, int $$6) {
            ejj $$7 = ejj.a($$2, $$3, $$4, -4, -3, 0, 10, 9, 11, $$5);
            if (!emj$c.a($$7) || $$0.a($$7) != null) {
                return null;
            }
            return new c($$6, $$1, $$7, $$5);
        }

        @Override
        public void a(dds $$0, ddq $$1, duz $$2, ayw $$3, ejj $$4, dcd $$5, jd $$6) {
            this.a($$0, $$4, 0, 0, 0, 9, 8, 10, true, $$3, k);
            this.a($$0, $$3, $$4, this.h, 4, 3, 0);
            if (this.d) {
                this.a($$0, $$4, 0, 3, 1, 0, 5, 3, e, e, false);
            }
            if (this.j) {
                this.a($$0, $$4, 9, 3, 1, 9, 5, 3, e, e, false);
            }
            if (this.i) {
                this.a($$0, $$4, 0, 5, 7, 0, 7, 9, e, e, false);
            }
            if (this.k) {
                this.a($$0, $$4, 9, 5, 7, 9, 7, 9, e, e, false);
            }
            this.a($$0, $$4, 5, 1, 10, 7, 3, 10, e, e, false);
            this.a($$0, $$4, 1, 2, 1, 8, 2, 6, false, $$3, k);
            this.a($$0, $$4, 4, 1, 5, 4, 4, 9, false, $$3, k);
            this.a($$0, $$4, 8, 1, 5, 8, 4, 9, false, $$3, k);
            this.a($$0, $$4, 1, 4, 7, 3, 4, 9, false, $$3, k);
            this.a($$0, $$4, 1, 3, 5, 3, 3, 6, false, $$3, k);
            this.a($$0, $$4, 1, 3, 4, 3, 3, 4, dga.jE.o(), dga.jE.o(), false);
            this.a($$0, $$4, 1, 4, 6, 3, 4, 6, dga.jE.o(), dga.jE.o(), false);
            this.a($$0, $$4, 5, 1, 7, 7, 1, 8, false, $$3, k);
            this.a($$0, $$4, 5, 1, 9, 7, 1, 9, dga.jE.o(), dga.jE.o(), false);
            this.a($$0, $$4, 5, 2, 7, 7, 2, 7, dga.jE.o(), dga.jE.o(), false);
            this.a($$0, $$4, 4, 5, 7, 4, 5, 9, dga.jE.o(), dga.jE.o(), false);
            this.a($$0, $$4, 8, 5, 7, 8, 5, 9, dga.jE.o(), dga.jE.o(), false);
            this.a($$0, $$4, 5, 5, 7, 7, 5, 9, (dtc)dga.jE.o().a(dnc.b, duk.c), (dtc)dga.jE.o().a(dnc.b, duk.c), false);
            this.a($$0, (dtc)dga.cq.o().a(dpb.g, ji.d), 6, 5, 6, $$4);
        }
    }

    public static class a
    extends p {
        private static final int a = 5;
        private static final int b = 5;
        private static final int c = 7;
        private boolean d;

        public a(int $$0, ayw $$1, ejj $$2, ji $$3) {
            super(eki.t, $$0, $$2);
            this.a($$3);
            this.h = this.b($$1);
        }

        public a(ub $$0) {
            super(eki.t, $$0);
            this.d = $$0.q("Chest");
        }

        @Override
        protected void a(ekh $$0, ub $$1) {
            super.a($$0, $$1);
            $$1.a("Chest", this.d);
        }

        @Override
        public void a(ejv $$0, ejw $$1, ayw $$2) {
            this.a((m)$$0, $$1, $$2, 1, 1);
        }

        public static a a(ejw $$0, ayw $$1, int $$2, int $$3, int $$4, ji $$5, int $$6) {
            ejj $$7 = ejj.a($$2, $$3, $$4, -1, -1, 0, 5, 5, 7, $$5);
            if (!emj$a.a($$7) || $$0.a($$7) != null) {
                return null;
            }
            return new a($$6, $$1, $$7, $$5);
        }

        @Override
        public void a(dds $$0, ddq $$1, duz $$2, ayw $$3, ejj $$4, dcd $$5, jd $$6) {
            this.a($$0, $$4, 0, 0, 0, 4, 4, 6, true, $$3, k);
            this.a($$0, $$3, $$4, this.h, 1, 1, 0);
            this.a($$0, $$3, $$4, p.a.a, 1, 1, 6);
            this.a($$0, $$4, 3, 1, 2, 3, 1, 4, dga.eH.o(), dga.eH.o(), false);
            this.a($$0, dga.jK.o(), 3, 1, 1, $$4);
            this.a($$0, dga.jK.o(), 3, 1, 5, $$4);
            this.a($$0, dga.jK.o(), 3, 2, 2, $$4);
            this.a($$0, dga.jK.o(), 3, 2, 4, $$4);
            for (int $$7 = 2; $$7 <= 4; ++$$7) {
                this.a($$0, dga.jK.o(), 2, 1, $$7, $$4);
            }
            if (!this.d && $$4.b(this.b(3, 2, 3))) {
                this.d = true;
                this.a($$0, $$4, $$3, 3, 2, 3, ern.y);
            }
        }
    }

    public static class e
    extends p {
        protected static final int a = 14;
        protected static final int b = 6;
        protected static final int c = 11;
        protected static final int d = 15;
        private final boolean i;

        public e(int $$0, ayw $$1, ejj $$2, ji $$3) {
            super(eki.x, $$0, $$2);
            this.a($$3);
            this.h = this.b($$1);
            this.i = $$2.e() > 6;
        }

        public e(ub $$0) {
            super(eki.x, $$0);
            this.i = $$0.q("Tall");
        }

        @Override
        protected void a(ekh $$0, ub $$1) {
            super.a($$0, $$1);
            $$1.a("Tall", this.i);
        }

        public static e a(ejw $$0, ayw $$1, int $$2, int $$3, int $$4, ji $$5, int $$6) {
            ejj $$7 = ejj.a($$2, $$3, $$4, -4, -1, 0, 14, 11, 15, $$5);
            if (!(emj$e.a($$7) && $$0.a($$7) == null || emj$e.a($$7 = ejj.a($$2, $$3, $$4, -4, -1, 0, 14, 6, 15, $$5)) && $$0.a($$7) == null)) {
                return null;
            }
            return new e($$6, $$1, $$7, $$5);
        }

        @Override
        public void a(dds $$0, ddq $$1, duz $$2, ayw $$3, ejj $$4, dcd $$5, jd $$6) {
            int $$7 = 11;
            if (!this.i) {
                $$7 = 6;
            }
            this.a($$0, $$4, 0, 0, 0, 13, $$7 - 1, 14, true, $$3, k);
            this.a($$0, $$3, $$4, this.h, 4, 1, 0);
            this.a($$0, $$4, $$3, 0.07f, 2, 1, 1, 11, 4, 13, dga.bs.o(), dga.bs.o(), false, false);
            boolean $$8 = true;
            int $$9 = 12;
            for (int $$10 = 1; $$10 <= 13; ++$$10) {
                if (($$10 - 1) % 4 == 0) {
                    this.a($$0, $$4, 1, 1, $$10, 1, 4, $$10, dga.n.o(), dga.n.o(), false);
                    this.a($$0, $$4, 12, 1, $$10, 12, 4, $$10, dga.n.o(), dga.n.o(), false);
                    this.a($$0, (dtc)dga.cq.o().a(dpb.g, ji.f), 2, 3, $$10, $$4);
                    this.a($$0, (dtc)dga.cq.o().a(dpb.g, ji.e), 11, 3, $$10, $$4);
                    if (!this.i) continue;
                    this.a($$0, $$4, 1, 6, $$10, 1, 9, $$10, dga.n.o(), dga.n.o(), false);
                    this.a($$0, $$4, 12, 6, $$10, 12, 9, $$10, dga.n.o(), dga.n.o(), false);
                    continue;
                }
                this.a($$0, $$4, 1, 1, $$10, 1, 4, $$10, dga.cl.o(), dga.cl.o(), false);
                this.a($$0, $$4, 12, 1, $$10, 12, 4, $$10, dga.cl.o(), dga.cl.o(), false);
                if (!this.i) continue;
                this.a($$0, $$4, 1, 6, $$10, 1, 9, $$10, dga.cl.o(), dga.cl.o(), false);
                this.a($$0, $$4, 12, 6, $$10, 12, 9, $$10, dga.cl.o(), dga.cl.o(), false);
            }
            for (int $$11 = 3; $$11 < 12; $$11 += 2) {
                this.a($$0, $$4, 3, 1, $$11, 4, 3, $$11, dga.cl.o(), dga.cl.o(), false);
                this.a($$0, $$4, 6, 1, $$11, 7, 3, $$11, dga.cl.o(), dga.cl.o(), false);
                this.a($$0, $$4, 9, 1, $$11, 10, 3, $$11, dga.cl.o(), dga.cl.o(), false);
            }
            if (this.i) {
                this.a($$0, $$4, 1, 5, 1, 3, 5, 13, dga.n.o(), dga.n.o(), false);
                this.a($$0, $$4, 10, 5, 1, 12, 5, 13, dga.n.o(), dga.n.o(), false);
                this.a($$0, $$4, 4, 5, 1, 9, 5, 2, dga.n.o(), dga.n.o(), false);
                this.a($$0, $$4, 4, 5, 12, 9, 5, 13, dga.n.o(), dga.n.o(), false);
                this.a($$0, dga.n.o(), 9, 5, 11, $$4);
                this.a($$0, dga.n.o(), 8, 5, 11, $$4);
                this.a($$0, dga.n.o(), 9, 5, 10, $$4);
                dtc $$12 = (dtc)((dtc)dga.dU.o().a(diw.d, true)).a(diw.b, true);
                dtc $$13 = (dtc)((dtc)dga.dU.o().a(diw.a, true)).a(diw.c, true);
                this.a($$0, $$4, 3, 6, 3, 3, 6, 11, $$13, $$13, false);
                this.a($$0, $$4, 10, 6, 3, 10, 6, 9, $$13, $$13, false);
                this.a($$0, $$4, 4, 6, 2, 9, 6, 2, $$12, $$12, false);
                this.a($$0, $$4, 4, 6, 12, 7, 6, 12, $$12, $$12, false);
                this.a($$0, (dtc)((dtc)dga.dU.o().a(diw.a, true)).a(diw.b, true), 3, 6, 2, $$4);
                this.a($$0, (dtc)((dtc)dga.dU.o().a(diw.c, true)).a(diw.b, true), 3, 6, 12, $$4);
                this.a($$0, (dtc)((dtc)dga.dU.o().a(diw.a, true)).a(diw.d, true), 10, 6, 2, $$4);
                for (int $$14 = 0; $$14 <= 2; ++$$14) {
                    this.a($$0, (dtc)((dtc)dga.dU.o().a(diw.c, true)).a(diw.d, true), 8 + $$14, 6, 12 - $$14, $$4);
                    if ($$14 == 2) continue;
                    this.a($$0, (dtc)((dtc)dga.dU.o().a(diw.a, true)).a(diw.b, true), 8 + $$14, 6, 11 - $$14, $$4);
                }
                dtc $$15 = (dtc)dga.cO.o().a(dke.b, ji.d);
                this.a($$0, $$15, 10, 1, 13, $$4);
                this.a($$0, $$15, 10, 2, 13, $$4);
                this.a($$0, $$15, 10, 3, 13, $$4);
                this.a($$0, $$15, 10, 4, 13, $$4);
                this.a($$0, $$15, 10, 5, 13, $$4);
                this.a($$0, $$15, 10, 6, 13, $$4);
                this.a($$0, $$15, 10, 7, 13, $$4);
                int $$16 = 7;
                int $$17 = 7;
                dtc $$18 = (dtc)dga.dU.o().a(diw.b, true);
                this.a($$0, $$18, 6, 9, 7, $$4);
                dtc $$19 = (dtc)dga.dU.o().a(diw.d, true);
                this.a($$0, $$19, 7, 9, 7, $$4);
                this.a($$0, $$18, 6, 8, 7, $$4);
                this.a($$0, $$19, 7, 8, 7, $$4);
                dtc $$20 = (dtc)((dtc)$$13.a(diw.d, true)).a(diw.b, true);
                this.a($$0, $$20, 6, 7, 7, $$4);
                this.a($$0, $$20, 7, 7, 7, $$4);
                this.a($$0, $$18, 5, 7, 7, $$4);
                this.a($$0, $$19, 8, 7, 7, $$4);
                this.a($$0, (dtc)$$18.a(diw.a, true), 6, 7, 6, $$4);
                this.a($$0, (dtc)$$18.a(diw.c, true), 6, 7, 8, $$4);
                this.a($$0, (dtc)$$19.a(diw.a, true), 7, 7, 6, $$4);
                this.a($$0, (dtc)$$19.a(diw.c, true), 7, 7, 8, $$4);
                dtc $$21 = dga.cp.o();
                this.a($$0, $$21, 5, 8, 7, $$4);
                this.a($$0, $$21, 8, 8, 7, $$4);
                this.a($$0, $$21, 6, 8, 6, $$4);
                this.a($$0, $$21, 6, 8, 8, $$4);
                this.a($$0, $$21, 7, 8, 6, $$4);
                this.a($$0, $$21, 7, 8, 8, $$4);
            }
            this.a($$0, $$4, $$3, 3, 3, 5, ern.w);
            if (this.i) {
                this.a($$0, e, 12, 9, 1, $$4);
                this.a($$0, $$4, $$3, 12, 8, 1, ern.w);
            }
        }
    }

    public static class g
    extends p {
        protected static final int a = 11;
        protected static final int b = 8;
        protected static final int c = 16;
        private boolean d;

        public g(int $$0, ejj $$1, ji $$2) {
            super(eki.y, $$0, $$1);
            this.a($$2);
        }

        public g(ub $$0) {
            super(eki.y, $$0);
            this.d = $$0.q("Mob");
        }

        @Override
        protected void a(ekh $$0, ub $$1) {
            super.a($$0, $$1);
            $$1.a("Mob", this.d);
        }

        @Override
        public void a(ejv $$0, ejw $$1, ayw $$2) {
            if ($$0 != null) {
                ((m)$$0).b = this;
            }
        }

        public static g a(ejw $$0, int $$1, int $$2, int $$3, ji $$4, int $$5) {
            ejj $$6 = ejj.a($$1, $$2, $$3, -4, -1, 0, 11, 8, 16, $$4);
            if (!emj$g.a($$6) || $$0.a($$6) != null) {
                return null;
            }
            return new g($$5, $$6, $$4);
        }

        @Override
        public void a(dds $$0, ddq $$1, duz $$2, ayw $$3, ejj $$4, dcd $$5, jd $$6) {
            jd.a $$22;
            this.a($$0, $$4, 0, 0, 0, 10, 7, 15, false, $$3, k);
            this.a($$0, $$3, $$4, p.a.c, 4, 1, 0);
            int $$7 = 6;
            this.a($$0, $$4, 1, 6, 1, 1, 6, 14, false, $$3, k);
            this.a($$0, $$4, 9, 6, 1, 9, 6, 14, false, $$3, k);
            this.a($$0, $$4, 2, 6, 1, 8, 6, 2, false, $$3, k);
            this.a($$0, $$4, 2, 6, 14, 8, 6, 14, false, $$3, k);
            this.a($$0, $$4, 1, 1, 1, 2, 1, 4, false, $$3, k);
            this.a($$0, $$4, 8, 1, 1, 9, 1, 4, false, $$3, k);
            this.a($$0, $$4, 1, 1, 1, 1, 1, 3, dga.H.o(), dga.H.o(), false);
            this.a($$0, $$4, 9, 1, 1, 9, 1, 3, dga.H.o(), dga.H.o(), false);
            this.a($$0, $$4, 3, 1, 8, 7, 1, 12, false, $$3, k);
            this.a($$0, $$4, 4, 1, 9, 6, 1, 11, dga.H.o(), dga.H.o(), false);
            dtc $$8 = (dtc)((dtc)dga.eW.o().a(djz.a, true)).a(djz.c, true);
            dtc $$9 = (dtc)((dtc)dga.eW.o().a(djz.d, true)).a(djz.b, true);
            for (int $$10 = 3; $$10 < 14; $$10 += 2) {
                this.a($$0, $$4, 0, 3, $$10, 0, 4, $$10, $$8, $$8, false);
                this.a($$0, $$4, 10, 3, $$10, 10, 4, $$10, $$8, $$8, false);
            }
            for (int $$11 = 2; $$11 < 9; $$11 += 2) {
                this.a($$0, $$4, $$11, 3, 15, $$11, 4, 15, $$9, $$9, false);
            }
            dtc $$12 = (dtc)dga.fj.o().a(dnt.b, ji.c);
            this.a($$0, $$4, 4, 1, 5, 6, 1, 7, false, $$3, k);
            this.a($$0, $$4, 4, 2, 6, 6, 2, 7, false, $$3, k);
            this.a($$0, $$4, 4, 3, 7, 6, 3, 7, false, $$3, k);
            for (int $$13 = 4; $$13 <= 6; ++$$13) {
                this.a($$0, $$12, $$13, 1, 4, $$4);
                this.a($$0, $$12, $$13, 2, 5, $$4);
                this.a($$0, $$12, $$13, 3, 6, $$4);
            }
            dtc $$14 = (dtc)dga.fy.o().a(din.b, ji.c);
            dtc $$15 = (dtc)dga.fy.o().a(din.b, ji.d);
            dtc $$16 = (dtc)dga.fy.o().a(din.b, ji.f);
            dtc $$17 = (dtc)dga.fy.o().a(din.b, ji.e);
            boolean $$18 = true;
            boolean[] $$19 = new boolean[12];
            for (int $$20 = 0; $$20 < $$19.length; ++$$20) {
                $$19[$$20] = $$3.i() > 0.9f;
                $$18 &= $$19[$$20];
            }
            this.a($$0, (dtc)$$14.a(din.c, $$19[0]), 4, 3, 8, $$4);
            this.a($$0, (dtc)$$14.a(din.c, $$19[1]), 5, 3, 8, $$4);
            this.a($$0, (dtc)$$14.a(din.c, $$19[2]), 6, 3, 8, $$4);
            this.a($$0, (dtc)$$15.a(din.c, $$19[3]), 4, 3, 12, $$4);
            this.a($$0, (dtc)$$15.a(din.c, $$19[4]), 5, 3, 12, $$4);
            this.a($$0, (dtc)$$15.a(din.c, $$19[5]), 6, 3, 12, $$4);
            this.a($$0, (dtc)$$16.a(din.c, $$19[6]), 3, 3, 9, $$4);
            this.a($$0, (dtc)$$16.a(din.c, $$19[7]), 3, 3, 10, $$4);
            this.a($$0, (dtc)$$16.a(din.c, $$19[8]), 3, 3, 11, $$4);
            this.a($$0, (dtc)$$17.a(din.c, $$19[9]), 7, 3, 9, $$4);
            this.a($$0, (dtc)$$17.a(din.c, $$19[10]), 7, 3, 10, $$4);
            this.a($$0, (dtc)$$17.a(din.c, $$19[11]), 7, 3, 11, $$4);
            if ($$18) {
                dtc $$21 = dga.fx.o();
                this.a($$0, $$21, 4, 3, 9, $$4);
                this.a($$0, $$21, 5, 3, 9, $$4);
                this.a($$0, $$21, 6, 3, 9, $$4);
                this.a($$0, $$21, 4, 3, 10, $$4);
                this.a($$0, $$21, 5, 3, 10, $$4);
                this.a($$0, $$21, 6, 3, 10, $$4);
                this.a($$0, $$21, 4, 3, 11, $$4);
                this.a($$0, $$21, 5, 3, 11, $$4);
                this.a($$0, $$21, 6, 3, 11, $$4);
            }
            if (!this.d && $$4.b($$22 = this.b(5, 3, 6))) {
                this.d = true;
                $$0.a((jd)$$22, dga.ct.o(), 2);
                dqh $$23 = $$0.c_($$22);
                if ($$23 instanceof drw) {
                    drw $$24 = (drw)$$23;
                    $$24.a(bsx.aM, $$3);
                }
            }
        }
    }

    static abstract class p
    extends ejv {
        protected a h = a.a;

        protected p(eki $$0, int $$1, ejj $$2) {
            super($$0, $$1, $$2);
        }

        public p(eki $$0, ub $$1) {
            super($$0, $$1);
            this.h = a.valueOf($$1.l("EntryDoor"));
        }

        @Override
        protected void a(ekh $$0, ub $$1) {
            $$1.a("EntryDoor", this.h.name());
        }

        protected void a(dds $$0, ayw $$1, ejj $$2, a $$3, int $$4, int $$5, int $$6) {
            switch ($$3.ordinal()) {
                case 0: {
                    this.a($$0, $$2, $$4, $$5, $$6, $$4 + 3 - 1, $$5 + 3 - 1, $$6, e, e, false);
                    break;
                }
                case 1: {
                    this.a($$0, dga.eH.o(), $$4, $$5, $$6, $$2);
                    this.a($$0, dga.eH.o(), $$4, $$5 + 1, $$6, $$2);
                    this.a($$0, dga.eH.o(), $$4, $$5 + 2, $$6, $$2);
                    this.a($$0, dga.eH.o(), $$4 + 1, $$5 + 2, $$6, $$2);
                    this.a($$0, dga.eH.o(), $$4 + 2, $$5 + 2, $$6, $$2);
                    this.a($$0, dga.eH.o(), $$4 + 2, $$5 + 1, $$6, $$2);
                    this.a($$0, dga.eH.o(), $$4 + 2, $$5, $$6, $$2);
                    this.a($$0, dga.cN.o(), $$4 + 1, $$5, $$6, $$2);
                    this.a($$0, (dtc)dga.cN.o().a(die.f, dty.a), $$4 + 1, $$5 + 1, $$6, $$2);
                    break;
                }
                case 2: {
                    this.a($$0, dga.nc.o(), $$4 + 1, $$5, $$6, $$2);
                    this.a($$0, dga.nc.o(), $$4 + 1, $$5 + 1, $$6, $$2);
                    this.a($$0, (dtc)dga.eW.o().a(djz.d, true), $$4, $$5, $$6, $$2);
                    this.a($$0, (dtc)dga.eW.o().a(djz.d, true), $$4, $$5 + 1, $$6, $$2);
                    this.a($$0, (dtc)((dtc)dga.eW.o().a(djz.b, true)).a(djz.d, true), $$4, $$5 + 2, $$6, $$2);
                    this.a($$0, (dtc)((dtc)dga.eW.o().a(djz.b, true)).a(djz.d, true), $$4 + 1, $$5 + 2, $$6, $$2);
                    this.a($$0, (dtc)((dtc)dga.eW.o().a(djz.b, true)).a(djz.d, true), $$4 + 2, $$5 + 2, $$6, $$2);
                    this.a($$0, (dtc)dga.eW.o().a(djz.b, true), $$4 + 2, $$5 + 1, $$6, $$2);
                    this.a($$0, (dtc)dga.eW.o().a(djz.b, true), $$4 + 2, $$5, $$6, $$2);
                    break;
                }
                case 3: {
                    this.a($$0, dga.eH.o(), $$4, $$5, $$6, $$2);
                    this.a($$0, dga.eH.o(), $$4, $$5 + 1, $$6, $$2);
                    this.a($$0, dga.eH.o(), $$4, $$5 + 2, $$6, $$2);
                    this.a($$0, dga.eH.o(), $$4 + 1, $$5 + 2, $$6, $$2);
                    this.a($$0, dga.eH.o(), $$4 + 2, $$5 + 2, $$6, $$2);
                    this.a($$0, dga.eH.o(), $$4 + 2, $$5 + 1, $$6, $$2);
                    this.a($$0, dga.eH.o(), $$4 + 2, $$5, $$6, $$2);
                    this.a($$0, dga.dy.o(), $$4 + 1, $$5, $$6, $$2);
                    this.a($$0, (dtc)dga.dy.o().a(die.f, dty.a), $$4 + 1, $$5 + 1, $$6, $$2);
                    this.a($$0, (dtc)dga.dM.o().a(dgi.aE, ji.c), $$4 + 2, $$5 + 1, $$6 + 1, $$2);
                    this.a($$0, (dtc)dga.dM.o().a(dgi.aE, ji.d), $$4 + 2, $$5 + 1, $$6 - 1, $$2);
                }
            }
        }

        protected a b(ayw $$0) {
            int $$1 = $$0.a(5);
            switch ($$1) {
                default: {
                    return a.a;
                }
                case 2: {
                    return a.b;
                }
                case 3: {
                    return a.c;
                }
                case 4: 
            }
            return a.d;
        }

        @Nullable
        protected ejv a(m $$0, ejw $$1, ayw $$2, int $$3, int $$4) {
            ji $$5 = this.i();
            if ($$5 != null) {
                switch ($$5) {
                    case c: {
                        return emj.b($$0, $$1, $$2, this.f.h() + $$3, this.f.i() + $$4, this.f.j() - 1, $$5, this.g());
                    }
                    case d: {
                        return emj.b($$0, $$1, $$2, this.f.h() + $$3, this.f.i() + $$4, this.f.m() + 1, $$5, this.g());
                    }
                    case e: {
                        return emj.b($$0, $$1, $$2, this.f.h() - 1, this.f.i() + $$4, this.f.j() + $$3, $$5, this.g());
                    }
                    case f: {
                        return emj.b($$0, $$1, $$2, this.f.k() + 1, this.f.i() + $$4, this.f.j() + $$3, $$5, this.g());
                    }
                }
            }
            return null;
        }

        @Nullable
        protected ejv b(m $$0, ejw $$1, ayw $$2, int $$3, int $$4) {
            ji $$5 = this.i();
            if ($$5 != null) {
                switch ($$5) {
                    case c: {
                        return emj.b($$0, $$1, $$2, this.f.h() - 1, this.f.i() + $$3, this.f.j() + $$4, ji.e, this.g());
                    }
                    case d: {
                        return emj.b($$0, $$1, $$2, this.f.h() - 1, this.f.i() + $$3, this.f.j() + $$4, ji.e, this.g());
                    }
                    case e: {
                        return emj.b($$0, $$1, $$2, this.f.h() + $$4, this.f.i() + $$3, this.f.j() - 1, ji.c, this.g());
                    }
                    case f: {
                        return emj.b($$0, $$1, $$2, this.f.h() + $$4, this.f.i() + $$3, this.f.j() - 1, ji.c, this.g());
                    }
                }
            }
            return null;
        }

        @Nullable
        protected ejv c(m $$0, ejw $$1, ayw $$2, int $$3, int $$4) {
            ji $$5 = this.i();
            if ($$5 != null) {
                switch ($$5) {
                    case c: {
                        return emj.b($$0, $$1, $$2, this.f.k() + 1, this.f.i() + $$3, this.f.j() + $$4, ji.f, this.g());
                    }
                    case d: {
                        return emj.b($$0, $$1, $$2, this.f.k() + 1, this.f.i() + $$3, this.f.j() + $$4, ji.f, this.g());
                    }
                    case e: {
                        return emj.b($$0, $$1, $$2, this.f.h() + $$4, this.f.i() + $$3, this.f.m() + 1, ji.d, this.g());
                    }
                    case f: {
                        return emj.b($$0, $$1, $$2, this.f.h() + $$4, this.f.i() + $$3, this.f.m() + 1, ji.d, this.g());
                    }
                }
            }
            return null;
        }

        protected static boolean a(ejj $$0) {
            return $$0 != null && $$0.i() > 10;
        }

        protected static final class a
        extends Enum<a> {
            public static final /* enum */ a a = new a();
            public static final /* enum */ a b = new a();
            public static final /* enum */ a c = new a();
            public static final /* enum */ a d = new a();
            private static final /* synthetic */ a[] e;

            public static a[] values() {
                return (a[])e.clone();
            }

            public static a valueOf(String $$0) {
                return Enum.valueOf(a.class, $$0);
            }

            private static /* synthetic */ a[] a() {
                return new a[]{a, b, c, d};
            }

            static {
                e = emj$p$a.a();
            }
        }
    }

    public static class m
    extends l {
        public f a;
        @Nullable
        public g b;
        public final List<ejv> c = Lists.newArrayList();

        public m(ayw $$0, int $$1, int $$2) {
            super(eki.D, 0, $$1, $$2, m.a($$0));
        }

        public m(ub $$0) {
            super(eki.D, $$0);
        }

        @Override
        public jd h() {
            if (this.b != null) {
                return this.b.h();
            }
            return super.h();
        }
    }

    public static class b
    extends p {
        private final int a;

        public b(int $$0, ejj $$1, ji $$2) {
            super(eki.u, $$0, $$1);
            this.a($$2);
            this.a = $$2 == ji.c || $$2 == ji.d ? $$1.f() : $$1.d();
        }

        public b(ub $$0) {
            super(eki.u, $$0);
            this.a = $$0.h("Steps");
        }

        @Override
        protected void a(ekh $$0, ub $$1) {
            super.a($$0, $$1);
            $$1.a("Steps", this.a);
        }

        public static ejj a(ejw $$0, ayw $$1, int $$2, int $$3, int $$4, ji $$5) {
            int $$6 = 3;
            ejj $$7 = ejj.a($$2, $$3, $$4, -1, -1, 0, 5, 5, 4, $$5);
            ejv $$8 = $$0.a($$7);
            if ($$8 == null) {
                return null;
            }
            if ($$8.f().i() == $$7.i()) {
                for (int $$9 = 2; $$9 >= 1; --$$9) {
                    $$7 = ejj.a($$2, $$3, $$4, -1, -1, 0, 5, 5, $$9, $$5);
                    if ($$8.f().a($$7)) continue;
                    return ejj.a($$2, $$3, $$4, -1, -1, 0, 5, 5, $$9 + 1, $$5);
                }
            }
            return null;
        }

        @Override
        public void a(dds $$0, ddq $$1, duz $$2, ayw $$3, ejj $$4, dcd $$5, jd $$6) {
            for (int $$7 = 0; $$7 < this.a; ++$$7) {
                this.a($$0, dga.eH.o(), 0, 0, $$7, $$4);
                this.a($$0, dga.eH.o(), 1, 0, $$7, $$4);
                this.a($$0, dga.eH.o(), 2, 0, $$7, $$4);
                this.a($$0, dga.eH.o(), 3, 0, $$7, $$4);
                this.a($$0, dga.eH.o(), 4, 0, $$7, $$4);
                for (int $$8 = 1; $$8 <= 3; ++$$8) {
                    this.a($$0, dga.eH.o(), 0, $$8, $$7, $$4);
                    this.a($$0, dga.nc.o(), 1, $$8, $$7, $$4);
                    this.a($$0, dga.nc.o(), 2, $$8, $$7, $$4);
                    this.a($$0, dga.nc.o(), 3, $$8, $$7, $$4);
                    this.a($$0, dga.eH.o(), 4, $$8, $$7, $$4);
                }
                this.a($$0, dga.eH.o(), 0, 4, $$7, $$4);
                this.a($$0, dga.eH.o(), 1, 4, $$7, $$4);
                this.a($$0, dga.eH.o(), 2, 4, $$7, $$4);
                this.a($$0, dga.eH.o(), 3, 4, $$7, $$4);
                this.a($$0, dga.eH.o(), 4, 4, $$7, $$4);
            }
        }
    }

    static class k
    extends ejv.a {
        k() {
        }

        @Override
        public void a(ayw $$0, int $$1, int $$2, int $$3, boolean $$4) {
            float $$5;
            this.a = $$4 ? (($$5 = $$0.i()) < 0.2f ? dga.eJ.o() : ($$5 < 0.5f ? dga.eI.o() : ($$5 < 0.55f ? dga.eP.o() : dga.eH.o()))) : dga.nc.o();
        }
    }

    public static abstract class q
    extends p {
        protected static final int a = 5;
        protected static final int b = 5;
        protected static final int c = 5;

        protected q(eki $$0, int $$1, ejj $$2) {
            super($$0, $$1, $$2);
        }

        public q(eki $$0, ub $$1) {
            super($$0, $$1);
        }
    }
}

