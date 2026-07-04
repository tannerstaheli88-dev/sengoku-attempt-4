/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 */
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.joml.Matrix4f;

public class gii {
    private static final int a = axy.b.a(255, 255, 100, 255);
    private static final int b = axy.b.a(255, 100, 255, 255);
    private static final int c = axy.b.a(255, 0, 255, 0);
    private static final int d = axy.b.a(255, 255, 165, 0);
    private static final int e = axy.b.a(255, 255, 0, 0);
    private static final int f = 20;
    private static final float g = 0.31415927f;
    private final fgo h;
    private final Map<Integer, aai.a> i = new HashMap<Integer, aai.a>();

    public gii(fgo $$0) {
        this.h = $$0;
    }

    public void a(fbi $$02, gez $$1, double $$2, double $$3, double $$4) {
        geb $$5 = this.h.s;
        $$5.dO().a(bsx.m, $$5.cK().g(100.0), $$0 -> true).forEach($$62 -> {
            Optional<aai.a> $$7 = Optional.ofNullable(this.i.get($$62.an()));
            $$7.map(aai.a::d).map($$1 -> $$5.dO().a((int)$$1)).map($$0 -> $$0.m(this.h.at().a(true))).ifPresent($$6 -> {
                gii.a($$02, $$1, $$2, $$3, $$4, $$62.dm(), $$6, b);
                exc $$7 = $$6.b(0.0, 0.01f, 0.0);
                gii.a($$02.c().a(), $$2, $$3, $$4, $$1.getBuffer(gfh.a(2.0)), $$7, 4.0f, c);
                gii.a($$02.c().a(), $$2, $$3, $$4, $$1.getBuffer(gfh.a(2.0)), $$7, 8.0f, d);
                gii.a($$02.c().a(), $$2, $$3, $$4, $$1.getBuffer(gfh.a(2.0)), $$7, 20.0f, e);
            });
            $$7.map(aai.a::e).ifPresent($$6 -> {
                gii.a($$02, $$1, $$2, $$3, $$4, $$62.dm(), $$6.b(), a);
                gim.a($$02, $$1, ewx.a(exc.a($$6)).d(-$$2, -$$3, -$$4), 1.0f, 0.0f, 0.0f, 1.0f);
            });
        });
    }

    private static void a(fbi $$0, gez $$1, double $$2, double $$3, double $$4, exc $$5, exc $$6, int $$7) {
        fbm $$8 = $$1.getBuffer(gfh.a(2.0));
        $$8.a($$0.c(), (float)($$5.c - $$2), (float)($$5.d - $$3), (float)($$5.e - $$4)).a($$7);
        $$8.a($$0.c(), (float)($$6.c - $$2), (float)($$6.d - $$3), (float)($$6.e - $$4)).a($$7);
    }

    private static void a(Matrix4f $$0, double $$1, double $$2, double $$3, fbm $$4, exc $$5, float $$6, int $$7) {
        for (int $$8 = 0; $$8 < 20; ++$$8) {
            gii.a($$8, $$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7);
        }
        gii.a(0, $$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7);
    }

    private static void a(int $$0, Matrix4f $$1, double $$2, double $$3, double $$4, fbm $$5, exc $$6, float $$7, int $$8) {
        float $$9 = (float)$$0 * 0.31415927f;
        exc $$10 = $$6.b((double)$$7 * Math.cos($$9), 0.0, (double)$$7 * Math.sin($$9));
        $$5.a($$1, (float)($$10.c - $$2), (float)($$10.d - $$3), (float)($$10.e - $$4)).a($$8);
    }

    public void a() {
        this.i.clear();
    }

    public void a(aai.a $$0) {
        this.i.put($$0.c(), $$0);
    }
}

