/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterators
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  io.netty.buffer.ByteBuf
 *  javax.annotation.Nullable
 *  org.joml.Matrix4f
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 */
import com.google.common.collect.Iterators;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class ji
extends Enum<ji>
implements azk {
    public static final /* enum */ ji a = new ji(0, 1, -1, "down", ji$b.b, ji$a.b, new kh(0, -1, 0));
    public static final /* enum */ ji b = new ji(1, 0, -1, "up", ji$b.a, ji$a.b, new kh(0, 1, 0));
    public static final /* enum */ ji c = new ji(2, 3, 2, "north", ji$b.b, ji$a.c, new kh(0, 0, -1));
    public static final /* enum */ ji d = new ji(3, 2, 0, "south", ji$b.a, ji$a.c, new kh(0, 0, 1));
    public static final /* enum */ ji e = new ji(4, 5, 1, "west", ji$b.b, ji$a.a, new kh(-1, 0, 0));
    public static final /* enum */ ji f = new ji(5, 4, 3, "east", ji$b.a, ji$a.a, new kh(1, 0, 0));
    public static final azk.a<ji> g;
    public static final Codec<ji> h;
    public static final IntFunction<ji> i;
    public static final yx<ByteBuf, ji> j;
    private final int k;
    private final int l;
    private final int m;
    private final String n;
    private final a o;
    private final b p;
    private final kh q;
    private static final ji[] r;
    private static final ji[] s;
    private static final ji[] t;
    private static final /* synthetic */ ji[] u;

    public static ji[] values() {
        return (ji[])u.clone();
    }

    public static ji valueOf(String $$0) {
        return Enum.valueOf(ji.class, $$0);
    }

    private ji(int $$0, int $$1, int $$2, String $$3, b $$4, a $$5, kh $$6) {
        this.k = $$0;
        this.m = $$2;
        this.l = $$1;
        this.n = $$3;
        this.o = $$5;
        this.p = $$4;
        this.q = $$6;
    }

    public static ji[] a(bsr $$0) {
        ji $$17;
        float $$1 = $$0.h(1.0f) * ((float)Math.PI / 180);
        float $$2 = -$$0.i(1.0f) * ((float)Math.PI / 180);
        float $$3 = ayo.a($$1);
        float $$4 = ayo.b($$1);
        float $$5 = ayo.a($$2);
        float $$6 = ayo.b($$2);
        boolean $$7 = $$5 > 0.0f;
        boolean $$8 = $$3 < 0.0f;
        boolean $$9 = $$6 > 0.0f;
        float $$10 = $$7 ? $$5 : -$$5;
        float $$11 = $$8 ? -$$3 : $$3;
        float $$12 = $$9 ? $$6 : -$$6;
        float $$13 = $$10 * $$4;
        float $$14 = $$12 * $$4;
        ji $$15 = $$7 ? f : e;
        ji $$16 = $$8 ? b : a;
        ji ji2 = $$17 = $$9 ? d : c;
        if ($$10 > $$12) {
            if ($$11 > $$13) {
                return ji.a($$16, $$15, $$17);
            }
            if ($$14 > $$11) {
                return ji.a($$15, $$17, $$16);
            }
            return ji.a($$15, $$16, $$17);
        }
        if ($$11 > $$14) {
            return ji.a($$16, $$17, $$15);
        }
        if ($$13 > $$11) {
            return ji.a($$17, $$15, $$16);
        }
        return ji.a($$17, $$16, $$15);
    }

    private static ji[] a(ji $$0, ji $$1, ji $$2) {
        return new ji[]{$$0, $$1, $$2, $$2.g(), $$1.g(), $$0.g()};
    }

    public static ji a(Matrix4f $$0, ji $$1) {
        kh $$2 = $$1.q();
        Vector4f $$3 = $$0.transform(new Vector4f((float)$$2.u(), (float)$$2.v(), (float)$$2.w(), 0.0f));
        return ji.a($$3.x(), $$3.y(), $$3.z());
    }

    public static Collection<ji> a(ayw $$0) {
        return ad.b(ji.values(), $$0);
    }

    public static Stream<ji> a() {
        return Stream.of(r);
    }

    public Quaternionf b() {
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> new Quaternionf().rotationX((float)Math.PI);
            case 1 -> new Quaternionf();
            case 2 -> new Quaternionf().rotationXYZ(1.5707964f, 0.0f, (float)Math.PI);
            case 3 -> new Quaternionf().rotationX(1.5707964f);
            case 4 -> new Quaternionf().rotationXYZ(1.5707964f, 0.0f, 1.5707964f);
            case 5 -> new Quaternionf().rotationXYZ(1.5707964f, 0.0f, -1.5707964f);
        };
    }

    public int d() {
        return this.k;
    }

    public int e() {
        return this.m;
    }

    public b f() {
        return this.p;
    }

    public static ji a(bsr $$0, a $$1) {
        return switch ($$1.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> {
                if (f.a($$0.i(1.0f))) {
                    yield f;
                }
                yield e;
            }
            case 2 -> {
                if (d.a($$0.i(1.0f))) {
                    yield d;
                }
                yield c;
            }
            case 1 -> $$0.h(1.0f) < 0.0f ? b : a;
        };
    }

    public ji g() {
        return ji.a(this.l);
    }

    public ji a(a $$0) {
        return switch ($$0.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> {
                if (this == e || this == f) {
                    yield this;
                }
                yield this.r();
            }
            case 1 -> {
                if (this == b || this == a) {
                    yield this;
                }
                yield this.h();
            }
            case 2 -> this == c || this == d ? this : this.t();
        };
    }

    public ji b(a $$0) {
        return switch ($$0.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> {
                if (this == e || this == f) {
                    yield this;
                }
                yield this.s();
            }
            case 1 -> {
                if (this == b || this == a) {
                    yield this;
                }
                yield this.i();
            }
            case 2 -> this == c || this == d ? this : this.u();
        };
    }

    public ji h() {
        return switch (this.ordinal()) {
            case 2 -> f;
            case 5 -> d;
            case 3 -> e;
            case 4 -> c;
            default -> throw new IllegalStateException("Unable to get Y-rotated facing of " + String.valueOf(this));
        };
    }

    private ji r() {
        return switch (this.ordinal()) {
            case 1 -> c;
            case 2 -> a;
            case 0 -> d;
            case 3 -> b;
            default -> throw new IllegalStateException("Unable to get X-rotated facing of " + String.valueOf(this));
        };
    }

    private ji s() {
        return switch (this.ordinal()) {
            case 1 -> d;
            case 3 -> a;
            case 0 -> c;
            case 2 -> b;
            default -> throw new IllegalStateException("Unable to get X-rotated facing of " + String.valueOf(this));
        };
    }

    private ji t() {
        return switch (this.ordinal()) {
            case 1 -> f;
            case 5 -> a;
            case 0 -> e;
            case 4 -> b;
            default -> throw new IllegalStateException("Unable to get Z-rotated facing of " + String.valueOf(this));
        };
    }

    private ji u() {
        return switch (this.ordinal()) {
            case 1 -> e;
            case 4 -> a;
            case 0 -> f;
            case 5 -> b;
            default -> throw new IllegalStateException("Unable to get Z-rotated facing of " + String.valueOf(this));
        };
    }

    public ji i() {
        return switch (this.ordinal()) {
            case 2 -> e;
            case 5 -> c;
            case 3 -> f;
            case 4 -> d;
            default -> throw new IllegalStateException("Unable to get CCW facing of " + String.valueOf(this));
        };
    }

    public int j() {
        return this.q.u();
    }

    public int k() {
        return this.q.v();
    }

    public int l() {
        return this.q.w();
    }

    public Vector3f m() {
        return new Vector3f((float)this.j(), (float)this.k(), (float)this.l());
    }

    public String n() {
        return this.n;
    }

    public a o() {
        return this.o;
    }

    @Nullable
    public static ji a(@Nullable String $$0) {
        return g.a($$0);
    }

    public static ji a(int $$0) {
        return s[ayo.a($$0 % s.length)];
    }

    public static ji b(int $$0) {
        return t[ayo.a($$0 % t.length)];
    }

    @Nullable
    public static ji a(int $$0, int $$1, int $$2) {
        if ($$0 == 0) {
            if ($$1 == 0) {
                if ($$2 > 0) {
                    return d;
                }
                if ($$2 < 0) {
                    return c;
                }
            } else if ($$2 == 0) {
                if ($$1 > 0) {
                    return b;
                }
                return a;
            }
        } else if ($$1 == 0 && $$2 == 0) {
            if ($$0 > 0) {
                return f;
            }
            return e;
        }
        return null;
    }

    public static ji a(double $$0) {
        return ji.b(ayo.a($$0 / 90.0 + 0.5) & 3);
    }

    public static ji a(a $$0, b $$1) {
        return switch ($$0.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> {
                if ($$1 == ji$b.a) {
                    yield f;
                }
                yield e;
            }
            case 1 -> {
                if ($$1 == ji$b.a) {
                    yield b;
                }
                yield a;
            }
            case 2 -> $$1 == ji$b.a ? d : c;
        };
    }

    public float p() {
        return (this.m & 3) * 90;
    }

    public static ji b(ayw $$0) {
        return ad.a(r, $$0);
    }

    public static ji a(double $$0, double $$1, double $$2) {
        return ji.a((float)$$0, (float)$$1, (float)$$2);
    }

    public static ji a(float $$0, float $$1, float $$2) {
        ji $$3 = c;
        float $$4 = Float.MIN_VALUE;
        for (ji $$5 : r) {
            float $$6 = $$0 * (float)$$5.q.u() + $$1 * (float)$$5.q.v() + $$2 * (float)$$5.q.w();
            if (!($$6 > $$4)) continue;
            $$4 = $$6;
            $$3 = $$5;
        }
        return $$3;
    }

    public static ji a(exc $$0) {
        return ji.a($$0.c, $$0.d, $$0.e);
    }

    public String toString() {
        return this.n;
    }

    @Override
    public String c() {
        return this.n;
    }

    private static DataResult<ji> a(ji $$0) {
        return $$0.o().b() ? DataResult.success((Object)$$0) : DataResult.error(() -> "Expected a vertical direction");
    }

    public static ji a(b $$0, a $$1) {
        for (ji $$2 : r) {
            if ($$2.f() != $$0 || $$2.o() != $$1) continue;
            return $$2;
        }
        throw new IllegalArgumentException("No such direction: " + String.valueOf((Object)$$0) + " " + String.valueOf($$1));
    }

    public kh q() {
        return this.q;
    }

    public boolean a(float $$0) {
        float $$1 = $$0 * ((float)Math.PI / 180);
        float $$2 = -ayo.a($$1);
        float $$3 = ayo.b($$1);
        return (float)this.q.u() * $$2 + (float)this.q.w() * $$3 > 0.0f;
    }

    private static /* synthetic */ ji[] w() {
        return new ji[]{a, b, c, d, e, f};
    }

    static {
        u = ji.w();
        g = azk.a(ji::values);
        h = g.validate(ji::a);
        i = axe.a(ji::d, ji.values(), axe.a.b);
        j = yv.a(i, ji::d);
        r = ji.values();
        s = (ji[])Arrays.stream(r).sorted(Comparator.comparingInt($$0 -> $$0.k)).toArray(ji[]::new);
        t = (ji[])Arrays.stream(r).filter($$0 -> $$0.o().d()).sorted(Comparator.comparingInt($$0 -> $$0.m)).toArray(ji[]::new);
    }

    public static abstract sealed class a
    extends Enum<a>
    implements azk,
    Predicate<ji> {
        public static final /* enum */ a a = new a("x"){

            @Override
            public int a(int $$0, int $$1, int $$2) {
                return $$0;
            }

            @Override
            public double a(double $$0, double $$1, double $$2) {
                return $$0;
            }

            @Override
            public /* synthetic */ boolean test(@Nullable Object object) {
                return super.a((ji)object);
            }
        };
        public static final /* enum */ a b = new a("y"){

            @Override
            public int a(int $$0, int $$1, int $$2) {
                return $$1;
            }

            @Override
            public double a(double $$0, double $$1, double $$2) {
                return $$1;
            }

            @Override
            public /* synthetic */ boolean test(@Nullable Object object) {
                return super.a((ji)object);
            }
        };
        public static final /* enum */ a c = new a("z"){

            @Override
            public int a(int $$0, int $$1, int $$2) {
                return $$2;
            }

            @Override
            public double a(double $$0, double $$1, double $$2) {
                return $$2;
            }

            @Override
            public /* synthetic */ boolean test(@Nullable Object object) {
                return super.a((ji)object);
            }
        };
        public static final a[] d;
        public static final azk.a<a> e;
        private final String f;
        private static final /* synthetic */ a[] g;

        public static a[] values() {
            return (a[])g.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        a(String $$0) {
            this.f = $$0;
        }

        @Nullable
        public static a a(String $$0) {
            return e.a($$0);
        }

        public String a() {
            return this.f;
        }

        public boolean b() {
            return this == b;
        }

        public boolean d() {
            return this == a || this == c;
        }

        public String toString() {
            return this.f;
        }

        public static a a(ayw $$0) {
            return ad.a(d, $$0);
        }

        public boolean a(@Nullable ji $$0) {
            return $$0 != null && $$0.o() == this;
        }

        public c e() {
            return switch (this.ordinal()) {
                default -> throw new MatchException(null, null);
                case 0, 2 -> ji$c.a;
                case 1 -> ji$c.b;
            };
        }

        @Override
        public String c() {
            return this.f;
        }

        public abstract int a(int var1, int var2, int var3);

        public abstract double a(double var1, double var3, double var5);

        @Override
        public /* synthetic */ boolean test(@Nullable Object object) {
            return this.a((ji)object);
        }

        private static /* synthetic */ a[] f() {
            return new a[]{a, b, c};
        }

        static {
            g = ji$a.f();
            d = ji$a.values();
            e = azk.a(a::values);
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a = new b(1, "Towards positive");
        public static final /* enum */ b b = new b(-1, "Towards negative");
        private final int c;
        private final String d;
        private static final /* synthetic */ b[] e;

        public static b[] values() {
            return (b[])e.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private b(int $$0, String $$1) {
            this.c = $$0;
            this.d = $$1;
        }

        public int a() {
            return this.c;
        }

        public String b() {
            return this.d;
        }

        public String toString() {
            return this.d;
        }

        public b c() {
            return this == a ? b : a;
        }

        private static /* synthetic */ b[] d() {
            return new b[]{a, b};
        }

        static {
            e = ji$b.d();
        }
    }

    public static final class c
    extends Enum<c>
    implements Iterable<ji>,
    Predicate<ji> {
        public static final /* enum */ c a = new c(new ji[]{c, f, d, e}, new a[]{ji$a.a, ji$a.c});
        public static final /* enum */ c b = new c(new ji[]{b, a}, new a[]{ji$a.b});
        private final ji[] c;
        private final a[] d;
        private static final /* synthetic */ c[] e;

        public static c[] values() {
            return (c[])e.clone();
        }

        public static c valueOf(String $$0) {
            return Enum.valueOf(c.class, $$0);
        }

        private c(ji[] $$0, a[] $$1) {
            this.c = $$0;
            this.d = $$1;
        }

        public ji a(ayw $$0) {
            return ad.a(this.c, $$0);
        }

        public a b(ayw $$0) {
            return ad.a(this.d, $$0);
        }

        public boolean a(@Nullable ji $$0) {
            return $$0 != null && $$0.o().e() == this;
        }

        @Override
        public Iterator<ji> iterator() {
            return Iterators.forArray((Object[])this.c);
        }

        public Stream<ji> a() {
            return Arrays.stream(this.c);
        }

        public List<ji> c(ayw $$0) {
            return ad.b(this.c, $$0);
        }

        public int b() {
            return this.c.length;
        }

        @Override
        public /* synthetic */ boolean test(@Nullable Object object) {
            return this.a((ji)object);
        }

        private static /* synthetic */ c[] c() {
            return new c[]{a, b};
        }

        static {
            e = ji$c.c();
        }
    }
}

