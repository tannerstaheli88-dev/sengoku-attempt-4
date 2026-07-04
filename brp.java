/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import javax.annotation.Nullable;

public final class brp
extends Record {
    private final String i;
    public static final brp a = new brp("generic");
    public static final brp b = new brp("ladder");
    public static final brp c = new brp("vines");
    public static final brp d = new brp("weeping_vines");
    public static final brp e = new brp("twisting_vines");
    public static final brp f = new brp("scaffolding");
    public static final brp g = new brp("other_climbable");
    public static final brp h = new brp("water");

    public brp(String $$0) {
        this.i = $$0;
    }

    public static brp a(dtc $$0) {
        if ($$0.a(dga.cO) || $$0.a(awe.Q)) {
            return b;
        }
        if ($$0.a(dga.ff)) {
            return c;
        }
        if ($$0.a(dga.oz) || $$0.a(dga.oA)) {
            return d;
        }
        if ($$0.a(dga.oB) || $$0.a(dga.oC)) {
            return e;
        }
        if ($$0.a(dga.nS)) {
            return f;
        }
        return g;
    }

    @Nullable
    public static brp a(btn $$0) {
        Optional<jd> $$1 = $$0.eI();
        if ($$1.isPresent()) {
            dtc $$2 = $$0.dO().a_($$1.get());
            return brp.a($$2);
        }
        if ($$0.bf()) {
            return h;
        }
        return null;
    }

    public String a() {
        return "death.fell.accident." + this.i;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{brp.class, "id", "i"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{brp.class, "id", "i"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{brp.class, "id", "i"}, this, $$0);
    }

    public String b() {
        return this.i;
    }
}

