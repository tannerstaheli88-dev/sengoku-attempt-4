/*
 * Decompiled with CFR 0.152.
 */
public final class dub
extends Enum<dub>
implements azk {
    public static final /* enum */ dub a = new dub("top");
    public static final /* enum */ dub b = new dub("bottom");
    private final String c;
    private static final /* synthetic */ dub[] d;

    public static dub[] values() {
        return (dub[])d.clone();
    }

    public static dub valueOf(String $$0) {
        return Enum.valueOf(dub.class, $$0);
    }

    private dub(String $$0) {
        this.c = $$0;
    }

    public String toString() {
        return this.c;
    }

    @Override
    public String c() {
        return this.c;
    }

    private static /* synthetic */ dub[] a() {
        return new dub[]{a, b};
    }

    static {
        d = dub.a();
    }
}

