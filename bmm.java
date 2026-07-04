/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap
 *  it.unimi.dsi.fastutil.objects.Object2ObjectMap
 *  javax.annotation.Nullable
 */
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import java.util.Objects;
import javax.annotation.Nullable;

public final class bmm {
    private final Object2ObjectMap<bmf<?>, Object> a = new Object2ObjectArrayMap();

    public <T> void a(bmf<T> $$0, @Nullable T $$1) {
        this.a.put($$0, $$1);
    }

    @Nullable
    public <T> T a(bmf<T> $$0) {
        return (T)this.a.get($$0);
    }

    public <T> T b(bmf<T> $$0) {
        return Objects.requireNonNull(this.a($$0));
    }

    public <T> T b(bmf<T> $$0, T $$1) {
        return Objects.requireNonNullElse(this.a($$0), $$1);
    }

    @Nullable
    @SafeVarargs
    public final <T> T a(bmf<T> ... $$0) {
        for (bmf<T> $$1 : $$0) {
            T $$2 = this.a($$1);
            if ($$2 == null) continue;
            return $$2;
        }
        return null;
    }

    @SafeVarargs
    public final <T> T b(bmf<T> ... $$0) {
        return Objects.requireNonNull(this.a($$0));
    }

    public String toString() {
        return this.a.toString();
    }

    public void a(bmm $$0) {
        this.a.putAll($$0.a);
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if ($$0 instanceof bmm) {
            bmm $$1 = (bmm)$$0;
            return this.a.equals($$1.a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}

