/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import javax.annotation.Nullable;

public final class fgj
extends Record {
    private final int a;
    @Nullable
    private final a b;
    @Nullable
    private final wz c;
    @Nullable
    private final String d;
    private static final wz e = wz.c("chat.tag.system");
    private static final wz f = wz.c("chat.tag.system_single_player");
    private static final wz g = wz.c("chat.tag.not_secure");
    private static final wz h = wz.c("chat.tag.modified");
    private static final wz i = wz.c("chat.tag.error");
    private static final int j = 0xD0D0D0;
    private static final int k = 0x606060;
    private static final fgj l = new fgj(0xD0D0D0, null, e, "System");
    private static final fgj m = new fgj(0xD0D0D0, null, f, "System");
    private static final fgj n = new fgj(0xD0D0D0, null, g, "Not Secure");
    private static final fgj o = new fgj(0xFF5555, null, i, "Chat Error");

    public fgj(int $$0, @Nullable a $$1, @Nullable wz $$2, @Nullable String $$3) {
        this.a = $$0;
        this.b = $$1;
        this.c = $$2;
        this.d = $$3;
    }

    public static fgj a() {
        return l;
    }

    public static fgj b() {
        return m;
    }

    public static fgj c() {
        return n;
    }

    public static fgj a(String $$0) {
        xn $$1 = wz.b($$0).a(n.h);
        xn $$2 = wz.i().b(h).b(wy.s).b($$1);
        return new fgj(0x606060, fgj$a.a, $$2, "Modified");
    }

    public static fgj d() {
        return o;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{fgj.class, "indicatorColor;icon;text;logTag", "a", "b", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{fgj.class, "indicatorColor;icon;text;logTag", "a", "b", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{fgj.class, "indicatorColor;icon;text;logTag", "a", "b", "c", "d"}, this, $$0);
    }

    public int e() {
        return this.a;
    }

    @Nullable
    public a f() {
        return this.b;
    }

    @Nullable
    public wz g() {
        return this.c;
    }

    @Nullable
    public String h() {
        return this.d;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(akr.b("icon/chat_modified"), 9, 9);
        public final akr b;
        public final int c;
        public final int d;
        private static final /* synthetic */ a[] e;

        public static a[] values() {
            return (a[])e.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(akr $$0, int $$1, int $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public void a(fhz $$0, int $$1, int $$2) {
            $$0.a(this.b, $$1, $$2, this.c, this.d);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a};
        }

        static {
            e = fgj$a.a();
        }
    }
}

