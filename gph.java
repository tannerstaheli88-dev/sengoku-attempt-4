/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class gph<T extends cmb, M extends fxw<T>>
extends gov<T, M> {
    private final akr a;
    private final a<T> b;
    private final b<T, M> c;

    public gph(gmf<T, M> $$0, akr $$1, a<T> $$2, b<T, M> $$3) {
        super($$0);
        this.a = $$1;
        this.b = $$2;
        this.c = $$3;
    }

    @Override
    public void a(fbi $$0, gez $$1, int $$2, T $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        if (((bsr)$$3).ci()) {
            return;
        }
        this.a();
        fbm $$10 = $$1.getBuffer(gfh.j(this.a));
        float $$11 = this.b.apply($$3, $$6, $$7);
        int $$12 = axy.b.a(ayo.d($$11 * 255.0f), 255, 255, 255);
        ((fxw)this.c()).a($$0, $$10, $$2, glk.c($$3, 0.0f), $$12);
        this.b();
    }

    private void a() {
        List<fyk> $$02 = this.c.getPartsToDraw((fxw)this.c());
        ((fxw)this.c()).a().e().forEach($$0 -> {
            $$0.l = true;
        });
        $$02.forEach($$0 -> {
            $$0.l = false;
        });
    }

    private void b() {
        ((fxw)this.c()).a().e().forEach($$0 -> {
            $$0.l = false;
        });
    }

    public static interface a<T extends cmb> {
        public float apply(T var1, float var2, float var3);
    }

    public static interface b<T extends cmb, M extends fvk<T>> {
        public List<fyk> getPartsToDraw(M var1);
    }
}

