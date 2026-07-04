/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.Optional;

public class fpn
extends fot<cqp> {
    private static final akr[] L = new akr[]{akr.b("container/enchanting_table/level_1"), akr.b("container/enchanting_table/level_2"), akr.b("container/enchanting_table/level_3")};
    private static final akr[] M = new akr[]{akr.b("container/enchanting_table/level_1_disabled"), akr.b("container/enchanting_table/level_2_disabled"), akr.b("container/enchanting_table/level_3_disabled")};
    private static final akr N = akr.b("container/enchanting_table/enchantment_slot_disabled");
    private static final akr O = akr.b("container/enchanting_table/enchantment_slot_highlighted");
    private static final akr P = akr.b("container/enchanting_table/enchantment_slot");
    private static final akr Q = akr.b("textures/gui/container/enchanting_table.png");
    private static final akr R = akr.b("textures/entity/enchanting_table_book.png");
    private final ayw S = ayw.a();
    private fus T;
    public int E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public float K;
    private cuq U = cuq.l;

    public fpn(cqp $$0, cmw $$1, wz $$2) {
        super($$0, $$1, $$2);
    }

    @Override
    protected void aT_() {
        super.aT_();
        this.T = new fus(this.l.aP().a(fyj.r));
    }

    @Override
    public void C() {
        super.C();
        this.E();
    }

    @Override
    public boolean a(double $$0, double $$1, int $$2) {
        int $$3 = (this.m - this.c) / 2;
        int $$4 = (this.n - this.r) / 2;
        for (int $$5 = 0; $$5 < 3; ++$$5) {
            double $$6 = $$0 - (double)($$3 + 60);
            double $$7 = $$1 - (double)($$4 + 14 + 19 * $$5);
            if (!($$6 >= 0.0) || !($$7 >= 0.0) || !($$6 < 108.0) || !($$7 < 19.0) || !((cqp)this.x).a((cmx)this.l.s, $$5)) continue;
            this.l.q.a(((cqp)this.x).j, $$5);
            return true;
        }
        return super.a($$0, $$1, $$2);
    }

    @Override
    protected void a(fhz $$0, float $$1, int $$2, int $$3) {
        int $$4 = (this.m - this.c) / 2;
        int $$5 = (this.n - this.r) / 2;
        $$0.a(Q, $$4, $$5, 0, 0, this.c, this.r);
        this.d($$0, $$4, $$5, $$1);
        fpm.a().a(((cqp)this.x).m());
        int $$6 = ((cqp)this.x).l();
        for (int $$7 = 0; $$7 < 3; ++$$7) {
            int $$8 = $$4 + 60;
            int $$9 = $$8 + 20;
            int $$10 = ((cqp)this.x).k[$$7];
            if ($$10 == 0) {
                RenderSystem.enableBlend();
                $$0.a(N, $$8, $$5 + 14 + 19 * $$7, 108, 19);
                RenderSystem.disableBlend();
                continue;
            }
            String $$11 = "" + $$10;
            int $$12 = 86 - this.o.b($$11);
            xe $$13 = fpm.a().a(this.o, $$12);
            int $$14 = 6839882;
            if (!($$6 >= $$7 + 1 && this.l.s.cq >= $$10 || this.l.s.fZ().d)) {
                RenderSystem.enableBlend();
                $$0.a(N, $$8, $$5 + 14 + 19 * $$7, 108, 19);
                $$0.a(M[$$7], $$8 + 1, $$5 + 15 + 19 * $$7, 16, 16);
                RenderSystem.disableBlend();
                $$0.a(this.o, $$13, $$9, $$5 + 16 + 19 * $$7, $$12, ($$14 & 0xFEFEFE) >> 1);
                $$14 = 4226832;
            } else {
                int $$15 = $$2 - ($$4 + 60);
                int $$16 = $$3 - ($$5 + 14 + 19 * $$7);
                RenderSystem.enableBlend();
                if ($$15 >= 0 && $$16 >= 0 && $$15 < 108 && $$16 < 19) {
                    $$0.a(O, $$8, $$5 + 14 + 19 * $$7, 108, 19);
                    $$14 = 0xFFFF80;
                } else {
                    $$0.a(P, $$8, $$5 + 14 + 19 * $$7, 108, 19);
                }
                $$0.a(L[$$7], $$8 + 1, $$5 + 15 + 19 * $$7, 16, 16);
                RenderSystem.disableBlend();
                $$0.a(this.o, $$13, $$9, $$5 + 16 + 19 * $$7, $$12, $$14);
                $$14 = 8453920;
            }
            $$0.b(this.o, $$11, $$9 + 86 - this.o.b($$11), $$5 + 16 + 19 * $$7 + 7, $$14);
        }
    }

    private void d(fhz $$0, int $$1, int $$2, float $$3) {
        float $$4 = ayo.i($$3, this.K, this.J);
        float $$5 = ayo.i($$3, this.G, this.F);
        faf.e();
        $$0.c().a();
        $$0.c().a((float)$$1 + 33.0f, (float)$$2 + 31.0f, 100.0f);
        float $$6 = 40.0f;
        $$0.c().b(-40.0f, 40.0f, 40.0f);
        $$0.c().a(a.b.rotationDegrees(25.0f));
        $$0.c().a((1.0f - $$4) * 0.2f, (1.0f - $$4) * 0.1f, (1.0f - $$4) * 0.25f);
        float $$7 = -(1.0f - $$4) * 90.0f - 90.0f;
        $$0.c().a(a.d.rotationDegrees($$7));
        $$0.c().a(a.b.rotationDegrees(180.0f));
        float $$8 = ayo.a(ayo.h($$5 + 0.25f) * 1.6f - 0.3f, 0.0f, 1.0f);
        float $$9 = ayo.a(ayo.h($$5 + 0.75f) * 1.6f - 0.3f, 0.0f, 1.0f);
        this.T.a(0.0f, $$8, $$9, $$4);
        fbm $$10 = $$0.d().getBuffer(this.T.a(R));
        this.T.a($$0.c(), $$10, 0xF000F0, gqc.d);
        $$0.e();
        $$0.c().b();
        faf.d();
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        this.a($$0, $$1, $$2);
        boolean $$4 = this.l.s.fZ().d;
        int $$5 = ((cqp)this.x).l();
        for (int $$6 = 0; $$6 < 3; ++$$6) {
            int $$7 = ((cqp)this.x).k[$$6];
            Optional<jm.c<dac>> $$8 = this.l.r.H_().d(lu.aL).c(((cqp)this.x).l[$$6]);
            if ($$8.isEmpty()) continue;
            int $$9 = ((cqp)this.x).m[$$6];
            int $$10 = $$6 + 1;
            if (!this.a(60, 14 + 19 * $$6, 108, 17, $$1, $$2) || $$7 <= 0 || $$9 < 0 || $$8 == null) continue;
            ArrayList $$11 = Lists.newArrayList();
            $$11.add(wz.a("container.enchant.clue", dac.a((jm<dac>)$$8.get(), $$9)).a(n.p));
            if (!$$4) {
                $$11.add(wy.a);
                if (this.l.s.cq < $$7) {
                    $$11.add(wz.a("container.enchant.level.requirement", ((cqp)this.x).k[$$6]).a(n.m));
                } else {
                    xn $$15;
                    xn $$13;
                    if ($$10 == 1) {
                        xn $$12 = wz.c("container.enchant.lapis.one");
                    } else {
                        $$13 = wz.a("container.enchant.lapis.many", $$10);
                    }
                    $$11.add($$13.a($$5 >= $$10 ? n.h : n.m));
                    if ($$10 == 1) {
                        xn $$14 = wz.c("container.enchant.level.one");
                    } else {
                        $$15 = wz.a("container.enchant.level.many", $$10);
                    }
                    $$11.add($$15.a(n.h));
                }
            }
            $$0.a(this.o, $$11, $$1, $$2);
            break;
        }
    }

    public void E() {
        cuq $$0 = ((cqp)this.x).b(0).g();
        if (!cuq.a($$0, this.U)) {
            this.U = $$0;
            do {
                this.H += (float)(this.S.a(4) - this.S.a(4));
            } while (this.F <= this.H + 1.0f && this.F >= this.H - 1.0f);
        }
        ++this.E;
        this.G = this.F;
        this.K = this.J;
        boolean $$1 = false;
        for (int $$2 = 0; $$2 < 3; ++$$2) {
            if (((cqp)this.x).k[$$2] == 0) continue;
            $$1 = true;
        }
        this.J = $$1 ? (this.J += 0.2f) : (this.J -= 0.2f);
        this.J = ayo.a(this.J, 0.0f, 1.0f);
        float $$3 = (this.H - this.F) * 0.4f;
        float $$4 = 0.2f;
        $$3 = ayo.a($$3, -0.2f, 0.2f);
        this.I += ($$3 - this.I) * 0.9f;
        this.F += this.I;
    }
}

