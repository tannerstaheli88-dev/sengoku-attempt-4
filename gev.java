/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.google.common.base.MoreObjects
 *  org.joml.Matrix4f
 */
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.MoreObjects;
import org.joml.Matrix4f;

public class gev {
    private static final gfh a = gfh.t(akr.b("textures/map/map_background.png"));
    private static final gfh b = gfh.t(akr.b("textures/map/map_background_checkerboard.png"));
    private static final float c = -0.4f;
    private static final float d = 0.2f;
    private static final float e = -0.2f;
    private static final float f = -0.6f;
    private static final float g = 0.56f;
    private static final float h = -0.52f;
    private static final float i = -0.72f;
    private static final float j = 45.0f;
    private static final float k = -80.0f;
    private static final float l = -20.0f;
    private static final float m = -20.0f;
    private static final float n = 10.0f;
    private static final float o = 90.0f;
    private static final float p = 30.0f;
    private static final float q = 0.6f;
    private static final float r = -0.5f;
    private static final float s = 0.0f;
    private static final double t = 27.0;
    private static final float u = 0.8f;
    private static final float v = 0.1f;
    private static final float w = -0.3f;
    private static final float x = 0.4f;
    private static final float y = -0.4f;
    private static final float z = 70.0f;
    private static final float A = -20.0f;
    private static final float B = -0.6f;
    private static final float C = 0.8f;
    private static final float D = 0.8f;
    private static final float E = -0.75f;
    private static final float F = -0.9f;
    private static final float G = 45.0f;
    private static final float H = -1.0f;
    private static final float I = 3.6f;
    private static final float J = 3.5f;
    private static final float K = 5.6f;
    private static final int L = 200;
    private static final int M = -135;
    private static final int N = 120;
    private static final float O = -0.4f;
    private static final float P = -0.2f;
    private static final float Q = 0.0f;
    private static final float R = 0.04f;
    private static final float S = -0.72f;
    private static final float T = -1.2f;
    private static final float U = -0.5f;
    private static final float V = 45.0f;
    private static final float W = -85.0f;
    private static final float X = 45.0f;
    private static final float Y = 92.0f;
    private static final float Z = -41.0f;
    private static final float aa = 0.3f;
    private static final float ab = -1.1f;
    private static final float ac = 0.45f;
    private static final float ad = 20.0f;
    private static final float ae = 0.38f;
    private static final float af = -0.5f;
    private static final float ag = -0.5f;
    private static final float ah = 0.0f;
    private static final float ai = 0.0078125f;
    private static final int aj = 7;
    private static final int ak = 128;
    private static final int al = 128;
    private static final float am = 0.0f;
    private static final float an = 0.0f;
    private static final float ao = 0.04f;
    private static final float ap = 0.0f;
    private static final float aq = 0.004f;
    private static final float ar = 0.0f;
    private static final float as = 0.2f;
    private static final float at = 0.1f;
    private final fgo au;
    private cuq av = cuq.l;
    private cuq aw = cuq.l;
    private float ax;
    private float ay;
    private float az;
    private float aA;
    private final gkh aB;
    private final glh aC;

    public gev(fgo $$0, gkh $$1, glh $$2) {
        this.au = $$0;
        this.aB = $$1;
        this.aC = $$2;
    }

    public void a(btn $$0, cuq $$1, cun $$2, boolean $$3, fbi $$4, gez $$5, int $$6) {
        if ($$1.e()) {
            return;
        }
        this.aC.a($$0, $$1, $$2, $$3, $$4, $$5, $$0.dO(), $$6, gqc.d, $$0.an() + $$2.ordinal());
    }

    private float a(float $$0) {
        float $$1 = 1.0f - $$0 / 45.0f + 0.1f;
        $$1 = ayo.a($$1, 0.0f, 1.0f);
        $$1 = -ayo.b($$1 * (float)Math.PI) * 0.5f + 0.5f;
        return $$1;
    }

