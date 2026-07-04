/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;
import javax.annotation.Nullable;

public final class adv
extends Record
implements zg<abu> {
    private final UUID b;
    private final int c;
    @Nullable
    private final xl d;
    private final xs.a e;
    @Nullable
    private final wz f;
    private final xd g;
    private final wv.a h;
    public static final yx<wk, adv> a = zg.a(adv::a, adv::new);

    private adv(wk $$0) {
        this($$0.n(), $$0.l(), $$0.c(xl::a), new xs.a($$0), vw.a($$0, xb.d), xd.a($$0), (wv.a)wv.a.a.decode($$0));
    }

    public adv(UUID $$0, int $$1, @Nullable xl $$2, xs.a $$3, @Nullable wz $$4, xd $$5, wv.a $$6) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
        this.g = $$5;
        this.h = $$6;
    }

    @Override
    private void a(wk $$0) {
        $$0.a(this.b);
        $$0.c(this.c);
        $$0.a(this.d, xl::a);
        this.e.a($$0);
        vw.a($$0, this.f, xb.d);
        xd.a($$0, this.g);
        wv.a.a.encode($$0, this.h);
    }

    @Override
    public zi<adv> a() {
        return agg.aa;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public boolean c() {
        return true;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{adv.class, "sender;index;signature;body;unsignedContent;filterMask;chatType", "b", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{adv.class, "sender;index;signature;body;unsignedContent;filterMask;chatType", "b", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{adv.class, "sender;index;signature;body;unsignedContent;filterMask;chatType", "b", "c", "d", "e", "f", "g", "h"}, this, $$0);
    }

    public UUID b() {
        return this.b;
    }

    public int e() {
        return this.c;
    }

    @Nullable
    public xl f() {
        return this.d;
    }

    public xs.a g() {
        return this.e;
    }

    @Nullable
    public wz h() {
        return this.f;
    }

    public xd i() {
        return this.g;
    }

    public wv.a j() {
        return this.h;
    }
}

