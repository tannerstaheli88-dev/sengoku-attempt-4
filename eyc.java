/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.Objects;
import javax.annotation.Nullable;

public interface eyc {
    public int a();

    public boolean b();

    @Nullable
    public yp c();

    default public xn a(yp $$0) {
        return Objects.requireNonNullElse(this.c(), $$0).a(this.a());
    }

    public static xn a(@Nullable eyc $$0, yp $$1) {
        return $$0 != null ? $$0.a($$1) : $$1.a(0);
    }
}

