/*
 * Decompiled with CFR 0.152.
 */
public final class due
extends Enum<due>
implements azk {
    public static final /* enum */ due a = new due("normal");
    public static final /* enum */ due b = new due("sticky");
    private final String c;
    private static final /* synthetic */ due[] d;

    public static due[] values() {
        return (due[])d.clone();
    }

    public static due valueOf(String $$0) {
        return Enum.valueOf(due.class, $$0);
    }

    private due(String $$0) {
        this.c = $$0;
    }

    public String toString() {
        return this.c;
    }

    @Override
    public String c() {
        return this.c;
    }

    private static /* synthetic */ due[] a() {
        return new due[]{a, b};
    }

    static {
        d = due.a();
    }
}

