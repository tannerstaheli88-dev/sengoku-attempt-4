/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public class bur {
    public static final Codec<jm<bur>> a = lt.s.s();
    public static final yx<wk, jm<bur>> b = yv.b(lu.c);
    private final double c;
    private boolean d;
    private final String e;
    private a f = bur$a.a;

    protected bur(String $$0, double $$1) {
        this.c = $$1;
        this.e = $$0;
    }

    public double a() {
        return this.c;
    }

    public boolean b() {
        return this.d;
    }

    public bur a(boolean $$0) {
        this.d = $$0;
        return this;
    }

    public bur a(a $$0) {
        this.f = $$0;
        return this;
    }

    public double a(double $$0) {
        return $$0;
    }

    public String c() {
        return this.e;
    }

    public n b(boolean $$0) {
        return this.f.a($$0);
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        private static final /* synthetic */ a[] d;

        public static a[] values() {
            return (a[])d.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        public n a(boolean $$0) {
            return switch (this.ordinal()) {
                default -> throw new MatchException(null, null);
                case 0 -> {
                    if ($$0) {
                        yield n.j;
                    }
                    yield n.m;
                }
                case 1 -> n.h;
                case 2 -> $$0 ? n.m : n.j;
            };
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c};
        }

        static {
            d = bur$a.a();
        }
    }
}

