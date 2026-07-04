/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public final class ekc
extends Enum<ekc>
implements azk {
    public static final /* enum */ ekc a = new ekc("none");
    public static final /* enum */ ekc b = new ekc("bury");
    public static final /* enum */ ekc c = new ekc("beard_thin");
    public static final /* enum */ ekc d = new ekc("beard_box");
    public static final /* enum */ ekc e = new ekc("encapsulate");
    public static final Codec<ekc> f;
    private final String g;
    private static final /* synthetic */ ekc[] h;

    public static ekc[] values() {
        return (ekc[])h.clone();
    }

    public static ekc valueOf(String $$0) {
        return Enum.valueOf(ekc.class, $$0);
    }

    private ekc(String $$0) {
        this.g = $$0;
    }

    @Override
    public String c() {
        return this.g;
    }

    private static /* synthetic */ ekc[] a() {
        return new ekc[]{a, b, c, d, e};
    }

    static {
        h = ekc.a();
        f = azk.a(ekc::values);
    }
}

