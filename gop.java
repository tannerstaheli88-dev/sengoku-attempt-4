/*
 * Decompiled with CFR 0.152.
 */
public class gop
extends gov<chl, fwd<chl>> {
    private static final akr[] a = new akr[]{akr.b("textures/entity/llama/decor/white.png"), akr.b("textures/entity/llama/decor/orange.png"), akr.b("textures/entity/llama/decor/magenta.png"), akr.b("textures/entity/llama/decor/light_blue.png"), akr.b("textures/entity/llama/decor/yellow.png"), akr.b("textures/entity/llama/decor/lime.png"), akr.b("textures/entity/llama/decor/pink.png"), akr.b("textures/entity/llama/decor/gray.png"), akr.b("textures/entity/llama/decor/light_gray.png"), akr.b("textures/entity/llama/decor/cyan.png"), akr.b("textures/entity/llama/decor/purple.png"), akr.b("textures/entity/llama/decor/blue.png"), akr.b("textures/entity/llama/decor/brown.png"), akr.b("textures/entity/llama/decor/green.png"), akr.b("textures/entity/llama/decor/red.png"), akr.b("textures/entity/llama/decor/black.png")};
    private static final akr b = akr.b("textures/entity/llama/decor/trader_llama.png");
    private final fwd<chl> c;

    public gop(gmf<chl, fwd<chl>> $$0, fyg $$1) {
        super($$0);
        this.c = new fwd($$1.a(fyj.az));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void a(fbi $$0, gez $$1, int $$2, chl $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        void $$13;
        cti $$10 = $$3.gw();
        if ($$10 != null) {
            akr $$11 = a[$$10.a()];
        } else if ($$3.gn()) {
            akr $$12 = b;
        } else {
            return;
        }
        ((fwd)this.c()).a(this.c);
        this.c.a($$3, $$4, $$5, $$7, $$8, $$9);
        fbm $$14 = $$1.getBuffer(gfh.e((akr)$$13));
        this.c.a($$0, $$14, $$2, gqc.d);
    }
}

