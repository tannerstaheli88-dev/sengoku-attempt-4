/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

public final class aiy
extends Record
implements zg<aiw> {
    private final String b;
    private final UUID c;
    public static final yx<vw, aiy> a = zg.a(aiy::a, aiy::new);

    private aiy(vw $$0) {
        this($$0.d(16), $$0.n());
    }

    public aiy(String $$0, UUID $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b, 16);
        $$0.a(this.c);
    }

    @Override
    public zi<aiy> a() {
        return aiu.g;
    }

    @Override
    public void a(aiw $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aiy.class, "name;profileId", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aiy.class, "name;profileId", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aiy.class, "name;profileId", "b", "c"}, this, $$0);
    }

    public String b() {
        return this.b;
    }

    public UUID e() {
        return this.c;
    }
}

