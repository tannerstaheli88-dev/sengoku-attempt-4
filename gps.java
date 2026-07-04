/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Maps;
import java.util.Map;
import javax.annotation.Nullable;

public class gps {
    private static final Map<akr, gpt> a = Maps.newHashMap();
    private static final akr b = akr.b("damaged");
    private static final akr c = akr.b("damage");
    private static final gpq d = ($$0, $$1, $$2, $$3) -> $$0.m() ? 1.0f : 0.0f;
    private static final gpq e = ($$0, $$1, $$2, $$3) -> ayo.a((float)$$0.n() / (float)$$0.o(), 0.0f, 1.0f);
    private static final Map<cul, Map<akr, gpt>> f = Maps.newHashMap();

    private static gpq a(akr $$0, gpq $$1) {
        a.put($$0, $$1);
        return $$1;
    }

    private static void a(gpt $$0) {
        a.put(akr.b("custom_model_data"), $$0);
    }

    private static void a(cul $$02, akr $$1, gpq $$2) {
        f.computeIfAbsent($$02, $$0 -> Maps.newHashMap()).put($$1, $$2);
    }

    @Nullable
    public static gpt a(cuq $$0, akr $$1) {
        gpt $$2;
        if ($$0.o() > 0) {
            if (c.equals($$1)) {
                return e;
            }
            if (b.equals($$1)) {
                return d;
            }
        }
        if (($$2 = a.get($$1)) != null) {
            return $$2;
        }
        Map<akr, gpt> $$3 = f.get($$0.g());
        if ($$3 == null) {
            return null;
        }
        return $$3.get($$1);
    }

