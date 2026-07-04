/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Supplier
 *  com.google.common.base.Suppliers
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  it.unimi.dsi.fastutil.ints.Int2IntMap
 *  it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.IntUnaryOperator;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class gqw
implements gqp {
    static final Logger c = LogUtils.getLogger();
    public static final MapCodec<gqw> b = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)Codec.list(akr.a).fieldOf("textures").forGetter($$0 -> $$0.d), (App)akr.a.fieldOf("palette_key").forGetter($$0 -> $$0.f), (App)Codec.unboundedMap((Codec)Codec.STRING, akr.a).fieldOf("permutations").forGetter($$0 -> $$0.e)).apply((Applicative)$$02, gqw::new));
    private final List<akr> d;
    private final Map<String, akr> e;
    private final akr f;

    private gqw(List<akr> $$0, akr $$1, Map<String, akr> $$2) {
        this.d = $$0;
        this.e = $$2;
        this.f = $$1;
    }

    @Override
    public void a(aue $$0, gqp.a $$1) {
        Supplier $$2 = Suppliers.memoize(() -> gqw.a($$0, this.f));
        HashMap $$3 = new HashMap();
        this.e.forEach((arg_0, arg_1) -> gqw.a($$3, (java.util.function.Supplier)$$2, $$0, arg_0, arg_1));
        for (akr $$4 : this.d) {
            akr $$5 = a.a($$4);
            Optional<auc> $$6 = $$0.getResource($$5);
            if ($$6.isEmpty()) {
                c.warn("Unable to find texture {}", (Object)$$5);
                continue;
            }
            gqv $$7 = new gqv($$5, $$6.get(), $$3.size());
            for (Map.Entry $$8 : $$3.entrySet()) {
                akr $$9 = $$4.g("_" + (String)$$8.getKey());
                $$1.a($$9, new a($$7, (java.util.function.Supplier)$$8.getValue(), $$9));
            }
        }
    }

    private static IntUnaryOperator a(int[] $$0, int[] $$1) {
        if ($$1.length != $$0.length) {
            c.warn("Palette mapping has different sizes: {} and {}", (Object)$$0.length, (Object)$$1.length);
            throw new IllegalArgumentException();
        }
        Int2IntOpenHashMap $$2 = new Int2IntOpenHashMap($$1.length);
        for (int $$3 = 0; $$3 < $$0.length; ++$$3) {
            int $$4 = $$0[$$3];
            if (axy.a.a($$4) == 0) continue;
            $$2.put(axy.a.e($$4), $$1[$$3]);
        }
        return arg_0 -> gqw.a((Int2IntMap)$$2, arg_0);
    }

    /*
     * Enabled aggressive exception aggregation
     */
    public static int[] a(aue $$0, akr $$1) {
        Optional<auc> $$2 = $$0.getResource(a.a($$1));
        if ($$2.isEmpty()) {
            c.error("Failed to load palette image {}", (Object)$$1);
            throw new IllegalArgumentException();
        }
        try (InputStream $$3 = $$2.get().d();){
            faj $$4 = faj.a($$3);
            try {
                int[] nArray = $$4.d();
                if ($$4 != null) {
                    $$4.close();
                }
                return nArray;
            }
            catch (Throwable throwable) {
                if ($$4 != null) {
                    try {
                        $$4.close();
                    }
                    catch (Throwable throwable2) {
                        throwable.addSuppressed(throwable2);
                    }
                }
                throw throwable;
            }
        }
        catch (Exception $$5) {
            c.error("Couldn't load texture {}", (Object)$$1, (Object)$$5);
            throw new IllegalArgumentException();
        }
    }

    @Override
    public gqr a() {
        return gqs.e;
    }

    private static /* synthetic */ int a(Int2IntMap $$0, int $$1) {
        int $$2 = axy.a.a($$1);
        if ($$2 == 0) {
            return $$1;
        }
        int $$3 = axy.a.e($$1);
        int $$4 = $$0.getOrDefault($$3, axy.a.f($$3));
        int $$5 = axy.a.a($$4);
        return axy.a.a($$2 * $$5 / 255, $$4);
    }

    private static /* synthetic */ void a(Map $$0, java.util.function.Supplier $$1, aue $$2, String $$3, akr $$4) {
        $$0.put($$3, Suppliers.memoize(() -> gqw.a((java.util.function.Supplier)$$1, $$2, $$4)));
    }

    private static /* synthetic */ IntUnaryOperator a(java.util.function.Supplier $$0, aue $$1, akr $$2) {
        return gqw.a((int[])$$0.get(), gqw.a($$1, $$2));
    }

    record a(gqv a, java.util.function.Supplier<IntUnaryOperator> b, akr c) implements gqp.b
    {
        private final gqv a;
        private final java.util.function.Supplier<IntUnaryOperator> b;
        private final akr c;

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        @Nullable
        public gqf a(gqo $$0) {
            try {
                faj $$1 = this.a.a().a(this.b.get());
                gqf gqf2 = new gqf(this.c, new gry($$1.a(), $$1.b()), $$1, aug.a);
                return gqf2;
            }
            catch (IOException | IllegalArgumentException $$2) {
                c.error("unable to apply palette to {}", (Object)this.c, (Object)$$2);
                gqf gqf3 = null;
                return gqf3;
            }
            finally {
                this.a.b();
            }
        }

        @Override
        public void a() {
            this.a.b();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "baseImage;palette;permutationLocation", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "baseImage;palette;permutationLocation", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "baseImage;palette;permutationLocation", "a", "b", "c"}, this, $$0);
        }

        public gqv b() {
            return this.a;
        }

        public java.util.function.Supplier<IntUnaryOperator> c() {
            return this.b;
        }

        public akr d() {
            return this.c;
        }

        @Override
        @Nullable
        public /* synthetic */ Object apply(Object object) {
            return this.a((gqo)object);
        }
    }
}

