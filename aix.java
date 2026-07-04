/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import javax.annotation.Nullable;

public final class aix
extends Record
implements zg<aiw> {
    private final int b;
    @Nullable
    private final ajb c;
    public static final yx<vw, aix> a = zg.a(aix::c, aix::a);
    private static final int d = 0x100000;

    public aix(int $$0, @Nullable ajb $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    private static aix a(vw $$0) {
        int $$1 = $$0.l();
        return new aix($$1, aix.a($$1, $$0));
    }

    private static ajb a(int $$0, vw $$1) {
        return aix.b($$1);
    }

    private static ajb b(vw $$0) {
        int $$1 = $$0.readableBytes();
        if ($$1 < 0 || $$1 > 0x100000) {
            throw new IllegalArgumentException("Payload may not be larger than 1048576 bytes");
        }
        $$0.j($$1);
        return ajd.a;
    }

    private void c(vw $$02) {
        $$02.c(this.b);
        $$02.a(this.c, ($$0, $$1) -> $$1.a((vw)((Object)$$0)));
    }

    @Override
    public zi<aix> a() {
        return aiu.f;
    }

    @Override
    public void a(aiw $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aix.class, "transactionId;payload", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aix.class, "transactionId;payload", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aix.class, "transactionId;payload", "b", "c"}, this, $$0);
    }

    public int b() {
        return this.b;
    }

    @Nullable
    public ajb e() {
        return this.c;
    }
}

