/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public final class dkv
extends Enum<dkv>
implements azk {
    public static final /* enum */ dkv a = new dkv("none", h.a);
    public static final /* enum */ dkv b = new dkv("left_right", h.B);
    public static final /* enum */ dkv c = new dkv("front_back", h.z);
    public static final Codec<dkv> d;
    private final String e;
    private final wz f;
    private final h g;
    private static final /* synthetic */ dkv[] h;

    public static dkv[] values() {
        return (dkv[])h.clone();
    }

    public static dkv valueOf(String $$0) {
        return Enum.valueOf(dkv.class, $$0);
    }

    private dkv(String $$0, h $$1) {
        this.e = $$0;
        this.f = wz.c("mirror." + $$0);
        this.g = $$1;
    }

    public int a(int $$0, int $$1) {
        int $$2 = $$1 / 2;
        int $$3 = $$0 > $$2 ? $$0 - $$1 : $$0;
        switch (this.ordinal()) {
            case 2: {
                return ($$1 - $$3) % $$1;
            }
            case 1: {
                return ($$2 - $$3 + $$1) % $$1;
            }
        }
        return $$0;
    }

    public dmm a(ji $$0) {
        ji.a $$1 = $$0.o();
        return this == b && $$1 == ji.a.c || this == c && $$1 == ji.a.a ? dmm.c : dmm.a;
    }

    public ji b(ji $$0) {
        if (this == c && $$0.o() == ji.a.a) {
            return $$0.g();
        }
        if (this == b && $$0.o() == ji.a.c) {
            return $$0.g();
        }
        return $$0;
    }

    public h a() {
        return this.g;
    }

    public wz b() {
        return this.f;
    }

    @Override
    public String c() {
        return this.e;
    }

    private static /* synthetic */ dkv[] d() {
        return new dkv[]{a, b, c};
    }

    static {
        h = dkv.d();
        d = azk.a(dkv::values);
    }
}

