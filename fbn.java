/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 *  it.unimi.dsi.fastutil.ints.IntList
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;

public class fbn {
    public static final int a = -1;
    private final List<fbo> b;
    private final List<String> c;
    private final int d;
    private final int e;
    private final int[] f = new int[32];
    @Nullable
    private fbl g;

    fbn(List<fbo> $$02, List<String> $$12, IntList $$2, int $$3) {
        this.b = $$02;
        this.c = $$12;
        this.d = $$3;
        this.e = $$02.stream().mapToInt(fbo::a).reduce(0, ($$0, $$1) -> $$0 | $$1);
        for (int $$4 = 0; $$4 < this.f.length; ++$$4) {
            fbo $$5 = fbo.a($$4);
            int $$6 = $$5 != null ? $$02.indexOf($$5) : -1;
            this.f[$$4] = $$6 != -1 ? $$2.getInt($$6) : -1;
        }
    }

    public static a a() {
        return new a();
    }

    public String toString() {
        StringBuilder $$0 = new StringBuilder("Vertex format (").append(this.d).append(" bytes):\n");
        for (int $$1 = 0; $$1 < this.b.size(); ++$$1) {
            fbo $$2 = this.b.get($$1);
            $$0.append($$1).append(". ").append(this.c.get($$1)).append(": ").append($$2).append(" @ ").append(this.a($$2)).append('\n');
        }
        return $$0.toString();
    }

    public int b() {
        return this.d;
    }

    public List<fbo> c() {
        return this.b;
    }

    public List<String> d() {
        return this.c;
    }

    public int[] e() {
        return this.f;
    }

    public int a(fbo $$0) {
        return this.f[$$0.c()];
    }

    public boolean b(fbo $$0) {
        return (this.e & $$0.a()) != 0;
    }

    public int f() {
        return this.e;
    }

    public String c(fbo $$0) {
        int $$1 = this.b.indexOf($$0);
        if ($$1 == -1) {
            throw new IllegalArgumentException(String.valueOf($$0) + " is not contained in format");
        }
        return this.c.get($$1);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if (!($$0 instanceof fbn)) return false;
        fbn $$1 = (fbn)$$0;
        if (this.e != $$1.e) return false;
        if (this.d != $$1.d) return false;
        if (!this.c.equals($$1.c)) return false;
        if (!Arrays.equals(this.f, $$1.f)) return false;
        return true;
    }

    public int hashCode() {
        return this.e * 31 + Arrays.hashCode(this.f);
    }

    public void g() {
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(this::j);
            return;
        }
        this.j();
    }

    private void j() {
        int $$0 = this.b();
        for (int $$1 = 0; $$1 < this.b.size(); ++$$1) {
            GlStateManager._enableVertexAttribArray($$1);
            fbo $$2 = this.b.get($$1);
            $$2.a($$1, this.a($$2), $$0);
        }
    }

    public void h() {
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(this::k);
            return;
        }
        this.k();
    }

    private void k() {
        for (int $$0 = 0; $$0 < this.b.size(); ++$$0) {
            GlStateManager._disableVertexAttribArray($$0);
        }
    }

    public fbl i() {
        fbl $$0 = this.g;
        if ($$0 == null) {
            this.g = $$0 = new fbl(fbl.a.b);
        }
        return $$0;
    }

    public static class a {
        private final ImmutableMap.Builder<String, fbo> a = ImmutableMap.builder();
        private final IntList b = new IntArrayList();
        private int c;

        a() {
        }

        public a a(String $$0, fbo $$1) {
            this.a.put((Object)$$0, (Object)$$1);
            this.b.add(this.c);
            this.c += $$1.b();
            return this;
        }

        public a a(int $$0) {
            this.c += $$0;
            return this;
        }

        public fbn a() {
            ImmutableMap $$0 = this.a.buildOrThrow();
            ImmutableList $$1 = $$0.values().asList();
            ImmutableList $$2 = $$0.keySet().asList();
            return new fbn((List<fbo>)$$1, (List<String>)$$2, this.b, this.c);
        }
    }

    public static final class c
    extends Enum<c> {
        public static final /* enum */ c a = new c(4, 2, 2, false);
        public static final /* enum */ c b = new c(5, 2, 1, true);
        public static final /* enum */ c c = new c(1, 2, 2, false);
        public static final /* enum */ c d = new c(3, 2, 1, true);
        public static final /* enum */ c e = new c(4, 3, 3, false);
        public static final /* enum */ c f = new c(5, 3, 1, true);
        public static final /* enum */ c g = new c(6, 3, 1, true);
        public static final /* enum */ c h = new c(4, 4, 4, false);
        public final int i;
        public final int j;
        public final int k;
        public final boolean l;
        private static final /* synthetic */ c[] m;

        public static c[] values() {
            return (c[])m.clone();
        }

        public static c valueOf(String $$0) {
            return Enum.valueOf(c.class, $$0);
        }

        private c(int $$0, int $$1, int $$2, boolean $$3) {
            this.i = $$0;
            this.j = $$1;
            this.k = $$2;
            this.l = $$3;
        }

        public int a(int $$0) {
            int $$3;
            switch (this.ordinal()) {
                case 1: 
                case 2: 
                case 3: 
                case 4: 
                case 5: 
                case 6: {
                    int $$1 = $$0;
                    break;
                }
                case 0: 
                case 7: {
                    int $$2 = $$0 / 4 * 6;
                    break;
                }
                default: {
                    $$3 = 0;
                }
            }
            return $$3;
        }

        private static /* synthetic */ c[] a() {
            return new c[]{a, b, c, d, e, f, g, h};
        }

        static {
            m = fbn$c.a();
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a = new b(5123, 2);
        public static final /* enum */ b b = new b(5125, 4);
        public final int c;
        public final int d;
        private static final /* synthetic */ b[] e;

        public static b[] values() {
            return (b[])e.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private b(int $$0, int $$1) {
            this.c = $$0;
            this.d = $$1;
        }

        public static b a(int $$0) {
            if (($$0 & 0xFFFF0000) != 0) {
                return b;
            }
            return a;
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b};
        }

        static {
            e = fbn$b.a();
        }
    }
}

