/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class aip
extends Record
implements zg<aio> {
    private final int b;
    private final ajc c;
    public static final yx<vw, aip> a = zg.a(aip::a, aip::new);
    private static final int d = 0x100000;

    private aip(vw $$0) {
        this($$0.l(), aip.a($$0.q(), $$0));
    }

    public aip(int $$0, ajc $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    private static ajc a(akr $$0, vw $$1) {
        return aip.b($$0, $$1);
    }

    private static aje b(akr $$0, vw $$1) {
        int $$2 = $$1.readableBytes();
        if ($$2 < 0 || $$2 > 0x100000) {
            throw new IllegalArgumentException("Payload may not be larger than 1048576 bytes");
        }
        $$1.j($$2);
        return new aje($$0);
    }

    @Override
    private void a(vw $$0) {
        $$0.c(this.b);
        $$0.a(this.c.a());
        this.c.a($$0);
    }

    @Override
    public zi<aip> a() {
        return aiu.a;
    }

    @Override
    public void a(aio $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aip.class, "transactionId;payload", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aip.class, "transactionId;payload", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aip.class, "transactionId;payload", "b", "c"}, this, $$0);
    }

    public int b() {
        return this.b;
    }

    public ajc e() {
        return this.c;
    }
}

