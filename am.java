/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public final class am
extends Enum<am>
implements azk {
    public static final /* enum */ am a = new am("task", n.k);
    public static final /* enum */ am b = new am("challenge", n.f);
    public static final /* enum */ am c = new am("goal", n.k);
    public static final Codec<am> d;
    private final String e;
    private final n f;
    private final wz g;
    private static final /* synthetic */ am[] h;

    public static am[] values() {
        return (am[])h.clone();
    }

    public static am valueOf(String $$0) {
        return Enum.valueOf(am.class, $$0);
    }

    private am(String $$0, n $$1) {
        this.e = $$0;
        this.f = $$1;
        this.g = wz.c("advancements.toast." + $$0);
    }

    public n a() {
        return this.f;
    }

    public wz b() {
        return this.g;
    }

    @Override
    public String c() {
        return this.e;
    }

    public xn a(ag $$0, aqv $$1) {
        return wz.a("chat.type.advancement." + this.e, $$1.S_(), af.a($$0));
    }

    private static /* synthetic */ am[] d() {
        return new am[]{a, b, c};
    }

    static {
        h = am.d();
        d = azk.a(am::values);
    }
}

