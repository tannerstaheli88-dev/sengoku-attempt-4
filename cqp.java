/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 */
import com.mojang.datafixers.util.Pair;
import java.util.List;
import java.util.Optional;

public class cqp
extends cpu {
    static final akr n = akr.b("item/empty_slot_lapis_lazuli");
    private final bqk o = new bra(2){

        @Override
        public void e() {
            super.e();
            cqp.this.a(this);
        }
    };
    private final cqg p;
    private final ayw q = ayw.a();
    private final cqn r = cqn.a();
    public final int[] k = new int[3];
    public final int[] l = new int[]{-1, -1, -1};
    public final int[] m = new int[]{-1, -1, -1};

    public cqp(int $$0, cmw $$1) {
        this($$0, $$1, cqg.a);
    }

    public cqp(int $$0, cmw $$1, cqg $$2) {
        super(crc.n, $$0);
        this.p = $$2;
        this.a(new crq(this, this.o, 0, 15, 47){

            @Override
            public int a() {
                return 1;
            }
        });
        this.a(new crq(this, this.o, 1, 35, 47){

            @Override
            public boolean a(cuq $$0) {
                return $$0.a(cut.oB);
            }

            @Override
            public Pair<akr, akr> b() {
                return Pair.of((Object)cqw.x, (Object)n);
            }
        });
        for (int $$3 = 0; $$3 < 3; ++$$3) {
            for (int $$4 = 0; $$4 < 9; ++$$4) {
                this.a(new crq($$1, $$4 + $$3 * 9 + 9, 8 + $$4 * 18, 84 + $$3 * 18));
            }
        }
        for (int $$5 = 0; $$5 < 9; ++$$5) {
            this.a(new crq($$1, $$5, 8 + $$5 * 18, 142));
        }
        this.a(cqn.a(this.k, 0));
        this.a(cqn.a(this.k, 1));
        this.a(cqn.a(this.k, 2));
        this.a(this.r).a($$1.l.gg());
        this.a(cqn.a(this.l, 0));
        this.a(cqn.a(this.l, 1));
        this.a(cqn.a(this.l, 2));
        this.a(cqn.a(this.m, 0));
        this.a(cqn.a(this.m, 1));
        this.a(cqn.a(this.m, 2));
    }

    @Override
    public void a(bqk $$0) {
        if ($$0 == this.o) {
            cuq $$12 = $$0.a(0);
            if ($$12.e() || !$$12.z()) {
                for (int $$22 = 0; $$22 < 3; ++$$22) {
                    this.k[$$22] = 0;
                    this.l[$$22] = -1;
                    this.m[$$22] = -1;
                }
            } else {
                this.p.a((dcw $$1, jd $$2) -> {
                    jr<jm<dac>> $$3 = $$1.H_().d(lu.aL).u();
                    int $$4 = 0;
                    for (jd $$5 : dik.c) {
                        if (!dik.a($$1, $$2, $$5)) continue;
                        ++$$4;
                    }
                    this.q.b((long)this.r.b());
                    for (int $$6 = 0; $$6 < 3; ++$$6) {
                        this.k[$$6] = dae.a(this.q, $$6, $$4, $$12);
                        this.l[$$6] = -1;
                        this.m[$$6] = -1;
                        if (this.k[$$6] >= $$6 + 1) continue;
                        this.k[$$6] = 0;
                    }
                    for (int $$7 = 0; $$7 < 3; ++$$7) {
                        List<daf> $$8;
                        if (this.k[$$7] <= 0 || ($$8 = this.a($$1.H_(), $$12, $$7, this.k[$$7])) == null || $$8.isEmpty()) continue;
                        daf $$9 = $$8.get(this.q.a($$8.size()));
                        this.l[$$7] = $$3.a($$9.a);
                        this.m[$$7] = $$9.b;
                    }
                    this.d();
                });
            }
        }
    }

    @Override
    public boolean a(cmx $$0, int $$1) {
        if ($$1 < 0 || $$1 >= this.k.length) {
            ad.b(String.valueOf($$0.ah()) + " pressed invalid button id: " + $$1);
            return false;
        }
        cuq $$2 = this.o.a(0);
        cuq $$3 = this.o.a(1);
        int $$4 = $$1 + 1;
        if (($$3.e() || $$3.H() < $$4) && !$$0.fL()) {
            return false;
        }
        if (this.k[$$1] > 0 && !$$2.e() && ($$0.cq >= $$4 && $$0.cq >= this.k[$$1] || $$0.fZ().d)) {
            this.p.a((dcw $$5, jd $$6) -> {
                cuq $$7 = $$2;
                List<daf> $$8 = this.a($$5.H_(), $$7, $$1, this.k[$$1]);
                if (!$$8.isEmpty()) {
                    $$0.a($$7, $$4);
                    if ($$7.a(cut.qP)) {
                        $$7 = $$2.a((dcv)cut.uw);
                        this.o.a(0, $$7);
                    }
                    for (daf $$9 : $$8) {
                        $$7.a($$9.a, $$9.b);
                    }
                    $$3.a($$4, (btn)$$0);
                    if ($$3.e()) {
                        this.o.a(1, cuq.l);
                    }
                    $$0.a(avz.ak);
                    if ($$0 instanceof aqv) {
                        an.j.a((aqv)$$0, $$7, $$4);
                    }
                    this.o.e();
                    this.r.a($$0.gg());
                    this.a(this.o);
                    $$5.a(null, (jd)$$6, avp.hX, avq.e, 1.0f, $$5.z.i() * 0.1f + 0.9f);
                }
            });
            return true;
        }
        return false;
    }

    private List<daf> a(ka $$0, cuq $$1, int $$2, int $$3) {
        this.q.b((long)(this.r.b() + $$2));
        Optional<jq.c<dac>> $$4 = $$0.d(lu.aL).b(awh.k);
        if ($$4.isEmpty()) {
            return List.of();
        }
        List<daf> $$5 = dae.b(this.q, $$1, $$3, $$4.get().a());
        if ($$1.a(cut.qP) && $$5.size() > 1) {
            $$5.remove(this.q.a($$5.size()));
        }
        return $$5;
    }

    public int l() {
        cuq $$0 = this.o.a(1);
        if ($$0.e()) {
            return 0;
        }
        return $$0.H();
    }

    public int m() {
        return this.r.b();
    }

    @Override
    public void a(cmx $$0) {
        super.a($$0);
        this.p.a((dcw $$1, jd $$2) -> this.a($$0, this.o));
    }

    @Override
    public boolean b(cmx $$0) {
        return cqp.a(this.p, $$0, dga.fr);
    }

    @Override
    public cuq b(cmx $$0, int $$1) {
        cuq $$2 = cuq.l;
        crq $$3 = (crq)this.i.get($$1);
        if ($$3 != null && $$3.h()) {
            cuq $$4 = $$3.g();
            $$2 = $$4.s();
            if ($$1 == 0) {
                if (!this.a($$4, 2, 38, true)) {
                    return cuq.l;
                }
            } else if ($$1 == 1) {
                if (!this.a($$4, 2, 38, true)) {
                    return cuq.l;
                }
            } else if ($$4.a(cut.oB)) {
                if (!this.a($$4, 1, 2, true)) {
                    return cuq.l;
                }
            } else if (!((crq)this.i.get(0)).h() && ((crq)this.i.get(0)).a($$4)) {
                cuq $$5 = $$4.c(1);
                $$4.h(1);
                ((crq)this.i.get(0)).e($$5);
            } else {
                return cuq.l;
            }
            if ($$4.e()) {
                $$3.e(cuq.l);
            } else {
                $$3.c();
            }
            if ($$4.H() == $$2.H()) {
                return cuq.l;
            }
            $$3.a($$0, $$4);
        }
        return $$2;
    }
}

