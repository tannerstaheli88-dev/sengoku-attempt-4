/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 */
import com.google.common.annotations.VisibleForTesting;

public interface dzl {
    default public ayw a(jd $$0) {
        return this.a($$0.u(), $$0.v(), $$0.w());
    }

    default public ayw a(akr $$0) {
        return this.a($$0.toString());
    }

    public ayw a(String var1);

    public ayw a(long var1);

    public ayw a(int var1, int var2, int var3);

    @VisibleForTesting
    public void a(StringBuilder var1);
}

