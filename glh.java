/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;

public class glh
implements auf {
    public static final akr a = akr.b("textures/misc/enchanted_glint_entity.png");
    public static final akr b = akr.b("textures/misc/enchanted_glint_item.png");
    private static final Set<cul> k = Sets.newHashSet((Object[])new cul[]{cut.a});
    public static final int c = 8;
    public static final int d = 8;
    public static final int e = 200;
    public static final float f = 0.5f;
    public static final float g = 0.75f;
    public static final float h = 0.0078125f;
    private static final gsu l = gsu.a(akr.b("trident"));
    public static final gsu i = gsu.a(akr.b("trident_in_hand"));
    private static final gsu m = gsu.a(akr.b("spyglass"));
    public static final gsu j = gsu.a(akr.b("spyglass_in_hand"));
    private final fgo n;
    private final gew o;
    private final gqm p;
    private final fhu q;
    private final gem r;

    public glh(fgo $$0, gqm $$1, gst $$2, fhu $$3, gem $$4) {
        this.n = $$0;
        this.p = $$1;
        this.o = new gew($$2);
        this.r = $$4;
        for (cul $$5 : lt.g) {
            if (k.contains($$5)) continue;
            this.o.a($$5, gsu.a(lt.g.b($$5)));
        }
        this.q = $$3;
    }

    public gew a() {
        return this.o;
    }

    private void a(gsm $$0, cuq $$1, int $$2, int $$3, fbi $$4, fbm $$5) {
        ayw $$6 = ayw.a();
        long $$7 = 42L;
        for (ji $$8 : ji.values()) {
            $$6.b(42L);
            this.a($$4, $$5, $$0.a(null, $$8, $$6), $$1, $$2, $$3);
        }
        $$6.b(42L);
        this.a($$4, $$5, $$0.a(null, null, $$6), $$1, $$2, $$3);
    }

    public void a(cuq $$0, cun $$1, boolean $$2, fbi $$3, gez $$4, int $$5, int $$6, gsm $$7) {
        boolean $$8;
        if ($$0.e()) {
            return;
        }
        $$3.a();
        boolean bl2 = $$8 = $$1 == cun.g || $$1 == cun.h || $$1 == cun.i;
        if ($$8) {
            if ($$0.a(cut.vS)) {
                $$7 = this.o.a().a(l);
            } else if ($$0.a(cut.qX)) {
                $$7 = this.o.a().a(m);
            }
        }
        $$7.f().a($$1).a($$2, $$3);
        $$3.a(-0.5f, -0.5f, -0.5f);
        if ($$7.d() || $$0.a(cut.vS) && !$$8) {
            this.r.a($$0, $$1, $$3, $$4, $$5, $$6);
        } else {
            fbm $$17;
            boolean $$12;
            cul cul2;
            if ($$1 != cun.g && !$$1.b() && (cul2 = $$0.g()) instanceof cso) {
                cso $$9 = (cso)cul2;
                dfy $$10 = $$9.d();
                boolean $$11 = !($$10 instanceof djo) && !($$10 instanceof dns);
            } else {
                $$12 = true;
            }
            gfh $$13 = geu.a($$0, $$12);
            if (glh.a($$0) && $$0.x()) {
                fbi.a $$14 = $$3.c().c();
                if ($$1 == cun.g) {
                    f.a($$14.a(), 0.5f);
                } else if ($$1.b()) {
                    f.a($$14.a(), 0.75f);
                }
                fbm $$15 = glh.a($$4, $$13, $$14);
            } else if ($$12) {
                fbm $$16 = glh.b($$4, $$13, true, $$0.x());
            } else {
                $$17 = glh.a($$4, $$13, true, $$0.x());
            }
            this.a($$7, $$0, $$5, $$6, $$3, $$17);
        }
        $$3.b();
    }

    private static boolean a(cuq $$0) {
        return $$0.a(awn.bc) || $$0.a(cut.qW);
    }

    public static fbm a(gez $$0, gfh $$1, boolean $$2) {
        if ($$2) {
            return fbp.a($$0.getBuffer(gfh.j()), $$0.getBuffer($$1));
        }
        return $$0.getBuffer($$1);
    }

    public static fbm a(gez $$0, gfh $$1, fbi.a $$2) {
        return fbp.a((fbm)new fbj($$0.getBuffer(gfh.l()), $$2, 0.0078125f), $$0.getBuffer($$1));
    }

    public static fbm a(gez $$0, gfh $$1, boolean $$2, boolean $$3) {
        if ($$3) {
            if (fgo.O() && $$1 == gfo.j()) {
                return fbp.a($$0.getBuffer(gfh.k()), $$0.getBuffer($$1));
            }
            return fbp.a($$0.getBuffer($$2 ? gfh.l() : gfh.m()), $$0.getBuffer($$1));
        }
        return $$0.getBuffer($$1);
    }

    public static fbm b(gez $$0, gfh $$1, boolean $$2, boolean $$3) {
        if ($$3) {
            return fbp.a($$0.getBuffer($$2 ? gfh.l() : gfh.n()), $$0.getBuffer($$1));
        }
        return $$0.getBuffer($$1);
    }

    private void a(fbi $$0, fbm $$1, List<gfw> $$2, cuq $$3, int $$4, int $$5) {
        boolean $$6 = !$$3.e();
        fbi.a $$7 = $$0.c();
        for (gfw $$8 : $$2) {
            int $$9 = -1;
            if ($$6 && $$8.c()) {
                $$9 = this.q.a($$3, $$8.d());
            }
            float $$10 = (float)axy.b.a($$9) / 255.0f;
            float $$11 = (float)axy.b.b($$9) / 255.0f;
            float $$12 = (float)axy.b.c($$9) / 255.0f;
            float $$13 = (float)axy.b.d($$9) / 255.0f;
            $$1.a($$7, $$8, $$11, $$12, $$13, $$10, $$4, $$5);
        }
    }

    public gsm a(cuq $$0, @Nullable dcw $$1, @Nullable btn $$2, int $$3) {
        gsm $$6;
        if ($$0.a(cut.vS)) {
            gsm $$4 = this.o.a().a(i);
        } else if ($$0.a(cut.qX)) {
            gsm $$5 = this.o.a().a(j);
        } else {
            $$6 = this.o.a($$0);
        }
        fzf $$7 = $$1 instanceof fzf ? (fzf)$$1 : null;
        gsm $$8 = $$6.g().a($$6, $$0, $$7, $$2, $$3);
        return $$8 == null ? this.o.a().a() : $$8;
    }

    public void a(cuq $$0, cun $$1, int $$2, int $$3, fbi $$4, gez $$5, @Nullable dcw $$6, int $$7) {
        this.a(null, $$0, $$1, false, $$4, $$5, $$6, $$2, $$3, $$7);
    }

    public void a(@Nullable btn $$0, cuq $$1, cun $$2, boolean $$3, fbi $$4, gez $$5, @Nullable dcw $$6, int $$7, int $$8, int $$9) {
        if ($$1.e()) {
            return;
        }
        gsm $$10 = this.a($$1, $$6, $$0, $$9);
        this.a($$1, $$2, $$3, $$4, $$5, $$7, $$8, $$10);
    }

    @Override
    public void a(aue $$0) {
        this.o.b();
    }
}

