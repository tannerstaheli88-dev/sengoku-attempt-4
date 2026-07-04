/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Instant;
import javax.annotation.Nullable;

public final class agq
extends Record
implements zg<agi> {
    private final String b;
    private final Instant c;
    private final long d;
    @Nullable
    private final xl e;
    private final xg.b f;
    public static final yx<vw, agq> a = zg.a(agq::a, agq::new);

    private agq(vw $$0) {
        this($$0.d(256), $$0.t(), $$0.readLong(), $$0.c(xl::a), new xg.b($$0));
    }

    public agq(String $$0, Instant $$1, long $$2, @Nullable xl $$3, xg.b $$4) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b, 256);
        $$0.a(this.c);
        $$0.b(this.d);
        $$0.a(this.e, xl::a);
        this.f.a($$0);
    }

    @Override
    public zi<agq> a() {
        return agg.bl;
    }

    @Override
    public void a(agi $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{agq.class, "message;timeStamp;salt;signature;lastSeenMessages", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{agq.class, "message;timeStamp;salt;signature;lastSeenMessages", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{agq.class, "message;timeStamp;salt;signature;lastSeenMessages", "b", "c", "d", "e", "f"}, this, $$0);
    }

    public String b() {
        return this.b;
    }

    public Instant e() {
        return this.c;
    }

    public long f() {
        return this.d;
    }

    @Nullable
    public xl g() {
        return this.e;
    }

    public xg.b h() {
        return this.f;
    }
}

