/*
 * Decompiled with CFR 0.152.
 */
import java.util.Optional;

public abstract class ejq
extends ejr {
    private final a d;
    private final int e;
    private final int f;

    protected ejq(a $$0, int $$1, int $$2, ejr.c $$3) {
        super($$3);
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
    }

    @Override
    public Optional<ejr.b> a(ejr.a $$0) {
        if (ejq.a($$0, this.e, this.f) < $$0.b().f()) {
            return Optional.empty();
        }
        return ejq.a($$0, dyy.a.a, $$1 -> this.a((ekj)$$1, $$0));
    }

    private void a(ekj $$0, ejr.a $$1) {
        dcd $$2 = $$1.h();
        $$0.a(this.d.construct($$1.f(), $$2.d(), $$2.e()));
    }

    @FunctionalInterface
    protected static interface a {
        public ejv construct(dzx var1, int var2, int var3);
    }
}

