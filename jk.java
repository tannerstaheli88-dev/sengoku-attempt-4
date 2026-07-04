/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 */
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;

public final class jk
extends Enum<jk>
implements azk {
    public static final /* enum */ jk a = new jk("down_east", ji.a, ji.f);
    public static final /* enum */ jk b = new jk("down_north", ji.a, ji.c);
    public static final /* enum */ jk c = new jk("down_south", ji.a, ji.d);
    public static final /* enum */ jk d = new jk("down_west", ji.a, ji.e);
    public static final /* enum */ jk e = new jk("up_east", ji.b, ji.f);
    public static final /* enum */ jk f = new jk("up_north", ji.b, ji.c);
    public static final /* enum */ jk g = new jk("up_south", ji.b, ji.d);
    public static final /* enum */ jk h = new jk("up_west", ji.b, ji.e);
    public static final /* enum */ jk i = new jk("west_up", ji.e, ji.b);
    public static final /* enum */ jk j = new jk("east_up", ji.f, ji.b);
    public static final /* enum */ jk k = new jk("north_up", ji.c, ji.b);
    public static final /* enum */ jk l = new jk("south_up", ji.d, ji.b);
    private static final Int2ObjectMap<jk> m;
    private final String n;
    private final ji o;
    private final ji p;
    private static final /* synthetic */ jk[] q;

    public static jk[] values() {
        return (jk[])q.clone();
    }

    public static jk valueOf(String $$0) {
        return Enum.valueOf(jk.class, $$0);
    }

    private static int b(ji $$0, ji $$1) {
        return $$1.ordinal() << 3 | $$0.ordinal();
    }

    private jk(String $$0, ji $$1, ji $$2) {
        this.n = $$0;
        this.p = $$1;
        this.o = $$2;
    }

    @Override
    public String c() {
        return this.n;
    }

    public static jk a(ji $$0, ji $$1) {
        int $$2 = jk.b($$0, $$1);
        return (jk)m.get($$2);
    }

    public ji a() {
        return this.p;
    }

    public ji b() {
        return this.o;
    }

    private static /* synthetic */ jk[] d() {
        return new jk[]{a, b, c, d, e, f, g, h, i, j, k, l};
    }

    static {
        q = jk.d();
        m = (Int2ObjectMap)ad.a(new Int2ObjectOpenHashMap(jk.values().length), (? super T $$0) -> {
            for (jk $$1 : jk.values()) {
                $$0.put(jk.b($$1.p, $$1.o), (Object)$$1);
            }
        });
    }
}

