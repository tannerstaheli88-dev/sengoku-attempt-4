/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.LongArrayList
 *  it.unimi.dsi.fastutil.longs.LongList
 */
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongList;

public final class gvv
extends gvt {
    private static final long a = gvv.a(Runtime.getRuntime().maxMemory());
    private final LongList b = new LongArrayList();
    private final LongList c = new LongArrayList();
    private final LongList d = new LongArrayList();

    @Override
    public void a(gvn $$0) {
        if (fgo.Q().C()) {
            super.a($$0);
        }
    }

    private void g() {
        this.b.clear();
        this.c.clear();
        this.d.clear();
    }

    @Override
    public void f() {
        this.b.add((long)fgo.Q().o());
        this.h();
        this.c.add(fgo.Q().p());
    }

    private void h() {
        long $$0 = Runtime.getRuntime().totalMemory();
        long $$1 = Runtime.getRuntime().freeMemory();
        long $$2 = $$0 - $$1;
        this.d.add(gvv.a($$2));
    }

    @Override
    public void b(gvn $$02) {
        $$02.send(gvo.c, $$0 -> {
            $$0.a(gvq.r, new LongArrayList(this.b));
            $$0.a(gvq.s, new LongArrayList(this.c));
            $$0.a(gvq.t, new LongArrayList(this.d));
            $$0.a(gvq.u, this.e());
            $$0.a(gvq.v, fgo.Q().m.aE());
            $$0.a(gvq.w, (int)a);
        });
        this.g();
    }

    private static long a(long $$0) {
        return $$0 / 1000L;
    }
}

