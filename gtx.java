/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class gtx
implements gvh<gtx> {
    public static final akk a = new akk("sounds", ".ogg");
    private final akr b;
    private final bpz c;
    private final bpz d;
    private final int e;
    private final a f;
    private final boolean g;
    private final boolean h;
    private final int i;

    public gtx(akr $$0, bpz $$1, bpz $$2, int $$3, a $$4, boolean $$5, boolean $$6, int $$7) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
        this.g = $$5;
        this.h = $$6;
        this.i = $$7;
    }

    public akr a() {
        return this.b;
    }

    public akr b() {
        return a.a(this.b);
    }

    public bpz c() {
        return this.c;
    }

    public bpz d() {
        return this.d;
    }

    @Override
    public int e() {
        return this.e;
    }

    public gtx a(ayw $$0) {
        return this;
    }

    @Override
    public void a(gvc $$0) {
        if (this.h) {
            $$0.a(this);
        }
    }

    public a f() {
        return this.f;
    }

    public boolean g() {
        return this.g;
    }

    public boolean h() {
        return this.h;
    }

    public int i() {
        return this.i;
    }

    public String toString() {
        return "Sound[" + String.valueOf(this.b) + "]";
    }

    @Override
    public /* synthetic */ Object b(ayw ayw2) {
        return this.a(ayw2);
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a("file");
        public static final /* enum */ a b = new a("event");
        private final String c;
        private static final /* synthetic */ a[] d;

        public static a[] values() {
            return (a[])d.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(String $$0) {
            this.c = $$0;
        }

        @Nullable
        public static a a(String $$0) {
            for (a $$1 : gtx$a.values()) {
                if (!$$1.c.equals($$0)) continue;
                return $$1;
            }
            return null;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b};
        }

        static {
            d = gtx$a.a();
        }
    }
}

