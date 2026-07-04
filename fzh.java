/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public final class fzh
extends Enum<fzh> {
    public static final /* enum */ fzh a = new fzh();
    public static final /* enum */ fzh b = new fzh();
    private static final List<fzh> c;
    private static final ka.b d;
    private static final /* synthetic */ fzh[] e;

    public static fzh[] values() {
        return (fzh[])e.clone();
    }

    public static fzh valueOf(String $$0) {
        return Enum.valueOf(fzh.class, $$0);
    }

    public static jt<fzh> a() {
        return new jt<fzh>(c).a(a, d);
    }

    private static /* synthetic */ fzh[] b() {
        return new fzh[]{a, b};
    }

    static {
        e = fzh.b();
        c = List.of(fzh.values());
        d = ka.a(lt.aA);
    }
}

