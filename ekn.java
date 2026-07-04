/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public final class ekn
extends Enum<ekn>
implements azk {
    public static final /* enum */ ekn a = new ekn("linear");
    public static final /* enum */ ekn b = new ekn("triangular");
    public static final Codec<ekn> c;
    private final String d;
    private static final /* synthetic */ ekn[] e;

    public static ekn[] values() {
        return (ekn[])e.clone();
    }

    public static ekn valueOf(String $$0) {
        return Enum.valueOf(ekn.class, $$0);
    }

    private ekn(String $$0) {
        this.d = $$0;
    }

    @Override
    public String c() {
        return this.d;
    }

    public int a(ayw $$0, int $$1) {
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> $$0.a($$1);
            case 1 -> ($$0.a($$1) + $$0.a($$1)) / 2;
        };
    }

    private static /* synthetic */ ekn[] a() {
        return new ekn[]{a, b};
    }

    static {
        e = ekn.a();
        c = azk.a(ekn::values);
    }
}

