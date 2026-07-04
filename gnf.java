/*
 * Decompiled with CFR 0.152.
 */
public class gnf
extends glc<cks> {
    private static final akr a = akr.b("textures/entity/illager/vindicator.png");

    public gnf(gkj.a $$0) {
        super($$0, new fvy($$0.a(fyj.bR)), 0.5f);
        this.a(new goo<cks, fvy<cks>>(this, (gmf)this, $$0.d()){

            @Override
            public void a(fbi $$0, gez $$1, int $$2, cks $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
                if ($$3.gb()) {
                    super.a($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7, $$8, $$9);
                }
            }
        });
    }

    @Override
    public akr a(cks $$0) {
        return a;
    }
}

