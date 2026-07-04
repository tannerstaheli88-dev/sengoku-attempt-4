/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.util.List;

public final class dmm
extends Enum<dmm>
implements azk {
    public static final /* enum */ dmm a = new dmm("none", h.a);
    public static final /* enum */ dmm b = new dmm("clockwise_90", h.u);
    public static final /* enum */ dmm c = new dmm("180", h.c);
    public static final /* enum */ dmm d = new dmm("counterclockwise_90", h.v);
    public static final Codec<dmm> e;
    private final String f;
    private final h g;
    private static final /* synthetic */ dmm[] h;

    public static dmm[] values() {
        return (dmm[])h.clone();
    }

    public static dmm valueOf(String $$0) {
        return Enum.valueOf(dmm.class, $$0);
    }

    private dmm(String $$0, h $$1) {
        this.f = $$0;
        this.g = $$1;
    }

    public dmm a(dmm $$0) {
        switch ($$0.ordinal()) {
            case 2: {
                switch (this.ordinal()) {
                    case 0: {
                        return c;
                    }
                    case 1: {
                        return d;
                    }
                    case 2: {
                        return a;
                    }
                    case 3: {
                        return b;
                    }
                }
            }
            case 3: {
                switch (this.ordinal()) {
                    case 0: {
                        return d;
                    }
                    case 1: {
                        return a;
                    }
                    case 2: {
                        return b;
                    }
                    case 3: {
                        return c;
                    }
                }
            }
            case 1: {
                switch (this.ordinal()) {
                    case 0: {
                        return b;
                    }
                    case 1: {
                        return c;
                    }
                    case 2: {
                        return d;
                    }
                    case 3: {
                        return a;
                    }
                }
            }
        }
        return this;
    }

    public h a() {
        return this.g;
    }

    public ji a(ji $$0) {
        if ($$0.o() == ji.a.b) {
            return $$0;
        }
        switch (this.ordinal()) {
            case 2: {
                return $$0.g();
            }
            case 3: {
                return $$0.i();
            }
            case 1: {
                return $$0.h();
            }
        }
        return $$0;
    }

    public int a(int $$0, int $$1) {
        switch (this.ordinal()) {
            case 2: {
                return ($$0 + $$1 / 2) % $$1;
            }
            case 3: {
                return ($$0 + $$1 * 3 / 4) % $$1;
            }
            case 1: {
                return ($$0 + $$1 / 4) % $$1;
            }
        }
        return $$0;
    }

    public static dmm a(ayw $$0) {
        return ad.a(dmm.values(), $$0);
    }

    public static List<dmm> b(ayw $$0) {
        return ad.b(dmm.values(), $$0);
    }

    @Override
    public String c() {
        return this.f;
    }

    private static /* synthetic */ dmm[] b() {
        return new dmm[]{a, b, c, d};
    }

    static {
        h = dmm.b();
        e = azk.a(dmm::values);
    }
}

