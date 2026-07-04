/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import java.util.function.Predicate;

public interface bqk
extends bqi {
    public static final float p_ = 4.0f;

    public int b();

    public boolean c();

    public cuq a(int var1);

    public cuq a(int var1, int var2);

    public cuq b(int var1);

    public void a(int var1, cuq var2);

    default public int al_() {
        return 99;
    }

    default public int e_(cuq $$0) {
        return Math.min(this.al_(), $$0.j());
    }

    public void e();

    public boolean a(cmx var1);

    default public void d_(cmx $$0) {
    }

    default public void c(cmx $$0) {
    }

    default public boolean b(int $$0, cuq $$1) {
        return true;
    }

    default public boolean a(bqk $$0, int $$1, cuq $$2) {
        return true;
    }

    default public int a_(cul $$0) {
        int $$1 = 0;
        for (int $$2 = 0; $$2 < this.b(); ++$$2) {
            cuq $$3 = this.a($$2);
            if (!$$3.g().equals($$0)) continue;
            $$1 += $$3.H();
        }
        return $$1;
    }

    default public boolean a(Set<cul> $$0) {
        return this.a_((cuq $$1) -> !$$1.e() && $$0.contains($$1.g()));
    }

    default public boolean a_(Predicate<cuq> $$0) {
        for (int $$1 = 0; $$1 < this.b(); ++$$1) {
            cuq $$2 = this.a($$1);
            if (!$$0.test($$2)) continue;
            return true;
        }
        return false;
    }

    public static boolean a(dqh $$0, cmx $$1) {
        return bqk.a($$0, $$1, 4.0f);
    }

    public static boolean a(dqh $$0, cmx $$1, float $$2) {
        dcw $$3 = $$0.i();
        jd $$4 = $$0.aD_();
        if ($$3 == null) {
            return false;
        }
        if ($$3.c_($$4) != $$0) {
            return false;
        }
        return $$1.a($$4, (double)$$2);
    }
}