    private void a(fbi $$0, gez $$1, int $$2, btg $$3) {
        gpo $$4 = (gpo)this.aB.a(this.au.s);
        $$0.a();
        float $$5 = $$3 == btg.b ? 1.0f : -1.0f;
        $$0.a(a.d.rotationDegrees(92.0f));
        $$0.a(a.b.rotationDegrees(45.0f));
        $$0.a(a.f.rotationDegrees($$5 * -41.0f));
        $$0.a($$5 * 0.3f, -1.1f, 0.45f);
        if ($$3 == btg.b) {
            $$4.a($$0, $$1, $$2, this.au.s);
        } else {
            $$4.b($$0, $$1, $$2, this.au.s);
        }
        $$0.b();
    }

    private void a(fbi $$0, gez $$1, int $$2, float $$3, btg $$4, float $$5, cuq $$6) {
        float $$7 = $$4 == btg.b ? 1.0f : -1.0f;
        $$0.a($$7 * 0.125f, -0.125f, 0.0f);
        if (!this.au.s.ci()) {
            $$0.a();
            $$0.a(a.f.rotationDegrees($$7 * 10.0f));
            this.a($$0, $$1, $$2, $$3, $$5, $$4);
            $$0.b();
        }
        $$0.a();
        $$0.a($$7 * 0.51f, -0.08f + $$3 * -1.2f, -0.75f);
        float $$8 = ayo.c($$5);
        float $$9 = ayo.a($$8 * (float)Math.PI);
        float $$10 = -0.5f * $$9;
        float $$11 = 0.4f * ayo.a($$8 * ((float)Math.PI * 2));
        float $$12 = -0.3f * ayo.a($$5 * (float)Math.PI);
        $$0.a($$7 * $$10, $$11 - 0.3f * $$9, $$12);
        $$0.a(a.b.rotationDegrees($$9 * -45.0f));
        $$0.a(a.d.rotationDegrees($$7 * $$9 * -30.0f));
        this.a($$0, $$1, $$2, $$6);
        $$0.b();
    }

    private void a(fbi $$0, gez $$1, int $$2, float $$3, float $$4, float $$5) {
        float $$6 = ayo.c($$5);
        float $$7 = -0.2f * ayo.a($$5 * (float)Math.PI);
        float $$8 = -0.4f * ayo.a($$6 * (float)Math.PI);
        $$0.a(0.0f, -$$7 / 2.0f, $$8);
        float $$9 = this.a($$3);
        $$0.a(0.0f, 0.04f + $$4 * -1.2f + $$9 * -0.5f, -0.72f);
        $$0.a(a.b.rotationDegrees($$9 * -85.0f));
        if (!this.au.s.ci()) {
            $$0.a();
            $$0.a(a.d.rotationDegrees(90.0f));
            this.a($$0, $$1, $$2, btg.b);
            this.a($$0, $$1, $$2, btg.a);
            $$0.b();
        }
        float $$10 = ayo.a($$6 * (float)Math.PI);
        $$0.a(a.b.rotationDegrees($$10 * 20.0f));
        $$0.b(2.0f, 2.0f, 2.0f);
        this.a($$0, $$1, $$2, this.av);
    }

    private void a(fbi $$0, gez $$1, int $$2, cuq $$3) {
        $$0.a(a.d.rotationDegrees(180.0f));
        $$0.a(a.f.rotationDegrees(180.0f));
        $$0.b(0.38f, 0.38f, 0.38f);
        $$0.a(-0.5f, -0.5f, 0.0f);
        $$0.b(0.0078125f, 0.0078125f, 0.0078125f);
        eqr $$4 = $$3.a(kq.B);
        eqt $$5 = cvc.a($$4, this.au.r);
        fbm $$6 = $$1.getBuffer($$5 == null ? a : b);
        Matrix4f $$7 = $$0.c().a();
        $$6.a($$7, -7.0f, 135.0f, 0.0f).a(-1).a(0.0f, 1.0f).c($$2);
        $$6.a($$7, 135.0f, 135.0f, 0.0f).a(-1).a(1.0f, 1.0f).c($$2);
        $$6.a($$7, 135.0f, -7.0f, 0.0f).a(-1).a(1.0f, 0.0f).c($$2);
        $$6.a($$7, -7.0f, -7.0f, 0.0f).a(-1).a(0.0f, 0.0f).c($$2);
        if ($$5 != null) {
            this.au.j.i().a($$0, $$1, $$4, $$5, false, $$2);
        }
    }

