/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public interface dde {
    public boolean a(jd var1, dtc var2, int var3, int var4);

    default public boolean a(jd $$0, dtc $$1, int $$2) {
        return this.a($$0, $$1, $$2, 512);
    }

    public boolean a(jd var1, boolean var2);

    default public boolean b(jd $$0, boolean $$1) {
        return this.a($$0, $$1, null);
    }

    default public boolean a(jd $$0, boolean $$1, @Nullable bsr $$2) {
        return this.a($$0, $$1, $$2, 512);
    }

    public boolean a(jd var1, boolean var2, @Nullable bsr var3, int var4);

    default public boolean b(bsr $$0) {
        return false;
    }
}

