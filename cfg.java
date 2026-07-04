/*
 * Decompiled with CFR 0.152.
 */
import java.util.Optional;

public interface cfg {
    public boolean t();

    public void x(boolean var1);

    public void n(cuq var1);

    public void h(ub var1);

    public cuq b();

    public avo x();

    @Deprecated
    public static void a(btp $$0, cuq $$12) {
        $$12.b(kq.g, $$0.aj());
        cxh.a(kq.N, $$12, $$1 -> {
            if ($$0.fZ()) {
                $$1.a("NoAI", $$0.fZ());
            }
            if ($$0.aX()) {
                $$1.a("Silent", $$0.aX());
            }
            if ($$0.aY()) {
                $$1.a("NoGravity", $$0.aY());
            }
            if ($$0.cg()) {
                $$1.a("Glowing", $$0.cg());
            }
            if ($$0.cv()) {
                $$1.a("Invulnerable", $$0.cv());
            }
            $$1.a("Health", $$0.ew());
        });
    }

    @Deprecated
    public static void a(btp $$0, ub $$1) {
        if ($$1.e("NoAI")) {
            $$0.u($$1.q("NoAI"));
        }
        if ($$1.e("Silent")) {
            $$0.e($$1.q("Silent"));
        }
        if ($$1.e("NoGravity")) {
            $$0.f($$1.q("NoGravity"));
        }
        if ($$1.e("Glowing")) {
            $$0.j($$1.q("Glowing"));
        }
        if ($$1.e("Invulnerable")) {
            $$0.n($$1.q("Invulnerable"));
        }
        if ($$1.b("Health", 99)) {
            $$0.v($$1.j("Health"));
        }
    }

    public static <T extends btn> Optional<bqr> a(cmx $$0, bqq $$1, T $$2) {
        cuq $$3 = $$0.b($$1);
        if ($$3.g() == cut.qz && $$2.bE()) {
            $$2.a(((cfg)((Object)$$2)).x(), 1.0f, 1.0f);
            cuq $$4 = ((cfg)((Object)$$2)).b();
            ((cfg)((Object)$$2)).n($$4);
            cuq $$5 = cus.a($$3, $$0, $$4, false);
            $$0.a($$1, $$5);
            dcw $$6 = $$2.dO();
            if (!$$6.B) {
                an.k.a((aqv)$$0, $$4);
            }
            $$2.aq();
            return Optional.of(bqr.a($$6.B));
        }
        return Optional.empty();
    }
}