    static {
        gps.a(akr.b("lefthanded"), (cuq $$0, fzf $$1, btn $$2, int $$3) -> $$2 == null || $$2.fq() == btg.b ? 0.0f : 1.0f);
        gps.a(akr.b("cooldown"), (cuq $$0, fzf $$1, btn $$2, int $$3) -> $$2 instanceof cmx ? ((cmx)$$2).gt().a($$0.g(), 0.0f) : 0.0f);
        gpq $$02 = ($$0, $$1, $$2, $$3) -> {
            cwx $$4 = $$0.a(kq.K);
            if ($$4 != null) {
                return $$4.b().a().c();
            }
            return Float.NEGATIVE_INFINITY;
        };
        gps.a(np.a, $$02);
        gps.a((cuq $$0, fzf $$1, btn $$2, int $$3) -> $$0.a(kq.o, cxi.a).a());
        gps.a(cut.ov, akr.b("pull"), (cuq $$0, fzf $$1, btn $$2, int $$3) -> {
            if ($$2 == null) {
                return 0.0f;
            }
            if ($$2.ft() != $$0) {
                return 0.0f;
            }
            return (float)($$0.a($$2) - $$2.fu()) / 20.0f;
        });
        gps.a(cut.xu, akr.b("brushing"), (cuq $$0, fzf $$1, btn $$2, int $$3) -> {
            if ($$2 == null || $$2.ft() != $$0) {
                return 0.0f;
            }
            return (float)($$2.fu() % 10) / 10.0f;
        });
        gps.a(cut.ov, akr.b("pulling"), (cuq $$0, fzf $$1, btn $$2, int $$3) -> $$2 != null && $$2.fr() && $$2.ft() == $$0 ? 1.0f : 0.0f);
        gps.a(cut.qU, akr.b("filled"), (cuq $$0, fzf $$1, btn $$2, int $$3) -> csw.c($$0));
        gps.a(cut.qW, akr.b("time"), new gpq(){
            private double a;
            private double b;
            private long c;

            @Override
            public float unclampedCall(cuq $$0, @Nullable fzf $$1, @Nullable btn $$2, int $$3) {
                double $$6;
                bsr $$4;
                bsr bsr2 = $$4 = $$2 != null ? $$2 : $$0.E();
                if ($$4 == null) {
                    return 0.0f;
                }
                if ($$1 == null && $$4.dO() instanceof fzf) {
                    $$1 = (fzf)$$4.dO();
                }
                if ($$1 == null) {
                    return 0.0f;
                }
                if ($$1.D_().j()) {
                    double $$5 = $$1.f(1.0f);
                } else {
                    $$6 = Math.random();
                }
                $$6 = this.a($$1, $$6);
                return (float)$$6;
            }

            private double a(dcw $$0, double $$1) {
                if ($$0.Z() != this.c) {
                    this.c = $$0.Z();
                    double $$2 = $$1 - this.a;
                    $$2 = ayo.c($$2 + 0.5, 1.0) - 0.5;
                    this.b += $$2 * 0.1;
                    this.b *= 0.9;
                    this.a = ayo.c(this.a + this.b, 1.0);
                }
                return this.a;
            }
        });
        gps.a(cut.qS, akr.b("angle"), new gpr(($$0, $$1, $$2) -> {
            cxq $$3 = $$1.a(kq.T);
            if ($$3 != null) {
                return $$3.a().orElse(null);
            }
            return csy.a($$0);
        }));
        gps.a(cut.qT, akr.b("angle"), new gpr(($$0, $$1, $$2) -> {
            if ($$2 instanceof cmx) {
                cmx $$3 = (cmx)$$2;
                return $$3.gx().orElse(null);
            }
            return null;
        }));
        gps.a(cut.vW, akr.b("pull"), (cuq $$0, fzf $$1, btn $$2, int $$3) -> {
            if ($$2 == null) {
                return 0.0f;
            }
            if (ctc.i($$0)) {
                return 0.0f;
            }
            return (float)($$0.a($$2) - $$2.fu()) / (float)ctc.b($$0, $$2);
        });
        gps.a(cut.vW, akr.b("pulling"), (cuq $$0, fzf $$1, btn $$2, int $$3) -> $$2 != null && $$2.fr() && $$2.ft() == $$0 && !ctc.i($$0) ? 1.0f : 0.0f);
        gps.a(cut.vW, akr.b("charged"), (cuq $$0, fzf $$1, btn $$2, int $$3) -> ctc.i($$0) ? 1.0f : 0.0f);
        gps.a(cut.vW, akr.b("firework"), (cuq $$0, fzf $$1, btn $$2, int $$3) -> {
            cxg $$4 = $$0.a(kq.E);
            return $$4 != null && $$4.a(cut.uu) ? 1.0f : 0.0f;
        });
        gps.a(cut.nT, akr.b("broken"), (cuq $$0, fzf $$1, btn $$2, int $$3) -> ctm.i($$0) ? 0.0f : 1.0f);
        gps.a(cut.qV, akr.b("cast"), (cuq $$0, fzf $$1, btn $$2, int $$3) -> {
            boolean $$5;
            if ($$2 == null) {
                return 0.0f;
            }
            boolean $$4 = $$2.eT() == $$0;
            boolean bl2 = $$5 = $$2.eU() == $$0;
            if ($$2.eT().g() instanceof ctx) {
                $$5 = false;
            }
            return ($$4 || $$5) && $$2 instanceof cmx && ((cmx)$$2).cv != null ? 1.0f : 0.0f;
        });
        gps.a(cut.vs, akr.b("blocking"), (cuq $$0, fzf $$1, btn $$2, int $$3) -> $$2 != null && $$2.fr() && $$2.ft() == $$0 ? 1.0f : 0.0f);
        gps.a(cut.vS, akr.b("throwing"), (cuq $$0, fzf $$1, btn $$2, int $$3) -> $$2 != null && $$2.fr() && $$2.ft() == $$0 ? 1.0f : 0.0f);
        gps.a(cut.hC, akr.b("level"), (cuq $$0, fzf $$1, btn $$2, int $$3) -> {
            cxd $$4 = $$0.a(kq.ac, cxd.a);
            Integer $$5 = $$4.a(dkm.c);
            if ($$5 != null) {
                return (float)$$5.intValue() / 16.0f;
            }
            return 1.0f;
        });
        gps.a(cut.wh, akr.b("tooting"), (cuq $$0, fzf $$1, btn $$2, int $$3) -> $$2 != null && $$2.fr() && $$2.ft() == $$0 ? 1.0f : 0.0f);
    }
}

