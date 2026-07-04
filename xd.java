/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.StringUtils
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.BitSet;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import org.apache.commons.lang3.StringUtils;

public class xd {
    public static final Codec<xd> a = azk.a(a::values).dispatch(xd::c, a::a);
    public static final xd b = new xd(new BitSet(0), xd$a.b);
    public static final xd c = new xd(new BitSet(0), xd$a.a);
    public static final xw d = xw.a.a(n.i).a(new xf(xf.a.a, wz.c("chat.filtered")));
    static final MapCodec<xd> e = MapCodec.unit((Object)c);
    static final MapCodec<xd> f = MapCodec.unit((Object)b);
    static final MapCodec<xd> g = axw.u.xmap(xd::new, xd::d).fieldOf("value");
    private static final char h = '#';
    private final BitSet i;
    private final a j;

    private xd(BitSet $$0, a $$1) {
        this.i = $$0;
        this.j = $$1;
    }

    private xd(BitSet $$0) {
        this.i = $$0;
        this.j = xd$a.c;
    }

    public xd(int $$0) {
        this(new BitSet($$0), xd$a.c);
    }

    private a c() {
        return this.j;
    }

    private BitSet d() {
        return this.i;
    }

    public static xd a(vw $$0) {
        a $$1 = $$0.b(a.class);
        return switch ($$1.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> c;
            case 1 -> b;
            case 2 -> new xd($$0.w(), xd$a.c);
        };
    }

    public static void a(vw $$0, xd $$1) {
        $$0.a($$1.j);
        if ($$1.j == xd$a.c) {
            $$0.a($$1.i);
        }
    }

    public void a(int $$0) {
        this.i.set($$0);
    }

    @Nullable
    public String a(String $$0) {
        return switch (this.j.ordinal()) {
            default -> throw new MatchException(null, null);
            case 1 -> null;
            case 0 -> $$0;
            case 2 -> {
                char[] $$1 = $$0.toCharArray();
                for (int $$2 = 0; $$2 < $$1.length && $$2 < this.i.length(); ++$$2) {
                    if (!this.i.get($$2)) continue;
                    $$1[$$2] = 35;
                }
                yield new String($$1);
            }
        };
    }

    @Nullable
    public wz b(String $$0) {
        return switch (this.j.ordinal()) {
            default -> throw new MatchException(null, null);
            case 1 -> null;
            case 0 -> wz.b($$0);
            case 2 -> {
                xn $$1 = wz.i();
                int $$2 = 0;
                boolean $$3 = this.i.get(0);
                while (true) {
                    int $$4 = $$3 ? this.i.nextClearBit($$2) : this.i.nextSetBit($$2);
                    int v1 = $$4 = $$4 < 0 ? $$0.length() : $$4;
                    if ($$4 == $$2) break;
                    if ($$3) {
                        $$1.b(wz.b(StringUtils.repeat((char)'#', (int)($$4 - $$2))).c(d));
                    } else {
                        $$1.f($$0.substring($$2, $$4));
                    }
                    $$3 = !$$3;
                    $$2 = $$4;
                }
                yield $$1;
            }
        };
    }

    public boolean a() {
        return this.j == xd$a.a;
    }

    public boolean b() {
        return this.j == xd$a.b;
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if ($$0 == null || this.getClass() != $$0.getClass()) {
            return false;
        }
        xd $$1 = (xd)$$0;
        return this.i.equals($$1.i) && this.j == $$1.j;
    }

    public int hashCode() {
        int $$0 = this.i.hashCode();
        $$0 = 31 * $$0 + this.j.hashCode();
        return $$0;
    }

    static final class a
    extends Enum<a>
    implements azk {
        public static final /* enum */ a a = new a("pass_through", () -> e);
        public static final /* enum */ a b = new a("fully_filtered", () -> f);
        public static final /* enum */ a c = new a("partially_filtered", () -> g);
        private final String d;
        private final Supplier<MapCodec<xd>> e;
        private static final /* synthetic */ a[] f;

        public static a[] values() {
            return (a[])f.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(String $$0, Supplier<MapCodec<xd>> $$1) {
            this.d = $$0;
            this.e = $$1;
        }

        @Override
        public String c() {
            return this.d;
        }

        private MapCodec<xd> a() {
            return this.e.get();
        }

        private static /* synthetic */ a[] f() {
            return new a[]{a, b, c};
        }

        static {
            f = xd$a.f();
        }
    }
}

