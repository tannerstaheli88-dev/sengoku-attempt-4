/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;

public final class gam
extends Enum<gam> {
    public static final /* enum */ gam a = new gam("generic");
    public static final /* enum */ gam b = new gam("hate_speech");
    public static final /* enum */ gam c = new gam("harassment_or_bullying");
    public static final /* enum */ gam d = new gam("self_harm_or_suicide");
    public static final /* enum */ gam e = new gam("imminent_harm");
    public static final /* enum */ gam f = new gam("defamation_impersonation_false_information");
    public static final /* enum */ gam g = new gam("alcohol_tobacco_drugs");
    public static final /* enum */ gam h = new gam("child_sexual_exploitation_or_abuse");
    public static final /* enum */ gam i = new gam("terrorism_or_violent_extremism");
    public static final /* enum */ gam j = new gam("non_consensual_intimate_imagery");
    private final String k;
    private final wz l;
    private final wz m;
    private static final /* synthetic */ gam[] n;

    public static gam[] values() {
        return (gam[])n.clone();
    }

    public static gam valueOf(String $$0) {
        return Enum.valueOf(gam.class, $$0);
    }

    private gam(String $$0) {
        this.k = $$0.toUpperCase(Locale.ROOT);
        String $$1 = "gui.abuseReport.reason." + $$0;
        this.l = wz.c($$1);
        this.m = wz.c($$1 + ".description");
    }

    public String a() {
        return this.k;
    }

    public wz b() {
        return this.l;
    }

    public wz c() {
        return this.m;
    }

    private static /* synthetic */ gam[] d() {
        return new gam[]{a, b, c, d, e, f, g, h, i, j};
    }

    static {
        n = gam.d();
    }
}

