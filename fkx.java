/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import com.mojang.blaze3d.systems.RenderSystem;
import javax.annotation.Nullable;

public class fkx
implements fkv {
    private static final akr g = akr.b("toast/tutorial");
    public static final int a = 154;
    public static final int d = 1;
    public static final int e = 3;
    public static final int f = 28;
    private final a h;
    private final wz i;
    @Nullable
    private final wz j;
    private fkv.a k = fkv.a.a;
    private long l;
    private float m;
    private float n;
    private final boolean o;

    public fkx(a $$0, wz $$1, @Nullable wz $$2, boolean $$3) {
        this.h = $$0;
        this.i = $$1;
        this.j = $$2;
        this.o = $$3;
    }

    @Override
    public fkv.a a(fhz $$0, fkw $$1, long $$2) {
        $$0.a(g, 0, 0, this.a(), this.b());
        this.h.a($$0, 6, 6);
        if (this.j == null) {
            $$0.a($$1.b().h, this.i, 30, 12, -11534256, false);
        } else {
            $$0.a($$1.b().h, this.i, 30, 7, -11534256, false);
            $$0.a($$1.b().h, this.j, 30, 18, -16777216, false);
        }
        if (this.o) {
            int $$5;
            $$0.a(3, 28, 157, 29, -1);
            float $$3 = ayo.b(this.m, this.n, (float)($$2 - this.l) / 100.0f);
            if (this.n >= this.m) {
                int $$4 = -16755456;
            } else {
                $$5 = -11206656;
            }
            $$0.a(3, 28, (int)(3.0f + 154.0f * $$3), 29, $$5);
            this.m = $$3;
            this.l = $$2;
        }
        return this.k;
    }

    public void c() {
        this.k = fkv.a.b;
    }

    public void a(float $$0) {
        this.n = $$0;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(akr.b("toast/movement_keys"));
        public static final /* enum */ a b = new a(akr.b("toast/mouse"));
        public static final /* enum */ a c = new a(akr.b("toast/tree"));
        public static final /* enum */ a d = new a(akr.b("toast/recipe_book"));
        public static final /* enum */ a e = new a(akr.b("toast/wooden_planks"));
        public static final /* enum */ a f = new a(akr.b("toast/social_interactions"));
        public static final /* enum */ a g = new a(akr.b("toast/right_click"));
        private final akr h;
        private static final /* synthetic */ a[] i;

        public static a[] values() {
            return (a[])i.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(akr $$0) {
            this.h = $$0;
        }

        public void a(fhz $$0, int $$1, int $$2) {
            RenderSystem.enableBlend();
            $$0.a(this.h, $$1, $$2, 20, 20);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d, e, f, g};
        }

        static {
            i = fkx$a.a();
        }
    }
}