    private void a(fbi $$0, gez $$1, int $$2, float $$3, float $$4, btg $$5) {
        boolean $$6 = $$5 != btg.a;
        float $$7 = $$6 ? 1.0f : -1.0f;
        float $$8 = ayo.c($$4);
        float $$9 = -0.3f * ayo.a($$8 * (float)Math.PI);
        float $$10 = 0.4f * ayo.a($$8 * ((float)Math.PI * 2));
        float $$11 = -0.4f * ayo.a($$4 * (float)Math.PI);
        $$0.a($$7 * ($$9 + 0.64000005f), $$10 + -0.6f + $$3 * -0.6f, $$11 + -0.71999997f);
        $$0.a(a.d.rotationDegrees($$7 * 45.0f));
        float $$12 = ayo.a($$4 * $$4 * (float)Math.PI);
        float $$13 = ayo.a($$8 * (float)Math.PI);
        $$0.a(a.d.rotationDegrees($$7 * $$13 * 70.0f));
        $$0.a(a.f.rotationDegrees($$7 * $$12 * -20.0f));
        geb $$14 = this.au.s;
        $$0.a($$7 * -1.0f, 3.6f, 3.5f);
        $$0.a(a.f.rotationDegrees($$7 * 120.0f));
        $$0.a(a.b.rotationDegrees(200.0f));
        $$0.a(a.d.rotationDegrees($$7 * -135.0f));
        $$0.a($$7 * 5.6f, 0.0f, 0.0f);
        gpo $$15 = (gpo)this.aB.a($$14);
        if ($$6) {
            $$15.a($$0, $$1, $$2, $$14);
        } else {
            $$15.b($$0, $$1, $$2, $$14);
        }
    }

    private void a(fbi $$0, float $$1, btg $$2, cuq $$3, cmx $$4) {
        float $$5 = (float)$$4.fu() - $$1 + 1.0f;
        float $$6 = $$5 / (float)$$3.a($$4);
        if ($$6 < 0.8f) {
            float $$7 = ayo.e(ayo.b($$5 / 4.0f * (float)Math.PI) * 0.1f);
            $$0.a(0.0f, $$7, 0.0f);
        }
        float $$8 = 1.0f - (float)Math.pow($$6, 27.0);
        int $$9 = $$2 == btg.b ? 1 : -1;
        $$0.a($$8 * 0.6f * (float)$$9, $$8 * -0.5f, $$8 * 0.0f);
        $$0.a(a.d.rotationDegrees((float)$$9 * $$8 * 90.0f));
        $$0.a(a.b.rotationDegrees($$8 * 10.0f));
        $$0.a(a.f.rotationDegrees((float)$$9 * $$8 * 30.0f));
    }

    private void a(fbi $$0, float $$1, btg $$2, cuq $$3, cmx $$4, float $$5) {
        this.b($$0, $$2, $$5);
        float $$6 = $$4.fu() % 10;
        float $$7 = $$6 - $$1 + 1.0f;
        float $$8 = 1.0f - $$7 / 10.0f;
        float $$9 = -90.0f;
        float $$10 = 60.0f;
        float $$11 = 150.0f;
        float $$12 = -15.0f;
        int $$13 = 2;
        float $$14 = -15.0f + 75.0f * ayo.b($$8 * 2.0f * (float)Math.PI);
        if ($$2 != btg.b) {
            $$0.a(0.1, 0.83, 0.35);
            $$0.a(a.b.rotationDegrees(-80.0f));
            $$0.a(a.d.rotationDegrees(-90.0f));
            $$0.a(a.b.rotationDegrees($$14));
            $$0.a(-0.3, 0.22, 0.35);
        } else {
            $$0.a(-0.25, 0.22, 0.35);
            $$0.a(a.b.rotationDegrees(-80.0f));
            $$0.a(a.d.rotationDegrees(90.0f));
            $$0.a(a.f.rotationDegrees(0.0f));
            $$0.a(a.b.rotationDegrees($$14));
        }
    }

