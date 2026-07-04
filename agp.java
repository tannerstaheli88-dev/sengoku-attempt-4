/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Instant;

public final class agp
extends Record
implements zg<agi> {
    private final String b;
    private final Instant c;
    private final long d;
    private final fa e;
    private final xg.b f;
    public static final yx<vw, agp> a = zg.a(agp::a, agp::new);

    private agp(vw $$0) {
        this($$0.p(), $$0.t(), $$0.readLong(), new fa($$0), new xg.b($$0));
    }

    public agp(String $$0, Instant $$1, long $$2, fa $$3, xg.b $$4) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b);
        $$0.a(this.c);
        $$0.b(this.d);
        this.e.a($$0);
        this.f.a($$0);
    }

    @Override
    public zi<agp> a() {
        return agg.bk;
    }

    @Override
    public void a(agi $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{agp.class, "command;timeStamp;salt;argumentSignatures;lastSeenMessages", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{agp.class, "command;timeStamp;salt;argumentSignatures;lastSeenMessages", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{agp.class, "command;timeStamp;salt;argumentSignatures;lastSeenMessages", "b", "c", "d", "e", "f"}, this, $$0);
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

    public fa g() {
        return this.e;
    }

    public xg.b h() {
        return this.f;
    }
}

