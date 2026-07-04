/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.function.Function;
import javax.annotation.Nullable;

public class cse
extends csf {
    private final akr j;
    @Nullable
    private final akr k;
    private final a l;

    public cse(jm<csg> $$0, a $$1, boolean $$2, cul.a $$3) {
        super($$0, csf.a.e, $$3);
        this.l = $$1;
        akr $$4 = $$1.c.apply($$0.e().orElseThrow().a());
        this.j = $$4.g(".png");
        this.k = $$2 ? $$4.g("_overlay.png") : null;
    }

    public akr b() {
        return this.j;
    }

    @Nullable
    public akr c() {
        return this.k;
    }

    public a d() {
        return this.l;
    }

    @Override
    public avo e() {
        return this.l.d;
    }

    @Override
    public boolean a(cuq $$0) {
        return false;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a($$02 -> $$02.a($$0 -> "textures/entity/horse/armor/horse_armor_" + $$0), avp.nB);
        public static final /* enum */ a b = new a($$0 -> $$0.e("textures/entity/wolf/wolf_armor"), avp.CI);
        final Function<akr, akr> c;
        final avo d;
        private static final /* synthetic */ a[] e;

        public static a[] values() {
            return (a[])e.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(Function<akr, akr> $$0, avo $$1) {
            this.c = $$0;
            this.d = $$1;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b};
        }

        static {
            e = cse$a.a();
        }
    }
}