    private void a(fbi $$0, btg $$1, float $$2) {
        int $$3 = $$1 == btg.b ? 1 : -1;
        float $$4 = ayo.a($$2 * $$2 * (float)Math.PI);
        $$0.a(a.d.rotationDegrees((float)$$3 * (45.0f + $$4 * -20.0f)));
        float $$5 = ayo.a(ayo.c($$2) * (float)Math.PI);
        $$0.a(a.f.rotationDegrees((float)$$3 * $$5 * -20.0f));
        $$0.a(a.b.rotationDegrees($$5 * -80.0f));
        $$0.a(a.d.rotationDegrees((float)$$3 * -45.0f));
    }

    private void b(fbi $$0, btg $$1, float $$2) {
        int $$3 = $$1 == btg.b ? 1 : -1;
        $$0.a((float)$$3 * 0.56f, -0.52f + $$2 * -0.6f, -0.72f);
    }

    public void a(float $$0, fbi $$1, gez.a $$2, geb $$3, int $$4) {
        float $$5 = $$3.B($$0);
        bqq $$6 = (bqq)((Object)MoreObjects.firstNonNull((Object)((Object)$$3.aK), (Object)((Object)bqq.a)));
        float $$7 = ayo.i($$0, $$3.P, $$3.dG());
        a $$8 = gev.a($$3);
        float $$9 = ayo.i($$0, $$3.cG, $$3.cE);
        float $$10 = ayo.i($$0, $$3.cF, $$3.cD);
        $$1.a(a.b.rotationDegrees(($$3.h($$0) - $$9) * 0.1f));
        $$1.a(a.d.rotationDegrees(($$3.i($$0) - $$10) * 0.1f));
        if ($$8.d) {
            float $$11 = $$6 == bqq.a ? $$5 : 0.0f;
            float $$12 = 1.0f - ayo.i($$0, this.ay, this.ax);
            this.a($$3, $$0, $$7, bqq.a, $$11, this.av, $$12, $$1, $$2, $$4);
        }
        if ($$8.e) {
            float $$13 = $$6 == bqq.b ? $$5 : 0.0f;
            float $$14 = 1.0f - ayo.i($$0, this.aA, this.az);
            this.a($$3, $$0, $$7, bqq.b, $$13, this.aw, $$14, $$1, $$2, $$4);
        }
        $$2.b();
    }

    @VisibleForTesting
    static a a(geb $$0) {
        boolean $$4;
        cuq $$1 = $$0.eT();
        cuq $$2 = $$0.eU();
        boolean $$3 = $$1.a(cut.ov) || $$2.a(cut.ov);
        boolean bl2 = $$4 = $$1.a(cut.vW) || $$2.a(cut.vW);
        if (!$$3 && !$$4) {
            return gev$a.a;
        }
        if ($$0.fr()) {
            return gev.b($$0);
        }
        if (gev.a($$1)) {
            return gev$a.b;
        }
        return gev$a.a;
    }

    private static a b(geb $$0) {
        cuq $$1 = $$0.ft();
        bqq $$2 = $$0.fs();
        if ($$1.a(cut.ov) || $$1.a(cut.vW)) {
            return gev$a.a($$2);
        }
        return $$2 == bqq.a && gev.a($$0.eU()) ? gev$a.b : gev$a.a;
    }

    private static boolean a(cuq $$0) {
        return $$0.a(cut.vW) && ctc.i($$0);
    }

