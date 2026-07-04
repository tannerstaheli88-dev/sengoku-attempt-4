/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DataResult$Error
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  io.netty.buffer.ByteBuf
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.IntFunction;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public final class buu
extends Record {
    private final akr d;
    private final double e;
    private final a f;
    private static final Logger g = LogUtils.getLogger();
    public static final MapCodec<buu> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)akr.a.fieldOf("id").forGetter(buu::b), (App)Codec.DOUBLE.fieldOf("amount").forGetter(buu::c), (App)buu$a.f.fieldOf("operation").forGetter(buu::d)).apply((Applicative)$$0, buu::new));
    public static final Codec<buu> b = a.codec();
    public static final yx<ByteBuf, buu> c = yx.a(akr.b, buu::b, yv.j, buu::c, buu$a.e, buu::d, buu::new);

    public buu(akr $$0, double $$1, a $$2) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
    }

    public ub a() {
        DataResult $$0 = b.encode((Object)this, (DynamicOps)up.a, (Object)new ub());
        return (ub)$$0.getOrThrow();
    }

    @Nullable
    public static buu a(ub $$0) {
        DataResult $$1 = b.parse((DynamicOps)up.a, (Object)$$0);
        if ($$1.isSuccess()) {
            return (buu)$$1.getOrThrow();
        }
        g.warn("Unable to create attribute: {}", (Object)((DataResult.Error)$$1.error().get()).message());
        return null;
    }

    public boolean a(akr $$0) {
        return $$0.equals(this.d);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{buu.class, "id;amount;operation", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{buu.class, "id;amount;operation", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{buu.class, "id;amount;operation", "d", "e", "f"}, this, $$0);
    }

    public akr b() {
        return this.d;
    }

    public double c() {
        return this.e;
    }

    public a d() {
        return this.f;
    }

    public static final class a
    extends Enum<a>
    implements azk {
        public static final /* enum */ a a = new a("add_value", 0);
        public static final /* enum */ a b = new a("add_multiplied_base", 1);
        public static final /* enum */ a c = new a("add_multiplied_total", 2);
        public static final IntFunction<a> d;
        public static final yx<ByteBuf, a> e;
        public static final Codec<a> f;
        private final String g;
        private final int h;
        private static final /* synthetic */ a[] i;

        public static a[] values() {
            return (a[])i.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(String $$0, int $$1) {
            this.g = $$0;
            this.h = $$1;
        }

        public int a() {
            return this.h;
        }

        @Override
        public String c() {
            return this.g;
        }

        private static /* synthetic */ a[] b() {
            return new a[]{a, b, c};
        }

        static {
            i = buu$a.b();
            d = axe.a(a::a, buu$a.values(), axe.a.a);
            e = yv.a(d, a::a);
            f = azk.a(a::values);
        }
    }
}

