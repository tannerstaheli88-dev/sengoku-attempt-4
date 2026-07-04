/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public final class bro
extends Enum<bro>
implements azk {
    public static final /* enum */ bro a = new bro("default");
    public static final /* enum */ bro b = new bro("fall_variants");
    public static final /* enum */ bro c = new bro("intentional_game_design");
    public static final Codec<bro> d;
    private final String e;
    private static final /* synthetic */ bro[] f;

    public static bro[] values() {
        return (bro[])f.clone();
    }

    public static bro valueOf(String $$0) {
        return Enum.valueOf(bro.class, $$0);
    }

    private bro(String $$0) {
        this.e = $$0;
    }

    @Override
    public String c() {
        return this.e;
    }

    private static /* synthetic */ bro[] a() {
        return new bro[]{a, b, c};
    }

    static {
        f = bro.a();
        d = azk.a(bro::values);
    }
}