    private void a(gdy $$0, float $$1, float $$2, bqq $$3, float $$4, cuq $$5, float $$6, fbi $$7, gez $$8, int $$9) {
        if ($$0.gw()) {
            return;
        }
        boolean $$10 = $$3 == bqq.a;
        btg $$11 = $$10 ? $$0.fq() : $$0.fq().e();
        $$7.a();
        if ($$5.e()) {
            if ($$10 && !$$0.ci()) {
                this.a($$7, $$8, $$9, $$6, $$4, $$11);
            }
        } else if ($$5.a(cut.rU)) {
            if ($$10 && this.aw.e()) {
                this.a($$7, $$8, $$9, $$2, $$6, $$4);
            } else {
                this.a($$7, $$8, $$9, $$6, $$11, $$4, $$5);
            }
        } else if ($$5.a(cut.vW)) {
            int $$14;
            boolean $$12 = ctc.i($$5);
            boolean $$13 = $$11 == btg.b;
            int n2 = $$14 = $$13 ? 1 : -1;
            if ($$0.fr() && $$0.fu() > 0 && $$0.fs() == $$3) {
                this.b($$7, $$11, $$6);
                $$7.a((float)$$14 * -0.4785682f, -0.094387f, 0.05731531f);
                $$7.a(a.b.rotationDegrees(-11.935f));
                $$7.a(a.d.rotationDegrees((float)$$14 * 65.3f));
                $$7.a(a.f.rotationDegrees((float)$$14 * -9.785f));
                float $$15 = (float)$$5.a($$0) - ((float)$$0.fu() - $$1 + 1.0f);
                float $$16 = $$15 / (float)ctc.b($$5, $$0);
                if ($$16 > 1.0f) {
                    $$16 = 1.0f;
                }
                if ($$16 > 0.1f) {
                    float $$17 = ayo.a(($$15 - 0.1f) * 1.3f);
                    float $$18 = $$16 - 0.1f;
                    float $$19 = $$17 * $$18;
                    $$7.a($$19 * 0.0f, $$19 * 0.004f, $$19 * 0.0f);
                }
                $$7.a($$16 * 0.0f, $$16 * 0.0f, $$16 * 0.04f);
                $$7.b(1.0f, 1.0f, 1.0f + $$16 * 0.2f);
                $$7.a(a.c.rotationDegrees((float)$$14 * 45.0f));
            } else {
                float $$20 = -0.4f * ayo.a(ayo.c($$4) * (float)Math.PI);
                float $$21 = 0.2f * ayo.a(ayo.c($$4) * ((float)Math.PI * 2));
                float $$22 = -0.2f * ayo.a($$4 * (float)Math.PI);
                $$7.a((float)$$14 * $$20, $$21, $$22);
                this.b($$7, $$11, $$6);
                this.a($$7, $$11, $$4);
                if ($$12 && $$4 < 0.001f && $$10) {
                    $$7.a((float)$$14 * -0.641864f, 0.0f, 0.0f);
                    $$7.a(a.d.rotationDegrees((float)$$14 * 10.0f));
                }
            }
            this.a($$0, $$5, $$13 ? cun.e : cun.d, !$$13, $$7, $$8, $$9);
        } else {
            boolean $$23;
            boolean bl2 = $$23 = $$11 == btg.b;
            if ($$0.fr() && $$0.fu() > 0 && $$0.fs() == $$3) {
                int $$24 = $$23 ? 1 : -1;
                switch ($$5.u()) {
                    case a: {
                        this.b($$7, $$11, $$6);
                        break;
                    }
                    case b: 
                    case c: {
                        this.a($$7, $$1, $$11, $$5, $$0);
                        this.b($$7, $$11, $$6);
                        break;
                    }
                    case d: {
                        this.b($$7, $$11, $$6);
                        break;
                    }
                    case e: {
                        this.b($$7, $$11, $$6);
                        $$7.a((float)$$24 * -0.2785682f, 0.18344387f, 0.15731531f);
                        $$7.a(a.b.rotationDegrees(-13.935f));
                        $$7.a(a.d.rotationDegrees((float)$$24 * 35.3f));
                        $$7.a(a.f.rotationDegrees((float)$$24 * -9.785f));
                        float $$25 = (float)$$5.a($$0) - ((float)$$0.fu() - $$1 + 1.0f);
                        float $$26 = $$25 / 20.0f;
                        $$26 = ($$26 * $$26 + $$26 * 2.0f) / 3.0f;
                        if ($$26 > 1.0f) {
                            $$26 = 1.0f;
                        }
                        if ($$26 > 0.1f) {
                            float $$27 = ayo.a(($$25 - 0.1f) * 1.3f);
                            float $$28 = $$26 - 0.1f;
                            float $$29 = $$27 * $$28;
                            $$7.a($$29 * 0.0f, $$29 * 0.004f, $$29 * 0.0f);
                        }
                        $$7.a($$26 * 0.0f, $$26 * 0.0f, $$26 * 0.04f);
                        $$7.b(1.0f, 1.0f, 1.0f + $$26 * 0.2f);
                        $$7.a(a.c.rotationDegrees((float)$$24 * 45.0f));
                        break;
                    }
                    case f: {
                        this.b($$7, $$11, $$6);
                        $$7.a((float)$$24 * -0.5f, 0.7f, 0.1f);
                        $$7.a(a.b.rotationDegrees(-55.0f));
                        $$7.a(a.d.rotationDegrees((float)$$24 * 35.3f));
                        $$7.a(a.f.rotationDegrees((float)$$24 * -9.785f));
                        float $$30 = (float)$$5.a($$0) - ((float)$$0.fu() - $$1 + 1.0f);
                        float $$31 = $$30 / 10.0f;
                        if ($$31 > 1.0f) {
                            $$31 = 1.0f;
                        }
                        if ($$31 > 0.1f) {
                            float $$32 = ayo.a(($$30 - 0.1f) * 1.3f);
                            float $$33 = $$31 - 0.1f;
                            float $$34 = $$32 * $$33;
                            $$7.a($$34 * 0.0f, $$34 * 0.004f, $$34 * 0.0f);
                        }
                        $$7.a(0.0f, 0.0f, $$31 * 0.2f);
                        $$7.b(1.0f, 1.0f, 1.0f + $$31 * 0.2f);
                        $$7.a(a.c.rotationDegrees((float)$$24 * 45.0f));
                        break;
                    }
                    case j: {
                        this.a($$7, $$1, $$11, $$5, $$0, $$6);
                    }
                }
            } else if ($$0.fn()) {
                this.b($$7, $$11, $$6);
                int $$35 = $$23 ? 1 : -1;
                $$7.a((float)$$35 * -0.4f, 0.8f, 0.3f);
                $$7.a(a.d.rotationDegrees((float)$$35 * 65.0f));
                $$7.a(a.f.rotationDegrees((float)$$35 * -85.0f));
            } else {
                float $$36 = -0.4f * ayo.a(ayo.c($$4) * (float)Math.PI);
                float $$37 = 0.2f * ayo.a(ayo.c($$4) * ((float)Math.PI * 2));
                float $$38 = -0.2f * ayo.a($$4 * (float)Math.PI);
                int $$39 = $$23 ? 1 : -1;
                $$7.a((float)$$39 * $$36, $$37, $$38);
                this.b($$7, $$11, $$6);
                this.a($$7, $$11, $$4);
            }
            this.a($$0, $$5, $$23 ? cun.e : cun.d, !$$23, $$7, $$8, $$9);
        }
        $$7.b();
    }

