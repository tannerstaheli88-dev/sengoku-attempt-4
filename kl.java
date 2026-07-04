/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public interface kl {
    public km a();

    @Nullable
    default public <T> T a(kp<? extends T> $$0) {
        return this.a().a($$0);
    }

    default public <T> T a(kp<? extends T> $$0, T $$1) {
        return this.a().a($$0, $$1);
    }

    default public boolean b(kp<?> $$0) {
        return this.a().b($$0);
    }
}

