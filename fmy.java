/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.BanDetails
 *  it.unimi.dsi.fastutil.booleans.BooleanConsumer
 *  org.apache.commons.lang3.StringUtils
 */
import com.mojang.authlib.minecraft.BanDetails;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import java.net.URI;
import java.time.Duration;
import java.time.Instant;
import org.apache.commons.lang3.StringUtils;

public class fmy {
    private static final wz b = wz.c("gui.banned.title.temporary").a(n.r);
    private static final wz c = wz.c("gui.banned.title.permanent").a(n.r);
    public static final wz a = wz.c("gui.banned.name.title").a(n.r);
    private static final wz d = wz.c("gui.banned.skin.title").a(n.r);
    private static final wz e = wz.a("gui.banned.skin.description", wz.a(axj.n));

    public static fna a(BooleanConsumer $$0, BanDetails $$1) {
        return new fna($$0, fmy.a($$1), fmy.b($$1), axj.n, wy.m, true);
    }

    public static fna a(Runnable $$0) {
        URI $$1 = axj.n;
        return new fna($$2 -> {
            if ($$2) {
                ad.k().a($$1);
            }
            $$0.run();
        }, d, e, $$1, wy.m, true);
    }

    public static fna a(String $$0, Runnable $$1) {
        URI $$22 = axj.n;
        return new fna($$2 -> {
            if ($$2) {
                ad.k().a($$22);
            }
            $$1.run();
        }, a, (wz)wz.a("gui.banned.name.description", wz.b($$0).a(n.o), wz.a(axj.n)), $$22, wy.m, true);
    }

    private static wz a(BanDetails $$0) {
        return fmy.f($$0) ? b : c;
    }

    private static wz b(BanDetails $$0) {
        return wz.a("gui.banned.description", fmy.c($$0), fmy.d($$0), wz.a(axj.n));
    }

    private static wz c(BanDetails $$0) {
        String $$1 = $$0.reason();
        String $$2 = $$0.reasonMessage();
        if (StringUtils.isNumeric((CharSequence)$$1)) {
            xn $$7;
            int $$3 = Integer.parseInt($$1);
            gag $$4 = gag.a($$3);
            if ($$4 != null) {
                xn $$5 = xc.a($$4.a().f(), xw.a.a(true));
            } else if ($$2 != null) {
                xn $$6 = wz.a("gui.banned.description.reason_id_message", $$3, $$2).a(n.r);
            } else {
                $$7 = wz.a("gui.banned.description.reason_id", $$3).a(n.r);
            }
            return wz.a("gui.banned.description.reason", $$7);
        }
        return wz.c("gui.banned.description.unknownreason");
    }

    private static wz d(BanDetails $$0) {
        if (fmy.f($$0)) {
            wz $$1 = fmy.e($$0);
            return wz.a("gui.banned.description.temporary", wz.a("gui.banned.description.temporary.duration", $$1).a(n.r));
        }
        return wz.c("gui.banned.description.permanent").a(n.r);
    }

    private static wz e(BanDetails $$0) {
        Duration $$1 = Duration.between(Instant.now(), $$0.expires());
        long $$2 = $$1.toHours();
        if ($$2 > 72L) {
            return wy.a($$1.toDays());
        }
        if ($$2 < 1L) {
            return wy.c($$1.toMinutes());
        }
        return wy.b($$1.toHours());
    }

    private static boolean f(BanDetails $$0) {
        return $$0.expires() != null;
    }
}

