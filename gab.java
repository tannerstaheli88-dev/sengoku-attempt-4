/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Codec;
import java.time.Instant;
import java.util.Optional;
import javax.annotation.Nullable;

public final class gab
extends Enum<gab>
implements azk {
    public static final /* enum */ gab a = new gab("secure");
    public static final /* enum */ gab b = new gab("modified");
    public static final /* enum */ gab c = new gab("not_secure");
    public static final Codec<gab> d;
    private final String e;
    private static final /* synthetic */ gab[] f;

    public static gab[] values() {
        return (gab[])f.clone();
    }

    public static gab valueOf(String $$0) {
        return Enum.valueOf(gab.class, $$0);
    }

    private gab(String $$0) {
        this.e = $$0;
    }

    public static gab a(xp $$0, wz $$1, Instant $$2) {
        if (!$$0.i() || $$0.b($$2)) {
            return c;
        }
        if (gab.a($$0, $$1)) {
            return b;
        }
        return a;
    }

    private static boolean a(xp $$0, wz $$1) {
        if (!$$1.getString().contains($$0.c())) {
            return true;
        }
        wz $$2 = $$0.n();
        if ($$2 == null) {
            return false;
        }
        return gab.a($$2);
    }

    private static boolean a(wz $$02) {
        return $$02.a(($$0, $$1) -> {
            if (gab.a($$0)) {
                return Optional.of(true);
            }
            return Optional.empty();
        }, xw.a).orElse(false);
    }

    private static boolean a(xw $$0) {
        return !$$0.k().equals(xw.b);
    }

    public boolean a() {
        return this == c;
    }

    @Nullable
    public fgj a(xp $$0) {
        return switch (this.ordinal()) {
            case 1 -> fgj.a($$0.c());
            case 2 -> fgj.c();
            default -> null;
        };
    }

    @Override
    public String c() {
        return this.e;
    }

    private static /* synthetic */ gab[] b() {
        return new gab[]{a, b, c};
    }

    static {
        f = gab.b();
        d = azk.a(gab::values);
    }
}

