/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public final class brj
extends Enum<brj>
implements azk {
    public static final /* enum */ brj a = new brj("never");
    public static final /* enum */ brj b = new brj("when_caused_by_living_non_player");
    public static final /* enum */ brj c = new brj("always");
    public static final Codec<brj> d;
    private final String e;
    private static final /* synthetic */ brj[] f;

    public static brj[] values() {
        return (brj[])f.clone();
    }

    public static brj valueOf(String $$0) {
        return Enum.valueOf(brj.class, $$0);
    }

    private brj(String $$0) {
        this.e = $$0;
    }

    @Override
    public String c() {
        return this.e;
    }

    private static /* synthetic */ brj[] a() {
        return new brj[]{a, b, c};
    }

    static {
        f = brj.a();
        d = azk.a(brj::values);
    }
}

