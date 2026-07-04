/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

public final class aai
extends Record
implements aaj {
    private final a c;
    public static final yx<vw, aai> a = aaj.a(aai::a, aai::new);
    public static final aaj.b<aai> b = aaj.a("debug/breeze");

    private aai(vw $$0) {
        this(new a($$0));
    }

    public aai(a $$0) {
        this.c = $$0;
    }

    private void a(vw $$0) {
        this.c.a($$0);
    }

    public aaj.b<aai> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aai.class, "breezeInfo", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aai.class, "breezeInfo", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aai.class, "breezeInfo", "c"}, this, $$0);
    }

    public a b() {
        return this.c;
    }

    public record a(UUID a, int b, Integer c, jd d) {
        private final UUID a;
        private final int b;
        private final Integer c;
        private final jd d;

        public a(vw $$0) {
            this($$0.n(), $$0.readInt(), $$0.c(vw::readInt), $$0.c(jd.b));
        }

        public void a(vw $$0) {
            $$0.a(this.a);
            $$0.p(this.b);
            $$0.a(this.c, vw::p);
            $$0.a(this.d, jd.b);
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
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "uuid;id;attackTarget;jumpTarget", "a", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "uuid;id;attackTarget;jumpTarget", "a", "b", "c", "d"}, this, $$0);
        }

        public UUID b() {
            return this.a;
        }

        public int c() {
            return this.b;
        }

        public Integer d() {
            return this.c;
        }

        public jd e() {
            return this.d;
        }
    }
}

