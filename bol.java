/*
 * Decompiled with CFR 0.152.
 */
public final class bol
extends Enum<bol> {
    public static final /* enum */ bol a = new bol("pathfinding");
    public static final /* enum */ bol b = new bol("event-loops");
    public static final /* enum */ bol c = new bol("mailboxes");
    public static final /* enum */ bol d = new bol("ticking");
    public static final /* enum */ bol e = new bol("jvm");
    public static final /* enum */ bol f = new bol("chunk rendering");
    public static final /* enum */ bol g = new bol("chunk rendering dispatching");
    public static final /* enum */ bol h = new bol("cpu");
    public static final /* enum */ bol i = new bol("gpu");
    private final String j;
    private static final /* synthetic */ bol[] k;

    public static bol[] values() {
        return (bol[])k.clone();
    }

    public static bol valueOf(String $$0) {
        return Enum.valueOf(bol.class, $$0);
    }

    private bol(String $$0) {
        this.j = $$0;
    }

    public String a() {
        return this.j;
    }

    private static /* synthetic */ bol[] b() {
        return new bol[]{a, b, c, d, e, f, g, h, i};
    }

    static {
        k = bol.b();
    }
}

