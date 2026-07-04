/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nullable;

public interface btt {
    public static final String c_ = "AngerTime";
    public static final String d_ = "AngryAt";

    public int a();

    public void a(int var1);

    @Nullable
    public UUID b();

    public void a(@Nullable UUID var1);

    public void c();

    default public void a_(ub $$0) {
        $$0.a(c_, this.a());
        if (this.b() != null) {
            $$0.a(d_, this.b());
        }
    }

    default public void a(dcw $$0, ub $$1) {
        this.a($$1.h(c_));
        if (!($$0 instanceof aqu)) {
            return;
        }
        if (!$$1.b(d_)) {
            this.a((UUID)null);
            return;
        }
        UUID $$2 = $$1.a(d_);
        this.a($$2);
        bsr $$3 = ((aqu)$$0).a($$2);
        if ($$3 == null) {
            return;
        }
        if ($$3 instanceof btp) {
            btp $$4 = (btp)$$3;
            this.h($$4);
            this.a($$4);
        }
        if ($$3 instanceof cmx) {
            cmx $$5 = (cmx)$$3;
            this.h($$5);
            this.c($$5);
        }
    }

    default public void a(aqu $$0, boolean $$1) {
        btn $$2 = this.p();
        UUID $$3 = this.b();
        if (($$2 == null || $$2.ex()) && $$3 != null && $$0.a($$3) instanceof btp) {
            this.Z_();
            return;
        }
        if ($$2 != null && !Objects.equals($$3, $$2.cz())) {
            this.a($$2.cz());
            this.c();
        }
        if (!(this.a() <= 0 || $$2 != null && $$2.am() == bsx.by && $$1)) {
            this.a(this.a() - 1);
            if (this.a() == 0) {
                this.Z_();
            }
        }
    }

    default public boolean a_(btn $$0) {
        if (!this.c($$0)) {
            return false;
        }
        if ($$0.am() == bsx.by && this.a_($$0.dO())) {
            return true;
        }
        return $$0.cz().equals(this.b());
    }

    default public boolean a_(dcw $$0) {
        return $$0.ab().b(dcs.O) && this.ad_() && this.b() == null;
    }

    default public boolean ad_() {
        return this.a() > 0;
    }

    default public void a_(cmx $$0) {
        if (!$$0.dO().ab().b(dcs.N)) {
            return;
        }
        if (!$$0.cz().equals(this.b())) {
            return;
        }
        this.Z_();
    }

    default public void ae_() {
        this.Z_();
        this.c();
    }

    default public void Z_() {
        this.a((btn)null);
        this.a((UUID)null);
        this.h(null);
        this.a(0);
    }

    @Nullable
    public btn ei();

    public void a(@Nullable btn var1);

    public void c(@Nullable cmx var1);

    public void h(@Nullable btn var1);

    public boolean c(btn var1);

    @Nullable
    public btn p();
}

