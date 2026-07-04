/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public interface diq {
    @Nullable
    public dqh a(jd var1, dtc var2);

    @Nullable
    default public <T extends dqh> dqi<T> a(dcw $$0, dtc $$1, dqj<T> $$2) {
        return null;
    }

    @Nullable
    default public <T extends dqh> dyb a(aqu $$0, T $$1) {
        if ($$1 instanceof dyb.b) {
            dyb.b $$2 = (dyb.b)((Object)$$1);
            return $$2.c();
        }
        return null;
    }
}

