/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;

public class fek
extends gwq {
    private static final wz b = wz.c("mco.reset.world.seed");
    public static final wz a = wz.c("mco.reset.world.generate");
    private static final int c = 10;
    private static final int B = 210;
    private final flz C = new flz(this);
    private final Consumer<ffg> D;
    private fiv E;
    private ffa F = ffa.a;
    private boolean G = true;
    private final Set<String> H = new HashSet<String>();
    private final wz I;

    public fek(Consumer<ffg> $$0, wz $$1) {
        super(a);
        this.D = $$0;
        this.I = $$1;
    }

    @Override
    public void aT_() {
        this.E = new fiv(this.o, 210, 20, wz.c("mco.reset.world.seed"));
        this.E.f(32);
        this.C.a(this.k, this.o);
        fmd $$02 = this.C.c(fmd.d()).a(10);
        $$02.a(flv.a(this.o, this.E, b));
        $$02.a(fit.a(ffa::a).a((ffa)ffa.values()).a(this.F).a(0, 0, 210, 20, wz.c("selectWorld.mapType"), ($$0, $$1) -> {
            this.F = $$1;
        }));
        $$02.a(fit.b(this.G).a(0, 0, 210, 20, wz.c("selectWorld.mapFeatures"), ($$0, $$1) -> {
            this.G = $$1;
        }));
        this.a($$02);
        fmd $$12 = this.C.b(fmd.e().a(10));
        $$12.a(fim.a(this.I, (fim $$0) -> this.D.accept(this.C())).a());
        $$12.a(fim.a(wy.k, (fim $$0) -> this.d()).a());
        this.C.a($$1 -> {
            fik cfr_ignored_0 = (fik)this.c($$1);
        });
        this.c();
    }

    @Override
    protected void aI_() {
        this.b(this.E);
    }

    private void a(fmd $$0) {
        atp $$12 = ats.c();
        $$12.a();
        $$0.a(fim.a(wz.c("selectWorld.experiments"), (fim $$1) -> this.l.a(new ftf(this, $$12, $$0 -> {
            this.H.clear();
            for (atm $$1 : $$0.f()) {
                if ($$1.l() != atq.d) continue;
                this.H.add($$1.g());
            }
            this.l.a(this);
        }))).a(210).a());
    }

    private ffg C() {
        return new ffg(this.E.a(), this.F, this.G, this.H);
    }

    @Override
    protected void c() {
        this.C.a();
    }

    @Override
    public void d() {
        this.D.accept(null);
    }
}

