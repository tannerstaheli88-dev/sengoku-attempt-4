/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public interface bqz
extends bqk {
    public static final String b = "LootTable";
    public static final String c = "LootTableSeed";

    @Nullable
    public akq<erw> aB_();

    public void a(@Nullable akq<erw> var1);

    default public void a(akq<erw> $$0, long $$1) {
        this.a($$0);
        this.a($$1);
    }

    public long aC_();

    public void a(long var1);

    public jd aD_();

    @Nullable
    public dcw i();

    public static void a(dcc $$0, ayw $$1, jd $$2, akq<erw> $$3) {
        dqh $$4 = $$0.c_($$2);
        if ($$4 instanceof bqz) {
            bqz $$5 = (bqz)((Object)$$4);
            $$5.a($$3, $$1.g());
        }
    }

    default public boolean b_(ub $$0) {
        if ($$0.b(b, 8)) {
            this.a(akq.a(lu.bc, akr.a($$0.l(b))));
            if ($$0.b(c, 4)) {
                this.a($$0.i(c));
            } else {
                this.a(0L);
            }
            return true;
        }
        return false;
    }

    default public boolean c_(ub $$0) {
        akq<erw> $$1 = this.aB_();
        if ($$1 == null) {
            return false;
        }
        $$0.a(b, $$1.a().toString());
        long $$2 = this.aC_();
        if ($$2 != 0L) {
            $$0.a(c, $$2);
        }
        return true;
    }

    default public void e_(@Nullable cmx $$0) {
        dcw $$1 = this.i();
        jd $$2 = this.aD_();
        akq<erw> $$3 = this.aB_();
        if ($$3 != null && $$1 != null && $$1.o() != null) {
            erw $$4 = $$1.o().be().b($$3);
            if ($$0 instanceof aqv) {
                an.Q.a((aqv)$$0, $$3);
            }
            this.a((akq<erw>)null);
            eru.a $$5 = new eru.a((aqu)$$1).a(eun.f, exc.b($$2));
            if ($$0 != null) {
                $$5.a($$0.gu()).a(eun.a, $$0);
            }
            $$4.a(this, $$5.a(eum.c), this.aC_());
        }
    }
}

