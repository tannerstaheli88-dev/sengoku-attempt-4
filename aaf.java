/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;

public final class aaf
extends Record
implements aaj {
    private final a c;
    public static final yx<vw, aaf> a = aaj.a(aaf::a, aaf::new);
    public static final aaj.b<aaf> b = aaj.a("debug/bee");

    private aaf(vw $$0) {
        this(new a($$0));
    }

    public aaf(a $$0) {
        this.c = $$0;
    }

    private void a(vw $$0) {
        this.c.a($$0);
    }

    public aaj.b<aaf> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aaf.class, "beeInfo", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aaf.class, "beeInfo", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aaf.class, "beeInfo", "c"}, this, $$0);
    }

    public a b() {
        return this.c;
    }

    public record a(UUID a, int b, exc c, @Nullable eps d, @Nullable jd e, @Nullable jd f, int g, Set<String> h, List<jd> i) {
        private final UUID a;
        private final int b;
        private final exc c;
        @Nullable
        private final eps d;
        @Nullable
        private final jd e;
        @Nullable
        private final jd f;
        private final int g;
        private final Set<String> h;
        private final List<jd> i;

        public a(vw $$0) {
            this($$0.n(), $$0.readInt(), $$0.k(), $$0.c(eps::b), $$0.c(jd.b), $$0.c(jd.b), $$0.readInt(), (Set)((Object)$$0.a(HashSet::new, vw::p)), $$0.a(jd.b));
        }

        public void a(vw $$02) {
            $$02.a(this.a);
            $$02.p(this.b);
            $$02.a(this.c);
            $$02.a(this.d, ($$0, $$1) -> $$1.a((vw)((Object)$$0)));
            $$02.a(this.e, jd.b);
            $$02.a(this.f, jd.b);
            $$02.p(this.g);
            $$02.a(this.h, vw::a);
            $$02.a(this.i, jd.b);
        }

        public boolean a(jd $$0) {
            return Objects.equals($$0, this.e);
        }

        public String a() {
            return age.a(this.a);
        }

        @Override
        public String toString() {
            return this.a();
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "uuid;id;pos;path;hivePos;flowerPos;travelTicks;goals;blacklistedHives", "a", "b", "c", "d", "e", "f", "g", "h", "i"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "uuid;id;pos;path;hivePos;flowerPos;travelTicks;goals;blacklistedHives", "a", "b", "c", "d", "e", "f", "g", "h", "i"}, this, $$0);
        }

        public UUID b() {
            return this.a;
        }

        public int c() {
            return this.b;
        }

        public exc d() {
            return this.c;
        }

        @Nullable
        public eps e() {
            return this.d;
        }

        @Nullable
        public jd f() {
            return this.e;
        }

        @Nullable
        public jd g() {
            return this.f;
        }

        public int h() {
            return this.g;
        }

        public Set<String> i() {
            return this.h;
        }

        public List<jd> j() {
            return this.i;
        }
    }
}

