/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  javax.annotation.Nullable
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import javax.annotation.Nullable;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class ger {
    private static final int b = 96;
    private static final List<e> c = Lists.newArrayList((Object[])new e[]{new a(), new b()});
    public static final float a = 5000.0f;
    private static float d;
    private static float e;
    private static float f;
    private static int g;
    private static int h;
    private static long i;

    public static void a(ffy $$0, float $$1, fzf $$2, int $$32, float $$42) {
        float $$44;
        btn $$422;
        epg $$52 = $$0.k();
        bsr $$6 = $$0.g();
        if ($$52 == epg.b) {
            long $$7 = ad.c();
            int $$8 = $$2.t(jd.a($$0.b())).a().j();
            if (i < 0L) {
                g = $$8;
                h = $$8;
                i = $$7;
            }
            int $$9 = g >> 16 & 0xFF;
            int $$10 = g >> 8 & 0xFF;
            int $$11 = g & 0xFF;
            int $$12 = h >> 16 & 0xFF;
            int $$13 = h >> 8 & 0xFF;
            int $$14 = h & 0xFF;
            float $$15 = ayo.a((float)($$7 - i) / 5000.0f, 0.0f, 1.0f);
            float $$16 = ayo.i($$15, $$12, $$9);
            float $$17 = ayo.i($$15, $$13, $$10);
            float $$18 = ayo.i($$15, $$14, $$11);
            d = $$16 / 255.0f;
            e = $$17 / 255.0f;
            f = $$18 / 255.0f;
            if (g != $$8) {
                g = $$8;
                h = ayo.d($$16) << 16 | ayo.d($$17) << 8 | ayo.d($$18);
                i = $$7;
            }
        } else if ($$52 == epg.a) {
            d = 0.6f;
            e = 0.1f;
            f = 0.0f;
            i = -1L;
        } else if ($$52 == epg.c) {
            d = 0.623f;
            e = 0.734f;
            f = 0.785f;
            i = -1L;
            RenderSystem.clearColor(d, e, f, 0.0f);
        } else {
            float $$35;
            float $$19 = 0.25f + 0.75f * (float)$$32 / 32.0f;
            $$19 = 1.0f - (float)Math.pow($$19, 0.25);
            exc $$20 = $$2.a($$0.b(), $$1);
            float $$21 = (float)$$20.c;
            float $$22 = (float)$$20.d;
            float $$23 = (float)$$20.e;
            float $$24 = ayo.a(ayo.b($$2.f($$1) * ((float)Math.PI * 2)) * 2.0f + 0.5f, 0.0f, 1.0f);
            ddy $$25 = $$2.F_();
            exc $$26 = $$0.b().a(2.0, 2.0, 2.0).a(0.25);
            exc $$27 = axo.a($$26, ($$3, $$4, $$5) -> $$2.d().a(exc.a($$25.a($$3, $$4, $$5).a().e()), $$24));
            d = (float)$$27.a();
            e = (float)$$27.b();
            f = (float)$$27.c();
            if ($$32 >= 4) {
                float[] $$31;
                float $$28 = ayo.a($$2.a($$1)) > 0.0f ? -1.0f : 1.0f;
                Vector3f $$29 = new Vector3f($$28, 0.0f, 0.0f);
                float $$30 = $$0.l().dot((Vector3fc)$$29);
                if ($$30 < 0.0f) {
                    $$30 = 0.0f;
                }
                if ($$30 > 0.0f && ($$31 = $$2.d().a($$2.f($$1), $$1)) != null) {
                    d = d * (1.0f - ($$30 *= $$31[3])) + $$31[0] * $$30;
                    e = e * (1.0f - $$30) + $$31[1] * $$30;
                    f = f * (1.0f - $$30) + $$31[2] * $$30;
                }
            }
            d += ($$21 - d) * $$19;
            e += ($$22 - e) * $$19;
            f += ($$23 - f) * $$19;
            float $$322 = $$2.d($$1);
            if ($$322 > 0.0f) {
                float $$33 = 1.0f - $$322 * 0.5f;
                float $$34 = 1.0f - $$322 * 0.4f;
                d *= $$33;
                e *= $$33;
                f *= $$34;
            }
            if (($$35 = $$2.b($$1)) > 0.0f) {
                float $$36 = 1.0f - $$35 * 0.5f;
                d *= $$36;
                e *= $$36;
                f *= $$36;
            }
            i = -1L;
        }
        float $$37 = ((float)$$0.b().d - (float)$$2.I_()) * $$2.k().e();
        e $$38 = ger.a($$6, $$1);
        if ($$38 != null) {
            btn $$39 = (btn)$$6;
            $$37 = $$38.a($$39, $$39.c($$38.a()), $$37, $$1);
        }
        if ($$37 < 1.0f && $$52 != epg.a && $$52 != epg.c) {
            if ($$37 < 0.0f) {
                $$37 = 0.0f;
            }
            $$37 *= $$37;
            d *= $$37;
            e *= $$37;
            f *= $$37;
        }
        if ($$42 > 0.0f) {
            d = d * (1.0f - $$42) + d * 0.7f * $$42;
            e = e * (1.0f - $$42) + e * 0.6f * $$42;
            f = f * (1.0f - $$42) + f * 0.6f * $$42;
        }
        if ($$52 == epg.b) {
            if ($$6 instanceof geb) {
                float $$40 = ((geb)$$6).D();
            } else {
                float $$41 = 1.0f;
            }
        } else if ($$6 instanceof btn && ($$422 = (btn)$$6).b(bsb.p) && !$$422.b(bsb.G)) {
            float $$43 = ges.a($$422, $$1);
        } else {
            $$44 = 0.0f;
        }
        if (d != 0.0f && e != 0.0f && f != 0.0f) {
            float $$45 = Math.min(1.0f / d, Math.min(1.0f / e, 1.0f / f));
            d = d * (1.0f - $$44) + d * $$45 * $$44;
            e = e * (1.0f - $$44) + e * $$45 * $$44;
            f = f * (1.0f - $$44) + f * $$45 * $$44;
        }
        RenderSystem.clearColor(d, e, f, 0.0f);
    }

    public static void a() {
        RenderSystem.setShaderFogStart(Float.MAX_VALUE);
    }

    @Nullable
    private static e a(bsr $$0, float $$1) {
        if ($$0 instanceof btn) {
            btn $$22 = (btn)$$0;
            return c.stream().filter($$2 -> $$2.a($$22, $$1)).findFirst().orElse(null);
        }
        return null;
    }

    public static void a(ffy $$0, d $$1, float $$2, boolean $$3, float $$4) {
        epg $$5 = $$0.k();
        bsr $$6 = $$0.g();
        c $$7 = new c($$1);
        e $$8 = ger.a($$6, $$4);
        if ($$5 == epg.a) {
            if ($$6.R_()) {
                $$7.b = -8.0f;
                $$7.c = $$2 * 0.5f;
            } else if ($$6 instanceof btn && ((btn)$$6).b(bsb.l)) {
                $$7.b = 0.0f;
                $$7.c = 5.0f;
            } else {
                $$7.b = 0.25f;
                $$7.c = 1.0f;
            }
        } else if ($$5 == epg.c) {
            if ($$6.R_()) {
                $$7.b = -8.0f;
                $$7.c = $$2 * 0.5f;
            } else {
                $$7.b = 0.0f;
                $$7.c = 2.0f;
            }
        } else if ($$8 != null) {
            btn $$9 = (btn)$$6;
            brz $$10 = $$9.c($$8.a());
            if ($$10 != null) {
                $$8.a($$7, $$9, $$10, $$2, $$4);
            }
        } else if ($$5 == epg.b) {
            $$7.b = -8.0f;
            $$7.c = 96.0f;
            if ($$6 instanceof geb) {
                geb $$11 = (geb)$$6;
                $$7.c *= Math.max(0.25f, $$11.D());
                jm<ddw> $$12 = $$11.dO().t($$11.do());
                if ($$12.a(awd.aa)) {
                    $$7.c *= 0.85f;
                }
            }
            if ($$7.c > $$2) {
                $$7.c = $$2;
                $$7.d = fav.b;
            }
        } else if ($$3) {
            $$7.b = $$2 * 0.05f;
            $$7.c = Math.min($$2, 192.0f) * 0.5f;
        } else if ($$1 == ger$d.a) {
            $$7.b = 0.0f;
            $$7.c = $$2;
            $$7.d = fav.b;
        } else {
            float $$13 = ayo.a($$2 / 10.0f, 4.0f, 64.0f);
            $$7.b = $$2 - $$13;
            $$7.c = $$2;
            $$7.d = fav.b;
        }
        RenderSystem.setShaderFogStart($$7.b);
        RenderSystem.setShaderFogEnd($$7.c);
        RenderSystem.setShaderFogShape($$7.d);
    }

    public static void b() {
        RenderSystem.setShaderFogColor(d, e, f);
    }

    static {
        g = -1;
        h = -1;
        i = -1L;
    }

    static interface e {
        public jm<brx> a();

        public void a(c var1, btn var2, brz var3, float var4, float var5);

        default public boolean a(btn $$0, float $$1) {
            return $$0.b(this.a());
        }

        default public float a(btn $$0, brz $$1, float $$2, float $$3) {
            brz $$4 = $$0.c(this.a());
            if ($$4 != null) {
                $$2 = $$4.a(19) ? 1.0f - (float)$$4.d() / 20.0f : 0.0f;
            }
            return $$2;
        }
    }

    static class c {
        public final d a;
        public float b;
        public float c;
        public fav d = fav.a;

        public c(d $$0) {
            this.a = $$0;
        }
    }

    public static final class d
    extends Enum<d> {
        public static final /* enum */ d a = new d();
        public static final /* enum */ d b = new d();
        private static final /* synthetic */ d[] c;

        public static d[] values() {
            return (d[])c.clone();
        }

        public static d valueOf(String $$0) {
            return Enum.valueOf(d.class, $$0);
        }

        private static /* synthetic */ d[] a() {
            return new d[]{a, b};
        }

        static {
            c = ger$d.a();
        }
    }

    static class a
    implements e {
        a() {
        }

        @Override
        public jm<brx> a() {
            return bsb.o;
        }

        @Override
        public void a(c $$0, btn $$1, brz $$2, float $$3, float $$4) {
            float $$5;
            float f2 = $$5 = $$2.b() ? 5.0f : ayo.i(Math.min(1.0f, (float)$$2.d() / 20.0f), $$3, 5.0f);
            if ($$0.a == ger$d.a) {
                $$0.b = 0.0f;
                $$0.c = $$5 * 0.8f;
            } else {
                $$0.b = $$5 * 0.25f;
                $$0.c = $$5;
            }
        }
    }

    static class b
    implements e {
        b() {
        }

        @Override
        public jm<brx> a() {
            return bsb.G;
        }

        @Override
        public void a(c $$0, btn $$1, brz $$2, float $$3, float $$4) {
            float $$5 = ayo.i($$2.a($$1, $$4), $$3, 15.0f);
            $$0.b = $$0.a == ger$d.a ? 0.0f : $$5 * 0.75f;
            $$0.c = $$5;
        }

        @Override
        public float a(btn $$0, brz $$1, float $$2, float $$3) {
            return 1.0f - $$1.a($$0, $$3);
        }
    }
}

