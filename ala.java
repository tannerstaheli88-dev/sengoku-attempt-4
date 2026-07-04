/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public final class ala
extends Enum<ala> {
    public static final /* enum */ ala a = new ala();
    public static final /* enum */ ala b = new ala();
    public static final /* enum */ ala c = new ala();
    public static final /* enum */ ala d = new ala();
    private static final List<ala> e;
    private static final ka.b f;
    private static final /* synthetic */ ala[] g;

    public static ala[] values() {
        return (ala[])g.clone();
    }

    public static ala valueOf(String $$0) {
        return Enum.valueOf(ala.class, $$0);
    }

    public static jt<ala> a() {
        return new jt<ala>(e).a(a, f);
    }

    private static /* synthetic */ ala[] b() {
        return new ala[]{a, b, c, d};
    }

    static {
        g = ala.b();
        e = List.of(ala.values());
        f = ka.a(lt.aA);
    }
}

