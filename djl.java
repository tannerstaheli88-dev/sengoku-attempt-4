/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public abstract class djl
extends dfy {
    protected final ji a;
    protected final boolean b;
    protected final exv d;

    protected djl(dtb.d $$0, ji $$1, exv $$2, boolean $$3) {
        super($$0);
        this.a = $$1;
        this.d = $$2;
        this.b = $$3;
    }

    protected abstract MapCodec<? extends djl> a();

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        dtc $$1 = $$0.q().a_($$0.a().a(this.a));
        if ($$1.a(this.c()) || $$1.a(this.b())) {
            return this.b().o();
        }
        return this.a($$0.q());
    }

    public dtc a(dcx $$0) {
        return this.o();
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        jd $$3 = $$2.a(this.a.g());
        dtc $$4 = $$1.a_($$3);
        if (!this.m($$4)) {
            return false;
        }
        return $$4.a(this.c()) || $$4.a(this.b()) || $$4.d($$1, $$3, this.a);
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        if (!$$0.a((dcz)$$1, $$2)) {
            $$1.b($$2, true);
        }
    }

    protected boolean m(dtc $$0) {
        return true;
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return this.d;
    }

    protected abstract djn c();

    protected abstract dfy b();
}

