/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class euh
extends ete {
    private static final Map<kp<?>, a<?>> b = Stream.of(new a<cwx>(kq.K, cwx::a), new a<cxk>(kq.z, cxk::a), new a<dai>(kq.k, dai::a), new a<dai>(kq.y, dai::a), new a<cxz>(kq.f, cxz::a), new a<csc>(kq.m, csc::a), new a<csc>(kq.l, csc::a), new a<cxn>(kq.n, cxn::a), new a<cuu>(kq.R, cuu::a)).collect(Collectors.toMap(a::a, $$0 -> $$0));
    private static final Codec<a<?>> c = lt.aq.r().comapFlatMap($$0 -> {
        a<?> $$1 = b.get($$0);
        return $$1 != null ? DataResult.success($$1) : DataResult.error(() -> "Can't toggle tooltip visiblity for " + String.valueOf(lt.aq.b((kp<?>)$$0)));
    }, a::a);
    public static final MapCodec<euh> a = RecordCodecBuilder.mapCodec($$02 -> euh.a($$02).and((App)Codec.unboundedMap(c, (Codec)Codec.BOOL).fieldOf("toggles").forGetter($$0 -> $$0.d)).apply((Applicative)$$02, euh::new));
    private final Map<a<?>, Boolean> d;

    private euh(List<evc> $$0, Map<a<?>, Boolean> $$1) {
        super($$0);
        this.d = $$1;
    }

    @Override
    protected cuq a(cuq $$0, err $$12) {
        this.d.forEach(($$1, $$2) -> $$1.a($$0, (boolean)$$2));
        return $$0;
    }

    public etg<euh> b() {
        return eth.P;
    }

    record a<T>(kp<T> a, b<T> b) {
        public void a(cuq $$0, boolean $$1) {
            T $$2 = $$0.a(this.a);
            if ($$2 != null) {
                $$0.b(this.a, this.b.withTooltip($$2, $$1));
            }
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "type;setter", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "type;setter", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "type;setter", "a", "b"}, this, $$0);
        }
    }

    @FunctionalInterface
    static interface b<T> {
        public T withTooltip(T var1, boolean var2);
    }
}

