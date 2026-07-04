/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.JavaOps
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.JavaOps;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

public class je<T> {
    private final Codec<T> a;

    je(Codec<T> $$0) {
        this.a = $$0;
    }

    public T a(T $$02, jo.a $$1, jo.a $$2) {
        akp $$3 = $$1.a(JavaOps.INSTANCE);
        akp $$4 = $$2.a(JavaOps.INSTANCE);
        Object $$5 = this.a.encodeStart($$3, $$02).getOrThrow($$0 -> new IllegalStateException("Failed to encode: " + $$0));
        return (T)this.a.parse($$4, $$5).getOrThrow($$0 -> new IllegalStateException("Failed to decode: " + $$0));
    }

    public static class a {
        private final Map<akq<? extends jz<?>>, je<?>> a = new HashMap();

        public <T> a a(akq<? extends jz<? extends T>> $$0, Codec<T> $$1) {
            this.a.put($$0, new je<T>($$1));
            return this;
        }

        @Nullable
        public <T> je<T> a(akq<? extends jz<? extends T>> $$0) {
            return this.a.get($$0);
        }
    }
}

