/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.EnumSet;
import java.util.List;
import javax.annotation.Nullable;

public class bzy
extends cam {
    private static final cef d = cef.b().a(8.0).d();
    protected final cfe a;
    private final Class<? extends cfe> e;
    protected final dcw b;
    @Nullable
    protected cfe c;
    private int f;
    private final double g;

    public bzy(cfe $$0, double $$1) {
        this($$0, $$1, $$0.getClass());
    }

    public bzy(cfe $$0, double $$1, Class<? extends cfe> $$2) {
        this.a = $$0;
        this.b = $$0.dO();
        this.e = $$2;
        this.g = $$1;
        this.a(EnumSet.of(cam.a.a, cam.a.b));
    }

    @Override
    public boolean b() {
        if (!this.a.gs()) {
            return false;
        }
        this.c = this.h();
        return this.c != null;
    }

    @Override
    public boolean c() {
        return this.c.bE() && this.c.gs() && this.f < 60 && !this.c.gh();
    }

    @Override
    public void e() {
        this.c = null;
        this.f = 0;
    }

    @Override
    public void a() {
        this.a.I().a(this.c, 10.0f, (float)this.a.ac());
        this.a.N().a((bsr)this.c, this.g);
        ++this.f;
        if (this.f >= this.a(60) && this.a.g((bsr)this.c) < 9.0) {
            this.g();
        }
    }

    @Nullable
    private cfe h() {
        List<? extends cfe> $$0 = this.b.a(this.e, d, this.a, this.a.cK().g(8.0));
        double $$1 = Double.MAX_VALUE;
        cfe $$2 = null;
        for (cfe cfe2 : $$0) {
            if (!this.a.a(cfe2) || cfe2.gh() || !(this.a.g((bsr)cfe2) < $$1)) continue;
            $$2 = cfe2;
            $$1 = this.a.g((bsr)cfe2);
        }
        return $$2;
    }

    protected void g() {
        this.a.a((aqu)this.b, this.c);
    }
}

