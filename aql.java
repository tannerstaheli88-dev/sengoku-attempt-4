/*
 * Decompiled with CFR 0.152.
 */
public final class aql
extends Enum<aql> {
    public static final /* enum */ aql a = new aql();
    public static final /* enum */ aql b = new aql();
    public static final /* enum */ aql c = new aql();
    public static final /* enum */ aql d = new aql();
    private static final /* synthetic */ aql[] e;

    public static aql[] values() {
        return (aql[])e.clone();
    }

    public static aql valueOf(String $$0) {
        return Enum.valueOf(aql.class, $$0);
    }

    public boolean a(aql $$0) {
        return this.ordinal() >= $$0.ordinal();
    }

    private static /* synthetic */ aql[] a() {
        return new aql[]{a, b, c, d};
    }

    static {
        e = aql.a();
    }
}

