/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableList;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

public class yk
implements xa {
    public static final Object[] a = new Object[0];
    private static final Codec<Object> d = axw.b.validate(yk::b);
    private static final Codec<Object> e = Codec.either(d, xb.a).xmap($$02 -> $$02.map($$0 -> $$0, $$0 -> Objects.requireNonNullElse($$0.d(), $$0)), $$0 -> {
        Either either;
        if ($$0 instanceof wz) {
            wz $$1 = (wz)$$0;
            either = Either.right((Object)$$1);
        } else {
            either = Either.left((Object)$$0);
        }
        return either;
    });
    public static final MapCodec<yk> b = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)Codec.STRING.fieldOf("translate").forGetter($$0 -> $$0.h), (App)Codec.STRING.lenientOptionalFieldOf("fallback").forGetter($$0 -> Optional.ofNullable($$0.i)), (App)e.listOf().optionalFieldOf("with").forGetter($$0 -> yk.a($$0.j))).apply((Applicative)$$02, yk::a));
    public static final xa.a<yk> c = new xa.a<yk>(b, "translatable");
    private static final xe f = xe.e("%");
    private static final xe g = xe.e("null");
    private final String h;
    @Nullable
    private final String i;
    private final Object[] j;
    @Nullable
    private tw k;
    private List<xe> l = ImmutableList.of();
    private static final Pattern m = Pattern.compile("%(?:(\\d+)\\$)?([A-Za-z%]|$)");

    private static DataResult<Object> b(@Nullable Object $$0) {
        if (!yk.a($$0)) {
            return DataResult.error(() -> "This value needs to be parsed as component");
        }
        return DataResult.success((Object)$$0);
    }

    public static boolean a(@Nullable Object $$0) {
        return $$0 instanceof Number || $$0 instanceof Boolean || $$0 instanceof String;
    }

    private static Optional<List<Object>> a(Object[] $$0) {
        return $$0.length == 0 ? Optional.empty() : Optional.of(Arrays.asList($$0));
    }

    private static Object[] a(Optional<List<Object>> $$02) {
        return $$02.map($$0 -> $$0.isEmpty() ? a : $$0.toArray()).orElse(a);
    }

    private static yk a(String $$0, Optional<String> $$1, Optional<List<Object>> $$2) {
        return new yk($$0, $$1.orElse(null), yk.a($$2));
    }

    public yk(String $$0, @Nullable String $$1, Object[] $$2) {
        this.h = $$0;
        this.i = $$1;
        this.j = $$2;
    }

    @Override
    public xa.a<?> a() {
        return c;
    }

    private void e() {
        tw $$0 = tw.a();
        if ($$0 == this.k) {
            return;
        }
        this.k = $$0;
        String $$1 = this.i != null ? $$0.a(this.h, this.i) : $$0.a(this.h);
        try {
            ImmutableList.Builder $$2 = ImmutableList.builder();
            this.a($$1, arg_0 -> ((ImmutableList.Builder)$$2).add(arg_0));
            this.l = $$2.build();
        }
        catch (yl $$3) {
            this.l = ImmutableList.of((Object)xe.e($$1));
        }
    }

    private void a(String $$0, Consumer<xe> $$1) {
        Matcher $$2 = m.matcher($$0);
        try {
            int $$3 = 0;
            int $$4 = 0;
            while ($$2.find($$4)) {
                int $$5 = $$2.start();
                int $$6 = $$2.end();
                if ($$5 > $$4) {
                    String $$7 = $$0.substring($$4, $$5);
                    if ($$7.indexOf(37) != -1) {
                        throw new IllegalArgumentException();
                    }
                    $$1.accept(xe.e($$7));
                }
                String $$8 = $$2.group(2);
                String $$9 = $$0.substring($$5, $$6);
                if ("%".equals($$8) && "%%".equals($$9)) {
                    $$1.accept(f);
                } else if ("s".equals($$8)) {
                    String $$10 = $$2.group(1);
                    int $$11 = $$10 != null ? Integer.parseInt($$10) - 1 : $$3++;
                    $$1.accept(this.a($$11));
                } else {
                    throw new yl(this, "Unsupported format: '" + $$9 + "'");
                }
                $$4 = $$6;
            }
            if ($$4 < $$0.length()) {
                String $$12 = $$0.substring($$4);
                if ($$12.indexOf(37) != -1) {
                    throw new IllegalArgumentException();
                }
                $$1.accept(xe.e($$12));
            }
        }
        catch (IllegalArgumentException $$13) {
            throw new yl(this, (Throwable)$$13);
        }
    }

    private xe a(int $$0) {
        if ($$0 < 0 || $$0 >= this.j.length) {
            throw new yl(this, $$0);
        }
        Object $$1 = this.j[$$0];
        if ($$1 instanceof wz) {
            wz $$2 = (wz)$$1;
            return $$2;
        }
        return $$1 == null ? g : xe.e($$1.toString());
    }

    @Override
    public <T> Optional<T> a(xe.b<T> $$0, xw $$1) {
        this.e();
        for (xe $$2 : this.l) {
            Optional<T> $$3 = $$2.a($$0, $$1);
            if (!$$3.isPresent()) continue;
            return $$3;
        }
        return Optional.empty();
    }

    @Override
    public <T> Optional<T> a(xe.a<T> $$0) {
        this.e();
        for (xe $$1 : this.l) {
            Optional<T> $$2 = $$1.a($$0);
            if (!$$2.isPresent()) continue;
            return $$2;
        }
        return Optional.empty();
    }

    @Override
    public xn a(@Nullable et $$0, @Nullable bsr $$1, int $$2) throws CommandSyntaxException {
        Object[] $$3 = new Object[this.j.length];
        for (int $$4 = 0; $$4 < $$3.length; ++$$4) {
            Object $$5 = this.j[$$4];
            if ($$5 instanceof wz) {
                wz $$6 = (wz)$$5;
                $$3[$$4] = xc.a($$0, $$6, $$1, $$2);
                continue;
            }
            $$3[$$4] = $$5;
        }
        return xn.a(new yk(this.h, this.i, $$3));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if (!($$0 instanceof yk)) return false;
        yk $$1 = (yk)$$0;
        if (!Objects.equals(this.h, $$1.h)) return false;
        if (!Objects.equals(this.i, $$1.i)) return false;
        if (!Arrays.equals(this.j, $$1.j)) return false;
        return true;
    }

    public int hashCode() {
        int $$0 = Objects.hashCode(this.h);
        $$0 = 31 * $$0 + Objects.hashCode(this.i);
        $$0 = 31 * $$0 + Arrays.hashCode(this.j);
        return $$0;
    }

    public String toString() {
        return "translation{key='" + this.h + "'" + (String)(this.i != null ? ", fallback='" + this.i + "'" : "") + ", args=" + Arrays.toString(this.j) + "}";
    }

    public String b() {
        return this.h;
    }

    @Nullable
    public String c() {
        return this.i;
    }

    public Object[] d() {
        return this.j;
    }
}

