/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.Function;

public final class gwk
extends Enum<gwk> {
    public static final /* enum */ gwk a = new gwk("movement", gwf::new);
    public static final /* enum */ gwk b = new gwk("find_tree", gwe::new);
    public static final /* enum */ gwk c = new gwk("punch_tree", gwh::new);
    public static final /* enum */ gwk d = new gwk("open_inventory", gwg::new);
    public static final /* enum */ gwk e = new gwk("craft_planks", gwd::new);
    public static final /* enum */ gwk f = new gwk("none", gwc::new);
    private final String g;
    private final Function<gwi, ? extends gwj> h;
    private static final /* synthetic */ gwk[] i;

    public static gwk[] values() {
        return (gwk[])i.clone();
    }

    public static gwk valueOf(String $$0) {
        return Enum.valueOf(gwk.class, $$0);
    }

    private <T extends gwj> gwk(String $$0, Function<gwi, T> $$1) {
        this.g = $$0;
        this.h = $$1;
    }

    public gwj a(gwi $$0) {
        return this.h.apply($$0);
    }

    public String a() {
        return this.g;
    }

    public static gwk a(String $$0) {
        for (gwk $$1 : gwk.values()) {
            if (!$$1.g.equals($$0)) continue;
            return $$1;
        }
        return f;
    }

    private static /* synthetic */ gwk[] b() {
        return new gwk[]{a, b, c, d, e, f};
    }

    static {
        i = gwk.b();
    }
}

