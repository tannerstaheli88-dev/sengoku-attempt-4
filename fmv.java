/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.text2speech.Narrator
 *  javax.annotation.Nullable
 */
import com.mojang.text2speech.Narrator;
import javax.annotation.Nullable;

public class fmv
extends fod {
    private static final wz a = wz.c("accessibility.onboarding.screen.title");
    private static final wz b = wz.c("accessibility.onboarding.screen.narrator");
    private static final int c = 4;
    private static final int r = 16;
    private final fjd s;
    private final fgs u;
    private final boolean v;
    private boolean w;
    private float x;
    private final Runnable y;
    @Nullable
    private fix z;
    private final flz A = new flz(this, this.m(), 33);

    public fmv(fgs $$0, Runnable $$1) {
        super(a);
        this.u = $$0;
        this.y = $$1;
        this.s = new fjd(true);
        this.v = fgo.Q().aV().a();
    }

    @Override
    public void aT_() {
        fmd $$02 = this.A.c(fmd.d());
        $$02.c().b().a(4);
        this.z = $$02.a(new fix(this.m, this.k, this.o), (fmc $$0) -> $$0.a(8));
        fik fik2 = this.u.as().a(this.u);
        if (fik2 instanceof fit) {
            fit $$1;
            this.p = $$1 = (fit)fik2;
            this.p.j = this.v;
            $$02.a(this.p);
        }
        $$02.a(fiq.b(150, $$0 -> this.a(new fra(this, this.l.m)), false));
        $$02.a(fiq.a(150, (fim $$0) -> this.a(new frd((fod)this, this.l.m, this.l.ag())), false));
        this.A.b(fim.a(wy.j, (fim $$0) -> this.d()).a());
        this.A.a(this::c);
        this.c();
    }

    @Override
    protected void c() {
        if (this.z != null) {
            this.z.b(this.m);
        }
        this.A.a();
    }

    @Override
    protected void aI_() {
        if (this.v && this.p != null) {
            this.b(this.p);
        } else {
            super.aI_();
        }
    }

    private int m() {
        return 90;
    }

    @Override
    public void d() {
        this.a(true, this.y);
    }

    private void a(fod $$0) {
        this.a(false, () -> this.l.a($$0));
    }

    private void a(boolean $$0, Runnable $$1) {
        if ($$0) {
            this.u.au();
        }
        Narrator.getNarrator().clear();
        $$1.run();
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        this.C();
        this.s.a($$0, this.m, 1.0f);
    }

    @Override
    protected void a(fhz $$0, float $$1) {
        e.a($$0, this.m, this.n, 1.0f, 0.0f);
    }

    private void C() {
        if (!this.w && this.v) {
            if (this.x < 40.0f) {
                this.x += 1.0f;
            } else if (this.l.aA()) {
                Narrator.getNarrator().say(b.getString(), true);
                this.w = true;
            }
        }
    }
}

