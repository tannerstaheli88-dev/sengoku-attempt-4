/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public final class bss
extends Enum<bss> {
    public static final /* enum */ bss a = new bss(bss$a.c);
    public static final /* enum */ bss b = new bss(bss$a.b);
    public static final /* enum */ bss c = new bss(bss$a.c);
    public static final /* enum */ bss d = new bss(bss$a.d);
    private final a e;
    private static final /* synthetic */ bss[] f;

    public static bss[] values() {
        return (bss[])f.clone();
    }

    public static bss valueOf(String $$0) {
        return Enum.valueOf(bss.class, $$0);
    }

    private bss(a $$0) {
        this.e = $$0;
    }

    public List<exc> a(float $$0, float $$1) {
        return this.e.create($$0, $$1);
    }

    private static /* synthetic */ bss[] a() {
        return new bss[]{a, b, c, d};
    }

    static {
        f = bss.a();
    }

    public static interface a {
        public static final List<exc> a = List.of(exc.b);
        public static final a b = ($$0, $$1) -> a;
        public static final a c = ($$0, $$1) -> List.of(new exc(0.0, $$1, 0.0));
        public static final a d = ($$0, $$1) -> List.of(new exc(0.0, (double)$$1 / 2.0, 0.0));

        public List<exc> create(float var1, float var2);
    }
}

