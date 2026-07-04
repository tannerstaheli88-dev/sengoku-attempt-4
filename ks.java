/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DynamicOps
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;

public final class ks<T>
extends Record {
    private final kp<T> b;
    private final T c;
    public static final yx<wk, ks<?>> a = new yx<wk, ks<?>>(){

        public ks<?> a(wk $$0) {
            kp $$1 = (kp)kp.b.decode($$0);
            return 1.a($$0, $$1);
        }

        private static <T> ks<T> a(wk $$0, kp<T> $$1) {
            return new ks<T>($$1, $$1.e().decode($$0));
        }

        public void a(wk $$0, ks<?> $$1) {
            1.b($$0, $$1);
        }

        private static <T> void b(wk $$0, ks<T> $$1) {
            kp.b.encode($$0, $$1.a());
            $$1.a().e().encode($$0, $$1.b());
        }

        @Override
        public /* synthetic */ void encode(Object object, Object object2) {
            this.a((wk)((Object)object), (ks)object2);
        }

        @Override
        public /* synthetic */ Object decode(Object object) {
            return this.a((wk)((Object)object));
        }
    };

    public ks(kp<T> $$0, T $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    static ks<?> a(Map.Entry<kp<?>, Object> $$0) {
        return ks.a($$0.getKey(), $$0.getValue());
    }

    public static <T> ks<T> a(kp<T> $$0, Object $$1) {
        return new ks<Object>($$0, $$1);
    }

    public void a(kr $$0) {
        $$0.b(this.b, this.c);
    }

    public <D> DataResult<D> a(DynamicOps<D> $$0) {
        Codec<T> $$1 = this.b.b();
        if ($$1 == null) {
            return DataResult.error(() -> "Component of type " + String.valueOf(this.b) + " is not encodable");
        }
        return $$1.encodeStart($$0, this.c);
    }

    @Override
    public String toString() {
        return String.valueOf(this.b) + "=>" + String.valueOf(this.c);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ks.class, "type;value", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ks.class, "type;value", "b", "c"}, this, $$0);
    }

    public kp<T> a() {
        return this.b;
    }

    public T b() {
        return this.c;
    }
}

