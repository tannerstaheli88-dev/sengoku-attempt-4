/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public final class bri
extends Enum<bri>
implements azk {
    public static final /* enum */ bri a = new bri("hurt", avp.ul);
    public static final /* enum */ bri b = new bri("thorns", avp.zx);
    public static final /* enum */ bri c = new bri("drowning", avp.um);
    public static final /* enum */ bri d = new bri("burning", avp.uo);
    public static final /* enum */ bri e = new bri("poking", avp.up);
    public static final /* enum */ bri f = new bri("freezing", avp.un);
    public static final Codec<bri> g;
    private final String h;
    private final avo i;
    private static final /* synthetic */ bri[] j;

    public static bri[] values() {
        return (bri[])j.clone();
    }

    public static bri valueOf(String $$0) {
        return Enum.valueOf(bri.class, $$0);
    }

    private bri(String $$0, avo $$1) {
        this.h = $$0;
        this.i = $$1;
    }

    @Override
    public String c() {
        return this.h;
    }

    public avo a() {
        return this.i;
    }

    private static /* synthetic */ bri[] b() {
        return new bri[]{a, b, c, d, e, f};
    }

    static {
        j = bri.b();
        g = azk.a(bri::values);
    }
}

