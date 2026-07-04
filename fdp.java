/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import com.mojang.blaze3d.systems.RenderSystem;
import javax.annotation.Nullable;

public class fdp
extends fim {
    private static final akr u = akr.b("widget/slot_frame");
    private static final akr v = akr.b("icon/checkmark");
    public static final akr a = akr.b("textures/gui/realms/empty_frame.png");
    public static final akr b = akr.b("textures/gui/title/background/panorama_0.png");
    public static final akr c = akr.b("textures/gui/title/background/panorama_2.png");
    public static final akr d = akr.b("textures/gui/title/background/panorama_3.png");
    private static final wz w = wz.c("mco.configure.world.slot.tooltip.active");
    private static final wz x = wz.c("mco.configure.world.slot.tooltip.minigame");
    private static final wz y = wz.c("mco.configure.world.slot.tooltip");
    static final wz z = wz.c("mco.worldSlot.minigame");
    private final int A;
    @Nullable
    private b B;

    public fdp(int $$0, int $$1, int $$2, int $$3, int $$4, fim.c $$5) {
        super($$0, $$1, $$2, $$3, wy.a, $$5, q);
        this.A = $$4;
    }

    @Nullable
    public b a() {
        return this.B;
    }

    public void a(fcp $$0) {
        this.B = new b($$0, this.A);
        this.a(this.B, $$0.o);
    }

    private void a(b $$0, @Nullable String $$1) {
        wz $$2;
        switch ($$0.c.ordinal()) {
            case 2: {
                wz wz2 = w;
                break;
            }
            case 1: {
                wz wz2;
                if ($$0.b) {
                    wz2 = x;
                    break;
                }
                wz2 = y;
                break;
            }
            default: {
                wz wz2 = $$2 = null;
            }
        }
        if ($$2 != null) {
            this.a(fjx.a($$2));
        }
        xn $$3 = wz.b($$0.e);
        if ($$0.b && $$1 != null) {
            $$3 = $$3.b(wy.v).f($$1);
        }
        this.b($$3);
    }

    static a a(fcp $$0, boolean $$1, boolean $$2) {
        if ($$1 && !$$0.j && $$0.e != fcp.c.c) {
            return fdp$a.c;
        }
        if (!($$1 || $$2 && $$0.j)) {
            return fdp$a.b;
        }
        return fdp$a.a;
    }

    @Override
    public void b(fhz $$0, int $$1, int $$2, float $$3) {
        boolean $$14;
        akr $$13;
        if (this.B == null) {
            return;
        }
        int $$4 = this.D();
        int $$5 = this.E();
        boolean $$6 = this.B();
        if (this.B.b) {
            akr $$7 = ffc.a(String.valueOf(this.B.h), this.B.i);
        } else if (this.B.a) {
            akr $$8 = a;
        } else if (this.B.i != null && this.B.h != -1L) {
            akr $$9 = ffc.a(String.valueOf(this.B.h), this.B.i);
        } else if (this.A == 1) {
            akr $$10 = b;
        } else if (this.A == 2) {
            akr $$11 = c;
        } else if (this.A == 3) {
            akr $$12 = d;
        } else {
            $$13 = a;
        }
        if (this.B.d) {
            $$0.a(0.56f, 0.56f, 0.56f, 1.0f);
        }
        $$0.a($$13, $$4 + 3, $$5 + 3, 0.0f, 0.0f, 74, 74, 74, 74);
        boolean bl2 = $$14 = $$6 && this.B.c != fdp$a.a;
        if ($$14) {
            $$0.a(1.0f, 1.0f, 1.0f, 1.0f);
        } else if (this.B.d) {
            $$0.a(0.8f, 0.8f, 0.8f, 1.0f);
        } else {
            $$0.a(0.56f, 0.56f, 0.56f, 1.0f);
        }
        $$0.a(u, $$4, $$5, 80, 80);
        $$0.a(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.B.d) {
            RenderSystem.enableBlend();
            $$0.a(v, $$4 + 67, $$5 + 4, 9, 8);
            RenderSystem.disableBlend();
        }
        fhx $$15 = fgo.Q().h;
        $$0.a($$15, this.B.e, $$4 + 40, $$5 + 66, -1);
        $$0.a($$15, fbt.a(this.B.f, this.B.g.a()), $$4 + 40, $$5 + 80 + 2, -1);
    }

    public static class b {
        final boolean d;
        final String e;
        final String f;
        final fcp.a g;
        final long h;
        @Nullable
        final String i;
        public final boolean a;
        public final boolean b;
        public final a c;

        public b(fcp $$0, int $$1) {
            boolean bl2 = this.b = $$1 == 4;
            if (this.b) {
                this.d = $$0.i();
                this.e = z.getString();
                this.h = $$0.p;
                this.i = $$0.q;
                this.a = $$0.p == -1;
                this.f = "";
                this.g = fcp.a.a;
            } else {
                fcu $$2 = $$0.i.get($$1);
                this.d = $$0.n == $$1 && !$$0.i();
                this.e = $$2.a($$1);
                this.h = $$2.l;
                this.i = $$2.m;
                this.a = $$2.n;
                this.f = $$2.j;
                this.g = $$2.k;
            }
            this.c = fdp.a($$0, this.d, this.b);
        }
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        private static final /* synthetic */ a[] d;

        public static a[] values() {
            return (a[])d.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c};
        }

        static {
            d = fdp$a.a();
        }
    }
}

