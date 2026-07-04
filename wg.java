/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.function.Supplier;
import javax.annotation.Nullable;

public interface wg {
    public static wg a(final Runnable $$0) {
        return new wg(){

            @Override
            public void a() {
                $$0.run();
            }

            @Override
            @Nullable
            public zg<?> b() {
                $$0.run();
                return null;
            }
        };
    }

    public static wg a(final Supplier<zg<?>> $$0) {
        return new wg(){

            @Override
            @Nullable
            public zg<?> b() {
                return (zg)$$0.get();
            }
        };
    }

    default public void a() {
    }

    @Nullable
    default public zg<?> b() {
        return null;
    }
}

