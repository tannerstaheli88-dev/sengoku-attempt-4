/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public final class gag
extends Enum<gag> {
    public static final /* enum */ gag a = new gag("generic_violation");
    public static final /* enum */ gag b = new gag("false_reporting");
    public static final /* enum */ gag c = new gag("hate_speech");
    public static final /* enum */ gag d = new gag("hate_terrorism_notorious_figure");
    public static final /* enum */ gag e = new gag("harassment_or_bullying");
    public static final /* enum */ gag f = new gag("defamation_impersonation_false_information");
    public static final /* enum */ gag g = new gag("drugs");
    public static final /* enum */ gag h = new gag("fraud");
    public static final /* enum */ gag i = new gag("spam_or_advertising");
    public static final /* enum */ gag j = new gag("nudity_or_pornography");
    public static final /* enum */ gag k = new gag("sexually_inappropriate");
    public static final /* enum */ gag l = new gag("extreme_violence_or_gore");
    public static final /* enum */ gag m = new gag("imminent_harm_to_person_or_property");
    private final wz n;
    private static final /* synthetic */ gag[] o;

    public static gag[] values() {
        return (gag[])o.clone();
    }

    public static gag valueOf(String $$0) {
        return Enum.valueOf(gag.class, $$0);
    }

    private gag(String $$0) {
        this.n = wz.c("gui.banned.reason." + $$0);
    }

    public wz a() {
        return this.n;
    }

    @Nullable
    public static gag a(int $$0) {
        return switch ($$0) {
            case 17, 19, 23, 31 -> a;
            case 2 -> b;
            case 5 -> c;
            case 16, 25 -> d;
            case 21 -> e;
            case 27 -> f;
            case 28 -> g;
            case 29 -> h;
            case 30 -> i;
            case 32 -> j;
            case 33 -> k;
            case 34 -> l;
            case 53 -> m;
            default -> null;
        };
    }

    private static /* synthetic */ gag[] b() {
        return new gag[]{a, b, c, d, e, f, g, h, i, j, k, l, m};
    }

    static {
        o = gag.b();
    }
}

