/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  javax.annotation.Nullable
 */
import com.google.gson.JsonObject;
import javax.annotation.Nullable;

public abstract class auv<T> {
    @Nullable
    private final T a;

    public auv(@Nullable T $$0) {
        this.a = $$0;
    }

    @Nullable
    T g() {
        return this.a;
    }

    boolean f() {
        return false;
    }

    protected abstract void a(JsonObject var1);
}

