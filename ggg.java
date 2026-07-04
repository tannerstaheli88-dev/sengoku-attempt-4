/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;

public class ggg {
    public static final ggg a = new ggg();
    public static final float b = Float.NEGATIVE_INFINITY;
    private final a[] c;
    private final akr[] d;

    private ggg() {
        this.c = new a[0];
        this.d = new akr[0];
    }

    public ggg(gsr $$0, ggb $$1, List<ggf> $$2) {
        this.d = (akr[])$$2.stream().flatMap(ggf::b).map(ggf.b::a).distinct().toArray(akr[]::new);
        Object2IntOpenHashMap $$3 = new Object2IntOpenHashMap();
        for (int $$4 = 0; $$4 < this.d.length; ++$$4) {
            $$3.put((Object)this.d[$$4], $$4);
        }
        ArrayList $$5 = Lists.newArrayList();
        for (int $$6 = $$2.size() - 1; $$6 >= 0; --$$6) {
            ggf $$7 = $$2.get($$6);
            gsm $$8 = this.a($$0, $$1, $$7);
            b[] $$9 = (b[])$$7.b().map(arg_0 -> ggg.a((Object2IntMap)$$3, arg_0)).toArray(b[]::new);
            $$5.add(new a($$9, $$8));
        }
        this.c = $$5.toArray(new a[0]);
    }

    @Nullable
    private gsm a(gsr $$0, ggb $$1, ggf $$2) {
        gsy $$3 = $$0.a($$2.a());
        if (Objects.equals($$3, $$1)) {
            return null;
        }
        return $$0.a($$2.a(), gsn.a);
    }

    @Nullable
    public gsm a(gsm $$0, cuq $$1, @Nullable fzf $$2, @Nullable btn $$3, int $$4) {
        if (this.c.length != 0) {
            int $$5 = this.d.length;
            float[] $$6 = new float[$$5];
            for (int $$7 = 0; $$7 < $$5; ++$$7) {
                akr $$8 = this.d[$$7];
                gpt $$9 = gps.a($$1, $$8);
                $$6[$$7] = $$9 != null ? $$9.call($$1, $$2, $$3, $$4) : Float.NEGATIVE_INFINITY;
            }
            for (a $$10 : this.c) {
                if (!$$10.a($$6)) continue;
                gsm $$11 = $$10.b;
                if ($$11 == null) {
                    return $$0;
                }
                return $$11;
            }
        }
        return $$0;
    }

    private static /* synthetic */ b a(Object2IntMap $$0, ggf.b $$1) {
        int $$2 = $$0.getInt((Object)$$1.a());
        return new b($$2, $$1.b());
    }

    static class a {
        private final b[] a;
        @Nullable
        final gsm b;

        a(b[] $$0, @Nullable gsm $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        boolean a(float[] $$0) {
            for (b $$1 : this.a) {
                float $$2 = $$0[$$1.a];
                if (!($$2 < $$1.b)) continue;
                return false;
            }
            return true;
        }
    }

    static class b {
        public final int a;
        public final float b;

        b(int $$0, float $$1) {
            this.a = $$0;
            this.b = $$1;
        }
    }
}

