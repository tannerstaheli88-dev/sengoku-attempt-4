/*
 * Decompiled with CFR 0.152.
 */
public interface wf {
    public zh a();

    public vu b();

    public void a(vv var1);

    default public void a(zg $$0, Exception $$1) throws z {
        throw zj.a($$1, $$0, this);
    }

    default public vv a(wz $$0, Throwable $$1) {
        return new vv($$0);
    }

    public boolean c();

    default public boolean a(zg<?> $$0) {
        return this.c();
    }

    default public void a(o $$0) {
        p $$1 = $$0.a("Connection");
        $$1.a("Protocol", () -> this.b().a());
        $$1.a("Flow", () -> this.a().toString());
        this.a($$0, $$1);
    }

    default public void a(o $$0, p $$1) {
    }
}

