/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;

public final class fbu
extends Enum<fbu> {
    public static final /* enum */ fbu a = new fbu();
    public static final /* enum */ fbu b = new fbu();
    public static final /* enum */ fbu c = new fbu();
    public static final /* enum */ fbu d = new fbu();
    private static final int e = 1024;
    private static final /* synthetic */ fbu[] f;

    public static fbu[] values() {
        return (fbu[])f.clone();
    }

    public static fbu valueOf(String $$0) {
        return Enum.valueOf(fbu.class, $$0);
    }

    public static fbu a(long $$0) {
        if ($$0 < 1024L) {
            return a;
        }
        try {
            int $$1 = (int)(Math.log($$0) / Math.log(1024.0));
            String $$2 = String.valueOf("KMGTPE".charAt($$1 - 1));
            return fbu.valueOf($$2 + "B");
        }
        catch (Exception $$3) {
            return d;
        }
    }

    public static double a(long $$0, fbu $$1) {
        if ($$1 == a) {
            return $$0;
        }
        return (double)$$0 / Math.pow(1024.0, $$1.ordinal());
    }

    public static String b(long $$0) {
        int $$1 = 1024;
        if ($$0 < 1024L) {
            return $$0 + " B";
        }
        int $$2 = (int)(Math.log($$0) / Math.log(1024.0));
        String $$3 = "" + "KMGTPE".charAt($$2 - 1);
        return String.format(Locale.ROOT, "%.1f %sB", (double)$$0 / Math.pow(1024.0, $$2), $$3);
    }

    public static String b(long $$0, fbu $$1) {
        return String.format(Locale.ROOT, "%." + ($$1 == d ? "1" : "0") + "f %s", fbu.a($$0, $$1), $$1.name());
    }

    private static /* synthetic */ fbu[] a() {
        return new fbu[]{a, b, c, d};
    }

    static {
        f = fbu.a();
    }
}

