/*
 * Decompiled with CFR 0.152.
 */
public class gei {
    public static final wz a = wz.c("quickplay.error.title");
    private static final wz b = wz.c("quickplay.error.invalid_identifier");
    private static final wz c = wz.c("quickplay.error.realm_connect");
    private static final wz d = wz.c("quickplay.error.realm_permission");
    private static final wz e = wz.c("gui.toTitle");
    private static final wz f = wz.c("gui.toWorld");
    private static final wz g = wz.c("gui.toRealms");

    public static void a(fgo $$0, fua.c $$1, fby $$2) {
        String $$3 = $$1.c();
        String $$4 = $$1.d();
        String $$5 = $$1.e();
        if (!azl.h($$3)) {
            gei.a($$0, $$3);
        } else if (!azl.h($$4)) {
            gei.b($$0, $$4);
        } else if (!azl.h($$5)) {
            gei.a($$0, $$2, $$5);
        }
    }

    private static void a(fgo $$0, String $$1) {
        if (!$$0.m().b($$1)) {
            fti $$2 = new fti(new fof());
            $$0.a(new fnk((fod)$$2, a, b, f));
            return;
        }
        $$0.x().a($$1, () -> $$0.a(new fof()));
    }

    private static void b(fgo $$0, String $$1) {
        fzu $$2 = new fzu($$0);
        $$2.a();
        fzt $$3 = $$2.a($$1);
        if ($$3 == null) {
            $$3 = new fzt(grr.a("selectServer.defaultName", new Object[0]), $$1, fzt.c.c);
            $$2.a($$3, true);
            $$2.b();
        }
        gax $$4 = gax.a($$1);
        fnc.a(new fqt(new fof()), $$0, $$4, $$3, true, null);
    }

    /*
     * WARNING - void declaration
     */
    private static void a(fgo $$0, fby $$1, String $$2) {
        void $$9;
        void $$10;
        try {
            long $$3 = Long.parseLong($$2);
            fcr $$4 = $$1.b();
        }
        catch (NumberFormatException $$5) {
            fbt $$6 = new fbt(new fof());
            $$0.a(new fnk((fod)$$6, a, b, g));
            return;
        }
        catch (fdj $$7) {
            fof $$8 = new fof();
            $$0.a(new fnk((fod)$$8, a, c, e));
            return;
        }
        fcp $$11 = $$10.a.stream().filter(arg_0 -> gei.a((long)$$9, arg_0)).findFirst().orElse(null);
        if ($$11 == null) {
            fbt $$12 = new fbt(new fof());
            $$0.a(new fnk((fod)$$12, a, d, g));
            return;
        }
        fof $$13 = new fof();
        ffm $$14 = new ffm($$13, $$11);
        $$0.a(new fed($$13, $$14));
    }

    private static /* synthetic */ boolean a(long $$0, fcp $$1) {
        return $$1.a == $$0;
    }
}

