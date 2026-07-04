/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.Set;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class gk
implements Predicate<dtg> {
    private final dtc a;
    private final Set<duf<?>> b;
    @Nullable
    private final ub c;

    public gk(dtc $$0, Set<duf<?>> $$1, @Nullable ub $$2) {
        this.a = $$0;
        this.b = $$1;
        this.c = $$2;
    }

    public dtc a() {
        return this.a;
    }

    public Set<duf<?>> b() {
        return this.b;
    }

    public boolean a(dtg $$0) {
        dtc $$1 = $$0.a();
        if (!$$1.a(this.a.b())) {
            return false;
        }
        for (duf<?> $$2 : this.b) {
            if ($$1.c($$2) == this.a.c($$2)) continue;
            return false;
        }
        if (this.c != null) {
            dqh $$3 = $$0.b();
            return $$3 != null && uq.a((uy)this.c, $$3.b($$0.c().H_()), true);
        }
        return true;
    }

    public boolean a(aqu $$0, jd $$1) {
        return this.a(new dtg($$0, $$1, false));
    }

    public boolean a(aqu $$0, jd $$1, int $$2) {
        dqh $$4;
        dtc $$3 = dfy.b(this.a, $$0, $$1);
        if ($$3.i()) {
            $$3 = this.a;
        }
        if (!$$0.a($$1, $$3, $$2)) {
            return false;
        }
        if (this.c != null && ($$4 = $$0.c_($$1)) != null) {
            $$4.c(this.c, $$0.H_());
        }
        return true;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((dtg)object);
    }
}

