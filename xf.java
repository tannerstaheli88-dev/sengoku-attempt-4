/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonParser
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.JsonOps
 *  com.mojang.serialization.Lifecycle
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.google.gson.JsonParser;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import javax.annotation.Nullable;

public class xf {
    public static final Codec<xf> a = Codec.withAlternative((Codec)e.a.codec(), (Codec)e.b.codec()).xmap(xf::new, $$0 -> $$0.b);
    private final e<?> b;

    public <T> xf(a<T> $$0, T $$1) {
        this(new e<T>($$0, $$1));
    }

    private xf(e<?> $$0) {
        this.b = $$0;
    }

    public a<?> a() {
        return this.b.c;
    }

    @Nullable
    public <T> T a(a<T> $$0) {
        if (this.b.c == $$0) {
            return $$0.a(this.b.d);
        }
        return null;
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if ($$0 == null || this.getClass() != $$0.getClass()) {
            return false;
        }
        return ((xf)$$0).b.equals(this.b);
    }

    public String toString() {
        return this.b.toString();
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    static final class e<T>
    extends Record {
        final a<T> c;
        final T d;
        public static final MapCodec<e<?>> a = xf$a.e.dispatchMap("action", e::a, $$0 -> $$0.h);
        public static final MapCodec<e<?>> b = xf$a.e.dispatchMap("action", e::a, $$0 -> $$0.i);

        e(a<T> $$0, T $$1) {
            this.c = $$0;
            this.d = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{e.class, "action;value", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{e.class, "action;value", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{e.class, "action;value", "c", "d"}, this, $$0);
        }

        public a<T> a() {
            return this.c;
        }

        public T b() {
            return this.d;
        }
    }

    public static class a<T>
    implements azk {
        public static final a<wz> a = new a<wz>("show_text", true, xb.a, ($$0, $$1) -> DataResult.success((Object)$$0));
        public static final a<c> b = new a<c>("show_item", true, xf$c.b, c::a);
        public static final a<b> c = new a<b>("show_entity", true, xf$b.a, b::a);
        public static final Codec<a<?>> d = azk.b(() -> new a[]{a, b, c});
        public static final Codec<a<?>> e = d.validate(a::a);
        private final String f;
        private final boolean g;
        final MapCodec<e<T>> h;
        final MapCodec<e<T>> i;

        public a(String $$02, boolean $$1, Codec<T> $$2, final d<T> $$3) {
            this.f = $$02;
            this.g = $$1;
            this.h = $$2.xmap($$0 -> new e<Object>(this, $$0), $$0 -> $$0.d).fieldOf("contents");
            this.i = new Codec<e<T>>(){

                public <D> DataResult<Pair<e<T>, D>> decode(DynamicOps<D> $$0, D $$1) {
                    return xb.a.decode($$0, $$1).flatMap($$2 -> {
                        DataResult $$5;
                        if ($$0 instanceof akp) {
                            akp $$32 = (akp)$$0;
                            DataResult $$4 = $$3.parse((wz)$$2.getFirst(), $$32);
                        } else {
                            $$5 = $$3.parse((wz)$$2.getFirst(), null);
                        }
                        return $$5.map($$1 -> Pair.of(new e<Object>(this, $$1), (Object)$$2.getSecond()));
                    });
                }

                public <D> DataResult<D> a(e<T> $$0, DynamicOps<D> $$1, D $$2) {
                    return DataResult.error(() -> "Can't encode in legacy format");
                }

                public /* synthetic */ DataResult encode(Object object, DynamicOps dynamicOps, Object object2) {
                    return this.a((e)object, dynamicOps, object2);
                }
            }.fieldOf("value");
        }

        public boolean a() {
            return this.g;
        }

        @Override
        public String c() {
            return this.f;
        }

        T a(Object $$0) {
            return (T)$$0;
        }

        public String toString() {
            return "<action " + this.f + ">";
        }

        private static DataResult<a<?>> a(@Nullable a<?> $$0) {
            if ($$0 == null) {
                return DataResult.error(() -> "Unknown action");
            }
            if (!$$0.a()) {
                return DataResult.error(() -> "Action not allowed: " + String.valueOf($$0));
            }
            return DataResult.success($$0, (Lifecycle)Lifecycle.stable());
        }
    }

    public static interface d<T> {
        public DataResult<T> parse(wz var1, @Nullable akp<?> var2);
    }

    public static class c {
        public static final Codec<c> a = cuq.b.xmap(c::new, c::a);
        private static final Codec<c> c = cuq.g.xmap(c::new, c::a);
        public static final Codec<c> b = Codec.withAlternative(a, c);
        private final jm<cul> d;
        private final int e;
        private final kn f;
        @Nullable
        private cuq g;

        c(jm<cul> $$0, int $$1, kn $$2) {
            this.d = $$0;
            this.e = $$1;
            this.f = $$2;
        }

        public c(cuq $$0) {
            this($$0.h(), $$0.H(), $$0.d());
        }

        public boolean equals(Object $$0) {
            if (this == $$0) {
                return true;
            }
            if ($$0 == null || this.getClass() != $$0.getClass()) {
                return false;
            }
            c $$1 = (c)$$0;
            return this.e == $$1.e && this.d.equals($$1.d) && this.f.equals($$1.f);
        }

        public int hashCode() {
            int $$0 = this.d.hashCode();
            $$0 = 31 * $$0 + this.e;
            $$0 = 31 * $$0 + this.f.hashCode();
            return $$0;
        }

        public cuq a() {
            if (this.g == null) {
                this.g = new cuq(this.d, this.e, this.f);
            }
            return this.g;
        }

        private static DataResult<c> a(wz $$0, @Nullable akp<?> $$1) {
            try {
                ub $$2 = uz.a($$0.getString());
                up $$3 = $$1 != null ? $$1.a(up.a) : up.a;
                return cuq.b.parse((DynamicOps)$$3, (Object)$$2).map(c::new);
            }
            catch (CommandSyntaxException $$4) {
                return DataResult.error(() -> "Failed to parse item tag: " + $$4.getMessage());
            }
        }
    }

    public static class b {
        public static final Codec<b> a = RecordCodecBuilder.create($$02 -> $$02.group((App)lt.f.r().fieldOf("type").forGetter($$0 -> $$0.b), (App)kg.f.fieldOf("id").forGetter($$0 -> $$0.c), (App)xb.a.lenientOptionalFieldOf("name").forGetter($$0 -> $$0.d)).apply((Applicative)$$02, b::new));
        public final bsx<?> b;
        public final UUID c;
        public final Optional<wz> d;
        @Nullable
        private List<wz> e;

        public b(bsx<?> $$0, UUID $$1, @Nullable wz $$2) {
            this($$0, $$1, Optional.ofNullable($$2));
        }

        public b(bsx<?> $$0, UUID $$1, Optional<wz> $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public static DataResult<b> a(wz $$0, @Nullable akp<?> $$1) {
            try {
                ub $$22 = uz.a($$0.getString());
                JsonOps $$3 = $$1 != null ? $$1.a(JsonOps.INSTANCE) : JsonOps.INSTANCE;
                DataResult $$4 = xb.a.parse((DynamicOps)$$3, (Object)JsonParser.parseString((String)$$22.l("name")));
                bsx<?> $$5 = lt.f.a(akr.a($$22.l("type")));
                UUID $$6 = UUID.fromString($$22.l("id"));
                return $$4.map($$2 -> new b($$5, $$6, (wz)$$2));
            }
            catch (Exception $$7) {
                return DataResult.error(() -> "Failed to parse tooltip: " + $$7.getMessage());
            }
        }

        public List<wz> a() {
            if (this.e == null) {
                this.e = new ArrayList<wz>();
                this.d.ifPresent(this.e::add);
                this.e.add(wz.a("gui.entity_tooltip.type", this.b.h()));
                this.e.add(wz.b(this.c.toString()));
            }
            return this.e;
        }

        public boolean equals(Object $$0) {
            if (this == $$0) {
                return true;
            }
            if ($$0 == null || this.getClass() != $$0.getClass()) {
                return false;
            }
            b $$1 = (b)$$0;
            return this.b.equals($$1.b) && this.c.equals($$1.c) && this.d.equals($$1.d);
        }

        public int hashCode() {
            int $$0 = this.b.hashCode();
            $$0 = 31 * $$0 + this.c.hashCode();
            $$0 = 31 * $$0 + this.d.hashCode();
            return $$0;
        }
    }
}

