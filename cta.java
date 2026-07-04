/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Collection;
import java.util.Set;
import java.util.function.Supplier;
import javax.annotation.Nullable;

public class cta {
    static final akr a = cta.a("items");
    private final wz b;
    akr c = a;
    boolean d = true;
    boolean e = true;
    boolean f = false;
    private final f g;
    private final int h;
    private final h i;
    @Nullable
    private cuq j;
    private Collection<cuq> k = cur.a();
    private Set<cuq> l = cur.a();
    private final Supplier<cuq> m;
    private final b n;

    cta(f $$0, int $$1, h $$2, wz $$3, Supplier<cuq> $$4, b $$5) {
        this.g = $$0;
        this.h = $$1;
        this.b = $$3;
        this.m = $$4;
        this.n = $$5;
        this.i = $$2;
    }

    public static akr a(String $$0) {
        return akr.b("textures/gui/container/creative_inventory/tab_" + $$0 + ".png");
    }

    public static a a(f $$0, int $$1) {
        return new a($$0, $$1);
    }

    public wz a() {
        return this.b;
    }

    public cuq b() {
        if (this.j == null) {
            this.j = this.m.get();
        }
        return this.j;
    }

    public akr c() {
        return this.c;
    }

    public boolean d() {
        return this.e;
    }

    public boolean e() {
        return this.d;
    }

    public int f() {
        return this.h;
    }

    public f g() {
        return this.g;
    }

    public boolean h() {
        return !this.k.isEmpty();
    }

    public boolean i() {
        return this.i != cta$h.a || this.h();
    }

    public boolean j() {
        return this.f;
    }

    public h k() {
        return this.i;
    }

    public void a(d $$0) {
        c $$1 = new c(this, $$0.a);
        akq<cta> $$2 = lt.am.d(this).orElseThrow(() -> new IllegalStateException("Unregistered creative tab: " + String.valueOf(this)));
        this.n.accept($$0, $$1);
        this.k = $$1.a;
        this.l = $$1.b;
    }

    public Collection<cuq> l() {
        return this.k;
    }

    public Collection<cuq> m() {
        return this.l;
    }

    public boolean a(cuq $$0) {
        return this.l.contains($$0);
    }

    public static final class f
    extends Enum<f> {
        public static final /* enum */ f a = new f();
        public static final /* enum */ f b = new f();
        private static final /* synthetic */ f[] c;

        public static f[] values() {
            return (f[])c.clone();
        }

        public static f valueOf(String $$0) {
            return Enum.valueOf(f.class, $$0);
        }

        private static /* synthetic */ f[] a() {
            return new f[]{a, b};
        }

        static {
            c = cta$f.a();
        }
    }

    @FunctionalInterface
    public static interface b {
        public void accept(d var1, e var2);
    }

    public static final class h
    extends Enum<h> {
        public static final /* enum */ h a = new h();
        public static final /* enum */ h b = new h();
        public static final /* enum */ h c = new h();
        public static final /* enum */ h d = new h();
        private static final /* synthetic */ h[] e;

        public static h[] values() {
            return (h[])e.clone();
        }

        public static h valueOf(String $$0) {
            return Enum.valueOf(h.class, $$0);
        }

        private static /* synthetic */ h[] a() {
            return new h[]{a, b, c, d};
        }

        static {
            e = cta$h.a();
        }
    }

    public static class a {
        private static final b a = ($$0, $$1) -> {};
        private final f b;
        private final int c;
        private wz d = wz.i();
        private Supplier<cuq> e = () -> cuq.l;
        private b f = a;
        private boolean g = true;
        private boolean h = true;
        private boolean i = false;
        private h j = cta$h.a;
        private akr k = a;

        public a(f $$0, int $$1) {
            this.b = $$0;
            this.c = $$1;
        }

        public a a(wz $$0) {
            this.d = $$0;
            return this;
        }

        public a a(Supplier<cuq> $$0) {
            this.e = $$0;
            return this;
        }

        public a a(b $$0) {
            this.f = $$0;
            return this;
        }

        public a a() {
            this.i = true;
            return this;
        }

        public a b() {
            this.h = false;
            return this;
        }

        public a c() {
            this.g = false;
            return this;
        }

        protected a a(h $$0) {
            this.j = $$0;
            return this;
        }

        public a a(akr $$0) {
            this.k = $$0;
            return this;
        }

        public cta d() {
            if ((this.j == cta$h.c || this.j == cta$h.b) && this.f != a) {
                throw new IllegalStateException("Special tabs can't have display items");
            }
            cta $$0 = new cta(this.b, this.c, this.j, this.d, this.e, this.f);
            $$0.f = this.i;
            $$0.e = this.h;
            $$0.d = this.g;
            $$0.c = this.k;
            return $$0;
        }
    }

    static class c
    implements e {
        public final Collection<cuq> a = cur.a();
        public final Set<cuq> b = cur.a();
        private final cta c;
        private final cpl d;

        public c(cta $$0, cpl $$1) {
            this.c = $$0;
            this.d = $$1;
        }

        @Override
        public void a(cuq $$0, g $$1) {
            boolean $$2;
            if ($$0.H() != 1) {
                throw new IllegalArgumentException("Stack size must be exactly 1");
            }
            boolean bl2 = $$2 = this.a.contains($$0) && $$1 != cta$g.c;
            if ($$2) {
                throw new IllegalStateException("Accidentally adding the same item stack twice " + $$0.F().getString() + " to a Creative Mode Tab: " + this.c.a().getString());
            }
            if ($$0.g().a(this.d)) {
                switch ($$1.ordinal()) {
                    case 0: {
                        this.a.add($$0);
                        this.b.add($$0);
                        break;
                    }
                    case 1: {
                        this.a.add($$0);
                        break;
                    }
                    case 2: {
                        this.b.add($$0);
                    }
                }
            }
        }
    }

    public static final class d
    extends Record {
        final cpl a;
        private final boolean b;
        private final jo.a c;

        public d(cpl $$0, boolean $$1, jo.a $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        public boolean a(cpl $$0, boolean $$1, jo.a $$2) {
            return !this.a.equals($$0) || this.b != $$1 || this.c != $$2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{d.class, "enabledFeatures;hasPermissions;holders", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{d.class, "enabledFeatures;hasPermissions;holders", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{d.class, "enabledFeatures;hasPermissions;holders", "a", "b", "c"}, this, $$0);
        }

        public cpl a() {
            return this.a;
        }

        public boolean b() {
            return this.b;
        }

        public jo.a c() {
            return this.c;
        }
    }

    public static interface e {
        public void a(cuq var1, g var2);

        default public void a(cuq $$0) {
            this.a($$0, cta$g.a);
        }

        default public void a(dcv $$0, g $$1) {
            this.a(new cuq($$0), $$1);
        }

        default public void a(dcv $$0) {
            this.a(new cuq($$0), cta$g.a);
        }

        default public void a(Collection<cuq> $$0, g $$12) {
            $$0.forEach($$1 -> this.a((cuq)$$1, $$12));
        }

        default public void a(Collection<cuq> $$0) {
            this.a($$0, cta$g.a);
        }
    }

    protected static final class g
    extends Enum<g> {
        public static final /* enum */ g a = new g();
        public static final /* enum */ g b = new g();
        public static final /* enum */ g c = new g();
        private static final /* synthetic */ g[] d;

        public static g[] values() {
            return (g[])d.clone();
        }

        public static g valueOf(String $$0) {
            return Enum.valueOf(g.class, $$0);
        }

        private static /* synthetic */ g[] a() {
            return new g[]{a, b, c};
        }

        static {
            d = cta$g.a();
        }
    }
}

