/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.util.Pair
 *  it.unimi.dsi.fastutil.objects.Object2ByteLinkedOpenHashMap
 *  it.unimi.dsi.fastutil.shorts.Short2BooleanMap
 *  it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap
 *  it.unimi.dsi.fastutil.shorts.Short2ObjectMap
 *  it.unimi.dsi.fastutil.shorts.Short2ObjectOpenHashMap
 */
import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.objects.Object2ByteLinkedOpenHashMap;
import it.unimi.dsi.fastutil.shorts.Short2BooleanMap;
import it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.shorts.Short2ObjectMap;
import it.unimi.dsi.fastutil.shorts.Short2ObjectOpenHashMap;
import java.util.EnumMap;
import java.util.Map;

public abstract class epc
extends epd {
    public static final dtt a = dts.i;
    public static final duc b = dts.aM;
    private static final int e = 200;
    private static final ThreadLocal<Object2ByteLinkedOpenHashMap<dfy.a>> f = ThreadLocal.withInitial(() -> {
        Object2ByteLinkedOpenHashMap<dfy.a> $$0 = new Object2ByteLinkedOpenHashMap<dfy.a>(200){

            protected void rehash(int $$0) {
            }
        };
        $$0.defaultReturnValue((byte)127);
        return $$0;
    });
    private final Map<epe, exv> g = Maps.newIdentityHashMap();

    @Override
    protected void a(dtd.a<epd, epe> $$0) {
        $$0.a(new duf[]{a});
    }

    @Override
    public exc a(dcc $$0, jd $$1, epe $$2) {
        double $$3 = 0.0;
        double $$4 = 0.0;
        jd.a $$5 = new jd.a();
        for (ji $$6 : ji.c.a) {
            $$5.a((kh)$$1, $$6);
            epe $$7 = $$0.b_($$5);
            if (!this.g($$7)) continue;
            float $$8 = $$7.d();
            float $$9 = 0.0f;
            if ($$8 == 0.0f) {
                jd $$10;
                epe $$11;
                if (!$$0.a_($$5).d() && this.g($$11 = $$0.b_($$10 = $$5.e())) && ($$8 = $$11.d()) > 0.0f) {
                    $$9 = $$2.d() - ($$8 - 0.8888889f);
                }
            } else if ($$8 > 0.0f) {
                $$9 = $$2.d() - $$8;
            }
            if ($$9 == 0.0f) continue;
            $$3 += (double)((float)$$6.j() * $$9);
            $$4 += (double)((float)$$6.l() * $$9);
        }
        exc $$12 = new exc($$3, 0.0, $$4);
        if ($$2.c(a).booleanValue()) {
            for (ji $$13 : ji.c.a) {
                $$5.a((kh)$$1, $$13);
                if (!this.a($$0, (jd)$$5, $$13) && !this.a($$0, $$5.d(), $$13)) continue;
                $$12 = $$12.d().b(0.0, -6.0, 0.0);
                break;
            }
        }
        return $$12.d();
    }

    private boolean g(epe $$0) {
        return $$0.c() || $$0.a().a(this);
    }

    protected boolean a(dcc $$0, jd $$1, ji $$2) {
        dtc $$3 = $$0.a_($$1);
        epe $$4 = $$0.b_($$1);
        if ($$4.a().a(this)) {
            return false;
        }
        if ($$2 == ji.b) {
            return true;
        }
        if ($$3.b() instanceof djw) {
            return false;
        }
        return $$3.d($$0, $$1, $$2);
    }

    protected void a(dcw $$0, jd $$1, epe $$2) {
        if ($$2.c()) {
            return;
        }
        dtc $$3 = $$0.a_($$1);
        jd $$4 = $$1.e();
        dtc $$5 = $$0.a_($$4);
        epe $$6 = this.a($$0, $$4, $$5);
        if (this.a((dcc)$$0, $$1, $$3, ji.a, $$4, $$5, $$0.b_($$4), $$6.a())) {
            this.a((dcx)$$0, $$4, $$5, ji.a, $$6);
            if (this.a($$0, $$1) >= 3) {
                this.a($$0, $$1, $$2, $$3);
            }
        } else if ($$2.b() || !this.a($$0, $$6.a(), $$1, $$3, $$4, $$5)) {
            this.a($$0, $$1, $$2, $$3);
        }
    }

    private void a(dcw $$0, jd $$1, epe $$2, dtc $$3) {
        int $$4 = $$2.e() - this.c($$0);
        if ($$2.c(a).booleanValue()) {
            $$4 = 7;
        }
        if ($$4 <= 0) {
            return;
        }
        Map<ji, epe> $$5 = this.b($$0, $$1, $$3);
        for (Map.Entry<ji, epe> $$6 : $$5.entrySet()) {
            dtc $$10;
            ji $$7 = $$6.getKey();
            epe $$8 = $$6.getValue();
            jd $$9 = $$1.a($$7);
            if (!this.a((dcc)$$0, $$1, $$3, $$7, $$9, $$10 = $$0.a_($$9), $$0.b_($$9), $$8.a())) continue;
            this.a((dcx)$$0, $$9, $$10, $$7, $$8);
        }
    }

    protected epe a(dcw $$0, jd $$1, dtc $$2) {
        jd $$11;
        dtc $$12;
        epe $$13;
        int $$3 = 0;
        int $$4 = 0;
        for (ji $$5 : ji.c.a) {
            jd $$6 = $$1.a($$5);
            dtc $$7 = $$0.a_($$6);
            epe $$8 = $$7.u();
            if (!$$8.a().a(this) || !this.a($$5, $$0, $$1, $$2, $$6, $$7)) continue;
            if ($$8.b()) {
                ++$$4;
            }
            $$3 = Math.max($$3, $$8.e());
        }
        if (this.a($$0) && $$4 >= 2) {
            dtc $$9 = $$0.a_($$1.e());
            epe $$10 = $$9.u();
            if ($$9.e() || this.h($$10)) {
                return this.a(false);
            }
        }
        if (!($$13 = ($$12 = $$0.a_($$11 = $$1.d())).u()).c() && $$13.a().a(this) && this.a(ji.b, $$0, $$1, $$2, $$11, $$12)) {
            return this.a(8, true);
        }
        int $$14 = $$3 - this.c($$0);
        if ($$14 <= 0) {
            return epf.a.g();
        }
        return this.a($$14, false);
    }

    private boolean a(ji $$0, dcc $$1, jd $$2, dtc $$3, jd $$4, dtc $$5) {
        exv $$12;
        exv $$11;
        boolean $$13;
        Object $$10;
        Object2ByteLinkedOpenHashMap<dfy.a> $$7;
        if ($$3.b().p() || $$5.b().p()) {
            Object $$6 = null;
        } else {
            $$7 = f.get();
        }
        if ($$7 != null) {
            dfy.a $$8 = new dfy.a($$3, $$5, $$0);
            byte $$9 = $$7.getAndMoveToFirst((Object)$$8);
            if ($$9 != 127) {
                return $$9 != 0;
            }
        } else {
            $$10 = null;
        }
        boolean bl2 = $$13 = !exs.b($$11 = $$3.k($$1, $$2), $$12 = $$5.k($$1, $$4), $$0);
        if ($$7 != null) {
            if ($$7.size() == 200) {
                $$7.removeLastByte();
            }
            $$7.putAndMoveToFirst($$10, (byte)($$13 ? 1 : 0));
        }
        return $$13;
    }

    public abstract epd d();

    public epe a(int $$0, boolean $$1) {
        return (epe)((epe)this.d().g().a(b, $$0)).a(a, $$1);
    }

    public abstract epd e();

    public epe a(boolean $$0) {
        return (epe)this.e().g().a(a, $$0);
    }

    protected abstract boolean a(dcw var1);

    protected void a(dcx $$0, jd $$1, dtc $$2, ji $$3, epe $$4) {
        if ($$2.b() instanceof dkp) {
            ((dkp)((Object)$$2.b())).a($$0, $$1, $$2, $$4);
        } else {
            if (!$$2.i()) {
                this.a($$0, $$1, $$2);
            }
            $$0.a($$1, $$4.g(), 3);
        }
    }

    protected abstract void a(dcx var1, jd var2, dtc var3);

    private static short a(jd $$0, jd $$1) {
        int $$2 = $$1.u() - $$0.u();
        int $$3 = $$1.w() - $$0.w();
        return (short)(($$2 + 128 & 0xFF) << 8 | $$3 + 128 & 0xFF);
    }

    protected int a(dcz $$0, jd $$1, int $$22, ji $$32, dtc $$4, jd $$5, Short2ObjectMap<Pair<dtc, epe>> $$6, Short2BooleanMap $$7) {
        int $$8 = 1000;
        for (ji $$9 : ji.c.a) {
            int $$16;
            if ($$9 == $$32) continue;
            jd $$10 = $$1.a($$9);
            short $$11 = epc.a($$5, $$10);
            Pair $$12 = (Pair)$$6.computeIfAbsent($$11, $$2 -> {
                dtc $$3 = $$0.a_($$10);
                return Pair.of((Object)$$3, (Object)$$3.u());
            });
            dtc $$13 = (dtc)$$12.getFirst();
            epe $$14 = (epe)$$12.getSecond();
            if (!this.a((dcc)$$0, this.d(), $$1, $$4, $$9, $$10, $$13, $$14)) continue;
            boolean $$15 = $$7.computeIfAbsent($$11, $$3 -> {
                jd $$4 = $$10.e();
                dtc $$5 = $$0.a_($$4);
                return this.a($$0, this.d(), $$10, $$13, $$4, $$5);
            });
            if ($$15) {
                return $$22;
            }
            if ($$22 >= this.b($$0) || ($$16 = this.a($$0, $$10, $$22 + 1, $$9.g(), $$13, $$5, $$6, $$7)) >= $$8) continue;
            $$8 = $$16;
        }
        return $$8;
    }

    private boolean a(dcc $$0, epd $$1, jd $$2, dtc $$3, jd $$4, dtc $$5) {
        if (!this.a(ji.a, $$0, $$2, $$3, $$4, $$5)) {
            return false;
        }
        if ($$5.u().a().a(this)) {
            return true;
        }
        return this.a($$0, $$4, $$5, $$1);
    }

    private boolean a(dcc $$0, epd $$1, jd $$2, dtc $$3, ji $$4, jd $$5, dtc $$6, epe $$7) {
        return !this.h($$7) && this.a($$4, $$0, $$2, $$3, $$5, $$6) && this.a($$0, $$5, $$6, $$1);
    }

    private boolean h(epe $$0) {
        return $$0.a().a(this) && $$0.b();
    }

    protected abstract int b(dcz var1);

    private int a(dcz $$0, jd $$1) {
        int $$2 = 0;
        for (ji $$3 : ji.c.a) {
            jd $$4 = $$1.a($$3);
            epe $$5 = $$0.b_($$4);
            if (!this.h($$5)) continue;
            ++$$2;
        }
        return $$2;
    }

    protected Map<ji, epe> b(dcw $$0, jd $$1, dtc $$22) {
        int $$3 = 1000;
        EnumMap $$42 = Maps.newEnumMap(ji.class);
        Short2ObjectOpenHashMap $$5 = new Short2ObjectOpenHashMap();
        Short2BooleanOpenHashMap $$6 = new Short2BooleanOpenHashMap();
        for (ji $$7 : ji.c.a) {
            int $$17;
            jd $$8 = $$1.a($$7);
            short $$9 = epc.a($$1, $$8);
            Pair $$10 = (Pair)$$5.computeIfAbsent($$9, $$2 -> {
                dtc $$3 = $$0.a_($$8);
                return Pair.of((Object)$$3, (Object)$$3.u());
            });
            dtc $$11 = (dtc)$$10.getFirst();
            epe $$12 = (epe)$$10.getSecond();
            epe $$13 = this.a($$0, $$8, $$11);
            if (!this.a((dcc)$$0, $$13.a(), $$1, $$22, $$7, $$8, $$11, $$12)) continue;
            jd $$14 = $$8.e();
            boolean $$15 = $$6.computeIfAbsent($$9, $$4 -> {
                dtc $$5 = $$0.a_($$14);
                return this.a($$0, this.d(), $$8, $$11, $$14, $$5);
            });
            if ($$15) {
                boolean $$16 = false;
            } else {
                $$17 = this.a($$0, $$8, 1, $$7.g(), $$11, $$1, (Short2ObjectMap<Pair<dtc, epe>>)$$5, (Short2BooleanMap)$$6);
            }
            if ($$17 < $$3) {
                $$42.clear();
            }
            if ($$17 > $$3) continue;
            $$42.put($$7, $$13);
            $$3 = $$17;
        }
        return $$42;
    }

    private boolean a(dcc $$0, jd $$1, dtc $$2, epd $$3) {
        dfy $$4 = $$2.b();
        if ($$4 instanceof dkp) {
            dkp $$5 = (dkp)((Object)$$4);
            return $$5.a(null, $$0, $$1, $$2, $$3);
        }
        if ($$4 instanceof die || $$2.a(awe.ay) || $$2.a(dga.cO) || $$2.a(dga.dS) || $$2.a(dga.nd)) {
            return false;
        }
        if ($$2.a(dga.ed) || $$2.a(dga.fx) || $$2.a(dga.kF) || $$2.a(dga.kN)) {
            return false;
        }
        return !$$2.d();
    }

    protected boolean a(dcc $$0, jd $$1, dtc $$2, ji $$3, jd $$4, dtc $$5, epe $$6, epd $$7) {
        return $$6.a($$0, $$4, $$7, $$3) && this.a($$3, $$0, $$1, $$2, $$4, $$5) && this.a($$0, $$4, $$5, $$7);
    }

    protected abstract int c(dcz var1);

    protected int a(dcw $$0, jd $$1, epe $$2, epe $$3) {
        return this.a((dcz)$$0);
    }

    @Override
    public void b(dcw $$0, jd $$1, epe $$2) {
        if (!$$2.b()) {
            epe $$3 = this.a($$0, $$1, $$0.a_($$1));
            int $$4 = this.a($$0, $$1, $$2, $$3);
            if ($$3.c()) {
                $$2 = $$3;
                $$0.a($$1, dga.a.o(), 3);
            } else if (!$$3.equals($$2)) {
                $$2 = $$3;
                dtc $$5 = $$2.g();
                $$0.a($$1, $$5, 2);
                $$0.a($$1, $$2.a(), $$4);
                $$0.a($$1, $$5.b());
            }
        }
        this.a($$0, $$1, $$2);
    }

    protected static int e(epe $$0) {
        if ($$0.b()) {
            return 0;
        }
        return 8 - Math.min($$0.e(), 8) + ($$0.c(a) != false ? 8 : 0);
    }

    private static boolean c(epe $$0, dcc $$1, jd $$2) {
        return $$0.a().a($$1.b_($$2.d()).a());
    }

    @Override
    public float a(epe $$0, dcc $$1, jd $$2) {
        if (epc.c($$0, $$1, $$2)) {
            return 1.0f;
        }
        return $$0.d();
    }

    @Override
    public float a(epe $$0) {
        return (float)$$0.e() / 9.0f;
    }

    @Override
    public abstract int d(epe var1);

    @Override
    public exv b(epe $$0, dcc $$1, jd $$22) {
        if ($$0.e() == 9 && epc.c($$0, $$1, $$22)) {
            return exs.b();
        }
        return this.g.computeIfAbsent($$0, $$2 -> exs.a(0.0, 0.0, 0.0, 1.0, $$2.a($$1, $$22), 1.0));
    }
}

