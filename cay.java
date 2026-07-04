/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import javax.annotation.Nullable;

public class cay
extends cam {
    protected final btw a;
    private final double b;
    @Nullable
    private eps c;
    private jd d;
    private final boolean e;
    private final List<jd> f = Lists.newArrayList();
    private final int g;
    private final BooleanSupplier h;

    public cay(btw $$0, double $$1, boolean $$2, int $$3, BooleanSupplier $$4) {
        this.a = $$0;
        this.b = $$1;
        this.e = $$2;
        this.g = $$3;
        this.h = $$4;
        this.a(EnumSet.of(cam.a.a));
        if (!cek.a($$0)) {
            throw new IllegalArgumentException("Unsupported mob for MoveThroughVillageGoal");
        }
    }

    @Override
    public boolean b() {
        jd $$1;
        if (!cek.a(this.a)) {
            return false;
        }
        this.h();
        if (this.e && this.a.dO().R()) {
            return false;
        }
        aqu $$02 = (aqu)this.a.dO();
        if (!$$02.a($$1 = this.a.do(), 6)) {
            return false;
        }
        exc $$22 = cem.a(this.a, 15, 7, $$2 -> {
            if (!$$02.c((jd)$$2)) {
                return Double.NEGATIVE_INFINITY;
            }
            Optional<jd> $$3 = $$02.y().d($$0 -> $$0.a(awp.b), this::a, (jd)$$2, 10, ces.b.b);
            return $$3.map($$1 -> -$$1.j($$1)).orElse(Double.NEGATIVE_INFINITY);
        });
        if ($$22 == null) {
            return false;
        }
        Optional<jd> $$3 = $$02.y().d($$0 -> $$0.a(awp.b), this::a, jd.a($$22), 10, ces.b.b);
        if ($$3.isEmpty()) {
            return false;
        }
        this.d = $$3.get().j();
        ccz $$4 = (ccz)this.a.N();
        boolean $$5 = $$4.f();
        $$4.b(this.h.getAsBoolean());
        this.c = $$4.a(this.d, 0);
        $$4.b($$5);
        if (this.c == null) {
            exc $$6 = cej.a(this.a, 10, 7, exc.c(this.d), 1.5707963705062866);
            if ($$6 == null) {
                return false;
            }
            $$4.b(this.h.getAsBoolean());
            this.c = this.a.N().a($$6.c, $$6.d, $$6.e, 0);
            $$4.b($$5);
            if (this.c == null) {
                return false;
            }
        }
        for (int $$7 = 0; $$7 < this.c.e(); ++$$7) {
            epq $$8 = this.c.a($$7);
            jd $$9 = new jd($$8.a, $$8.b + 1, $$8.c);
            if (!die.a(this.a.dO(), $$9)) continue;
            this.c = this.a.N().a((double)$$8.a, (double)$$8.b, (double)$$8.c, 0);
            break;
        }
        return this.c != null;
    }

    @Override
    public boolean c() {
        if (this.a.N().l()) {
            return false;
        }
        return !this.d.a(this.a.dm(), (double)(this.a.dj() + (float)this.g));
    }

    @Override
    public void d() {
        this.a.N().a(this.c, this.b);
    }

    @Override
    public void e() {
        if (this.a.N().l() || this.d.a(this.a.dm(), (double)this.g)) {
            this.f.add(this.d);
        }
    }

    private boolean a(jd $$0) {
        for (jd $$1 : this.f) {
            if (!Objects.equals($$0, $$1)) continue;
            return false;
        }
        return true;
    }

    private void h() {
        if (this.f.size() > 15) {
            this.f.remove(0);
        }
    }
}

