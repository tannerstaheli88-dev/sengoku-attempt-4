/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public interface ht<T> {
    public void a(hr<T> var1);

    public void a(@Nullable hv var1);

    @Nullable
    public hv a();

    public hu b();

    public static <T extends ev<T>> ht<T> a(final hs<T> $$0, final hu $$1) {
        return new ht<T>(){

            @Override
            public void a(hr<T> $$02) {
                $$0.a(new ho($$1, $$02));
            }

            @Override
            public void a(@Nullable hv $$02) {
                $$0.a($$02);
            }

            @Override
            @Nullable
            public hv a() {
                return $$0.b();
            }

            @Override
            public hu b() {
                return $$1;
            }
        };
    }
}

