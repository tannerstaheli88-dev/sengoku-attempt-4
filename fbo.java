/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import com.mojang.blaze3d.platform.GlStateManager;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public final class fbo
extends Record {
    private final int i;
    private final int j;
    private final a k;
    private final b l;
    private final int m;
    public static final int a = 32;
    private static final fbo[] n = new fbo[32];
    private static final List<fbo> o = new ArrayList<fbo>(32);
    public static final fbo b = fbo.a(0, 0, fbo$a.a, fbo$b.a, 3);
    public static final fbo c = fbo.a(1, 0, fbo$a.b, fbo$b.c, 4);
    public static final fbo d;
    public static final fbo e;
    public static final fbo f;
    public static final fbo g;
    public static final fbo h;

    public fbo(int $$0, int $$1, a $$2, b $$3, int $$4) {
        if ($$0 < 0 || $$0 >= n.length) {
            throw new IllegalArgumentException("Element ID must be in range [0; " + n.length + ")");
        }
        if (!this.a($$1, $$3)) {
            throw new IllegalStateException("Multiple vertex elements of the same type other than UVs are not supported");
        }
        this.i = $$0;
        this.j = $$1;
        this.k = $$2;
        this.l = $$3;
        this.m = $$4;
    }

    public static fbo a(int $$0, int $$1, a $$2, b $$3, int $$4) {
        fbo $$5 = new fbo($$0, $$1, $$2, $$3, $$4);
        if (n[$$0] != null) {
            throw new IllegalArgumentException("Duplicate element registration for: " + $$0);
        }
        fbo.n[$$0] = $$5;
        o.add($$5);
        return $$5;
    }

    private boolean a(int $$0, b $$1) {
        return $$0 == 0 || $$1 == fbo$b.d;
    }

    @Override
    public String toString() {
        return this.m + "," + String.valueOf((Object)this.l) + "," + String.valueOf((Object)this.k) + " (" + this.i + ")";
    }

    public int a() {
        return 1 << this.i;
    }

    public int b() {
        return this.k.a() * this.m;
    }

    public void a(int $$0, long $$1, int $$2) {
        this.l.g.setupBufferState(this.m, this.k.b(), $$2, $$1, $$0);
    }

    @Nullable
    public static fbo a(int $$0) {
        return n[$$0];
    }

    public static Stream<fbo> b(int $$0) {
        return o.stream().filter($$1 -> $$1 != null && ($$0 & $$1.a()) != 0);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{fbo.class, "id;index;type;usage;count", "i", "j", "k", "l", "m"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{fbo.class, "id;index;type;usage;count", "i", "j", "k", "l", "m"}, this, $$0);
    }

    public int c() {
        return this.i;
    }

    public int d() {
        return this.j;
    }

    public a e() {
        return this.k;
    }

    public b f() {
        return this.l;
    }

    public int g() {
        return this.m;
    }

    static {
        e = d = fbo.a(2, 0, fbo$a.a, fbo$b.d, 2);
        f = fbo.a(3, 1, fbo$a.e, fbo$b.d, 2);
        g = fbo.a(4, 2, fbo$a.e, fbo$b.d, 2);
        h = fbo.a(5, 0, fbo$a.c, fbo$b.b, 3);
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(4, "Float", 5126);
        public static final /* enum */ a b = new a(1, "Unsigned Byte", 5121);
        public static final /* enum */ a c = new a(1, "Byte", 5120);
        public static final /* enum */ a d = new a(2, "Unsigned Short", 5123);
        public static final /* enum */ a e = new a(2, "Short", 5122);
        public static final /* enum */ a f = new a(4, "Unsigned Int", 5125);
        public static final /* enum */ a g = new a(4, "Int", 5124);
        private final int h;
        private final String i;
        private final int j;
        private static final /* synthetic */ a[] k;

        public static a[] values() {
            return (a[])k.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(int $$0, String $$1, int $$2) {
            this.h = $$0;
            this.i = $$1;
            this.j = $$2;
        }

        public int a() {
            return this.h;
        }

        public int b() {
            return this.j;
        }

        public String toString() {
            return this.i;
        }

        private static /* synthetic */ a[] c() {
            return new a[]{a, b, c, d, e, f, g};
        }

        static {
            k = fbo$a.c();
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a = new b("Position", ($$0, $$1, $$2, $$3, $$4) -> GlStateManager._vertexAttribPointer($$4, $$0, $$1, false, $$2, $$3));
        public static final /* enum */ b b = new b("Normal", ($$0, $$1, $$2, $$3, $$4) -> GlStateManager._vertexAttribPointer($$4, $$0, $$1, true, $$2, $$3));
        public static final /* enum */ b c = new b("Vertex Color", ($$0, $$1, $$2, $$3, $$4) -> GlStateManager._vertexAttribPointer($$4, $$0, $$1, true, $$2, $$3));
        public static final /* enum */ b d = new b("UV", ($$0, $$1, $$2, $$3, $$4) -> {
            if ($$1 == 5126) {
                GlStateManager._vertexAttribPointer($$4, $$0, $$1, false, $$2, $$3);
            } else {
                GlStateManager._vertexAttribIPointer($$4, $$0, $$1, $$2, $$3);
            }
        });
        public static final /* enum */ b e = new b("Generic", ($$0, $$1, $$2, $$3, $$4) -> GlStateManager._vertexAttribPointer($$4, $$0, $$1, false, $$2, $$3));
        private final String f;
        final a g;
        private static final /* synthetic */ b[] h;

        public static b[] values() {
            return (b[])h.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private b(String $$0, a $$1) {
            this.f = $$0;
            this.g = $$1;
        }

        public String toString() {
            return this.f;
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b, c, d, e};
        }

        static {
            h = fbo$b.a();
        }

        @FunctionalInterface
        static interface a {
            public void setupBufferState(int var1, int var2, int var3, long var4, int var6);
        }
    }
}

