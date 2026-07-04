/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import java.util.Set;

public final class buc
extends Enum<buc> {
    public static final /* enum */ buc a = new buc(0);
    public static final /* enum */ buc b = new buc(1);
    public static final /* enum */ buc c = new buc(2);
    public static final /* enum */ buc d = new buc(3);
    public static final /* enum */ buc e = new buc(4);
    public static final Set<buc> f;
    public static final Set<buc> g;
    private final int h;
    private static final /* synthetic */ buc[] i;

    public static buc[] values() {
        return (buc[])i.clone();
    }

    public static buc valueOf(String $$0) {
        return Enum.valueOf(buc.class, $$0);
    }

    private buc(int $$0) {
        this.h = $$0;
    }

    private int a() {
        return 1 << this.h;
    }

    private boolean b(int $$0) {
        return ($$0 & this.a()) == this.a();
    }

    public static Set<buc> a(int $$0) {
        EnumSet<buc> $$1 = EnumSet.noneOf(buc.class);
        for (buc $$2 : buc.values()) {
            if (!$$2.b($$0)) continue;
            $$1.add($$2);
        }
        return $$1;
    }

    public static int a(Set<buc> $$0) {
        int $$1 = 0;
        for (buc $$2 : $$0) {
            $$1 |= $$2.a();
        }
        return $$1;
    }

    private static /* synthetic */ buc[] b() {
        return new buc[]{a, b, c, d, e};
    }

    static {
        i = buc.b();
        f = Set.of(buc.values());
        g = Set.of(e, d);
    }
}