    public void a() {
        this.ay = this.ax;
        this.aA = this.az;
        geb $$0 = this.au.s;
        cuq $$1 = $$0.eT();
        cuq $$2 = $$0.eU();
        if (cuq.a(this.av, $$1)) {
            this.av = $$1;
        }
        if (cuq.a(this.aw, $$2)) {
            this.aw = $$2;
        }
        if ($$0.B()) {
            this.ax = ayo.a(this.ax - 0.4f, 0.0f, 1.0f);
            this.az = ayo.a(this.az - 0.4f, 0.0f, 1.0f);
        } else {
            float $$3 = $$0.F(1.0f);
            this.ax += ayo.a((this.av == $$1 ? $$3 * $$3 * $$3 : 0.0f) - this.ax, -0.4f, 0.4f);
            this.az += ayo.a((float)(this.aw == $$2 ? 1 : 0) - this.az, -0.4f, 0.4f);
        }
        if (this.ax < 0.1f) {
            this.av = $$1;
        }
        if (this.az < 0.1f) {
            this.aw = $$2;
        }
    }

    public void a(bqq $$0) {
        if ($$0 == bqq.a) {
            this.ax = 0.0f;
        } else {
            this.az = 0.0f;
        }
    }

    @VisibleForTesting
    static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(true, true);
        public static final /* enum */ a b = new a(true, false);
        public static final /* enum */ a c = new a(false, true);
        final boolean d;
        final boolean e;
        private static final /* synthetic */ a[] f;

        public static a[] values() {
            return (a[])f.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(boolean $$0, boolean $$1) {
            this.d = $$0;
            this.e = $$1;
        }

        public static a a(bqq $$0) {
            return $$0 == bqq.a ? b : c;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c};
        }

        static {
            f = gev$a.a();
        }
    }
}

