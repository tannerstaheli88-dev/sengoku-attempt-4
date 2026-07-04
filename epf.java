/*
 * Decompiled with CFR 0.152.
 */
public class epf {
    public static final epd a = epf.a("empty", new epb());
    public static final epc b = epf.a("flowing_water", new epk.a());
    public static final epc c = epf.a("water", new epk.b());
    public static final epc d = epf.a("flowing_lava", new eph.a());
    public static final epc e = epf.a("lava", new eph.b());

    private static <T extends epd> T a(String $$0, T $$1) {
        return (T)jz.a(lt.c, $$0, $$1);
    }

    static {
        for (epd $$0 : lt.c) {
            for (epe $$1 : $$0.f().a()) {
                epd.c.b($$1);
            }
        }
    }
}

