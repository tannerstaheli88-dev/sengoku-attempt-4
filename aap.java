/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;

public final class aap
extends Record
implements aaj {
    private final int c;
    private final jd d;
    private final List<a> e;
    public static final yx<vw, aap> a = aaj.a(aap::a, aap::new);
    public static final aaj.b<aap> b = aaj.a("debug/goal_selector");

    private aap(vw $$0) {
        this($$0.readInt(), $$0.e(), $$0.a(a::new));
    }

    public aap(int $$0, jd $$1, List<a> $$2) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
    }

    private void a(vw $$02) {
        $$02.p(this.c);
        $$02.a(this.d);
        $$02.a(this.e, ($$0, $$1) -> $$1.a((vw)((Object)$$0)));
    }

    public aaj.b<aap> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aap.class, "entityId;pos;goals", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aap.class, "entityId;pos;goals", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aap.class, "entityId;pos;goals", "c", "d", "e"}, this, $$0);
    }

    public int b() {
        return this.c;
    }

    public jd c() {
        return this.d;
    }

    public List<a> d() {
        return this.e;
    }

    public record a(int a, boolean b, String c) {
        public a(vw $$0) {
            this($$0.readInt(), $$0.readBoolean(), $$0.d(255));
        }

        public void a(vw $$0) {
            $$0.p(this.a);
            $$0.a(this.b);
            $$0.a(this.c);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "priority;isRunning;name", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "priority;isRunning;name", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "priority;isRunning;name", "a", "b", "c"}, this, $$0);
        }
    }
}

