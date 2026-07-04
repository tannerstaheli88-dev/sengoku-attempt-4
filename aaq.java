/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class aaq
extends Record
implements aaj {
    private final a c;
    public static final yx<vw, aaq> a = aaj.a(aaq::a, aaq::new);
    public static final aaj.b<aaq> b = aaj.a("debug/hive");

    private aaq(vw $$0) {
        this(new a($$0));
    }

    public aaq(a $$0) {
        this.c = $$0;
    }

    private void a(vw $$0) {
        this.c.a($$0);
    }

    public aaj.b<aaq> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aaq.class, "hiveInfo", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aaq.class, "hiveInfo", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aaq.class, "hiveInfo", "c"}, this, $$0);
    }

    public a b() {
        return this.c;
    }

    public record a(jd a, String b, int c, int d, boolean e) {
        public a(vw $$0) {
            this($$0.e(), $$0.p(), $$0.readInt(), $$0.readInt(), $$0.readBoolean());
        }

        public void a(vw $$0) {
            $$0.a(this.a);
            $$0.a(this.b);
            $$0.p(this.c);
            $$0.p(this.d);
            $$0.a(this.e);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "pos;hiveType;occupantCount;honeyLevel;sedated", "a", "b", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "pos;hiveType;occupantCount;honeyLevel;sedated", "a", "b", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "pos;hiveType;occupantCount;honeyLevel;sedated", "a", "b", "c", "d", "e"}, this, $$0);
        }
    }
}

