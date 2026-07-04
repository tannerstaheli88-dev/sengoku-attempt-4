/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public interface bqi {
    public void a();

    public static void a_(@Nullable Object $$0) {
        if ($$0 instanceof bqi) {
            ((bqi)$$0).a();
        }
    }
}

