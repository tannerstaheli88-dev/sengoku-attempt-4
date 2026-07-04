/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class fdv
extends gwq {
    private static final akr a = akr.b("widget/slot_frame");
    private static final Logger b = LogUtils.getLogger();
    private static final int c = 80;
    private final fod B;
    @Nullable
    private fcp C;
    private final long D;
    private final wz[] E = new wz[]{wz.c("mco.brokenworld.message.line1"), wz.c("mco.brokenworld.message.line2")};
    private int F;
    private final List<Integer> G = Lists.newArrayList();
    private int H;

    public fdv(fod $$0, long $$1, boolean $$2) {
        super($$2 ? wz.c("mco.brokenworld.minigame.title") : wz.c("mco.brokenworld.title"));
        this.B = $$0;
        this.D = $$1;
    }

    @Override
    public void aT_() {
        this.F = this.m / 2 - 150;
        this.c(fim.a(wy.k, (fim $$0) -> this.d()).a((this.m - 150) / 2, fdv.g(13) - 5, 150, 20).a());
        if (this.C == null) {
            this.a(this.D);
        } else {
            this.C();
        }
    }

    @Override
    public wz i() {
        return xc.a(Stream.concat(Stream.of(this.k), Stream.of(this.E)).collect(Collectors.toList()), wy.v);
    }

    private void C() {
        for (Map.Entry<Integer, fcu> $$0 : this.C.i.entrySet()) {
            fim $$4;
            boolean $$2;
            int $$13 = $$0.getKey();
            boolean bl2 = $$2 = $$13 != this.C.n || this.C.i();
            if ($$2) {
                fim $$3 = fim.a(wz.c("mco.brokenworld.play"), (fim $$1) -> this.l.a(new fed(this.B, new ffv(this.C.a, $$13, this::b)))).a(this.a($$13), fdv.g(8), 80, 20).a();
                $$3.j = !this.C.i.get((Object)Integer.valueOf((int)$$13)).n;
            } else {
                $$4 = fim.a(wz.c("mco.brokenworld.download"), (fim $$12) -> this.l.a(fej.a(this, wz.c("mco.configure.world.restore.download.question.line1"), (fjo $$1) -> this.b($$13)))).a(this.a($$13), fdv.g(8), 80, 20).a();
            }
            if (this.G.contains($$13)) {
                $$4.j = false;
                $$4.b(wz.c("mco.brokenworld.downloaded"));
            }
            this.c($$4);
        }
    }

    @Override
    public void e() {
        ++this.H;
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        $$0.a(this.o, this.k, this.m / 2, 17, -1);
        for (int $$4 = 0; $$4 < this.E.length; ++$$4) {
            $$0.a(this.o, this.E[$$4], this.m / 2, fdv.g(-1) + 3 + $$4 * 12, -6250336);
        }
        if (this.C == null) {
            return;
        }
        for (Map.Entry<Integer, fcu> $$5 : this.C.i.entrySet()) {
            if ($$5.getValue().m != null && $$5.getValue().l != -1L) {
                this.a($$0, this.a($$5.getKey()), fdv.g(1) + 5, $$1, $$2, this.C.n == $$5.getKey() && !this.D(), $$5.getValue().a($$5.getKey()), $$5.getKey(), $$5.getValue().l, $$5.getValue().m, $$5.getValue().n);
                continue;
            }
            this.a($$0, this.a($$5.getKey()), fdv.g(1) + 5, $$1, $$2, this.C.n == $$5.getKey() && !this.D(), $$5.getValue().a($$5.getKey()), $$5.getKey(), -1L, null, $$5.getValue().n);
        }
    }

    private int a(int $$0) {
        return this.F + ($$0 - 1) * 110;
    }

    private void a(long $$0) {
        new Thread(() -> {
            fby $$1 = fby.a();
            try {
                this.C = $$1.a($$0);
                this.C();
            }
            catch (fdj $$2) {
                b.error("Couldn't get own world", (Throwable)$$2);
                this.l.a(new feb($$2, this.B));
            }
        }).start();
    }

    public void b() {
        new Thread(() -> {
            fby $$0 = fby.a();
            if (this.C.e == fcp.c.a) {
                this.l.execute(() -> this.l.a(new fed(this, new ffo(this.C, this, true, this.l))));
            } else {
                try {
                    fcp $$1 = $$0.a(this.D);
                    this.l.execute(() -> fbt.a($$1, this));
                }
                catch (fdj $$2) {
                    b.error("Couldn't get own world", (Throwable)$$2);
                    this.l.execute(() -> this.l.a(this.B));
                }
            }
        }).start();
    }

    private void b(int $$0) {
        fby $$12 = fby.a();
        try {
            fdd $$2 = $$12.b(this.C.a, $$0);
            fea $$3 = new fea(this, $$2, this.C.a($$0), $$1 -> {
                if ($$1) {
                    this.G.add($$0);
                    this.p();
                    this.C();
                } else {
                    this.l.a(this);
                }
            });
            this.l.a($$3);
        }
        catch (fdj $$4) {
            b.error("Couldn't download world data", (Throwable)$$4);
            this.l.a(new feb($$4, (fod)this));
        }
    }

    @Override
    public void d() {
        this.l.a(this.B);
    }

    private boolean D() {
        return this.C != null && this.C.i();
    }

    private void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, boolean $$5, String $$6, int $$7, long $$8, @Nullable String $$9, boolean $$10) {
        akr $$16;
        if ($$10) {
            akr $$11 = fdp.a;
        } else if ($$9 != null && $$8 != -1L) {
            akr $$12 = ffc.a(String.valueOf($$8), $$9);
        } else if ($$7 == 1) {
            akr $$13 = fdp.b;
        } else if ($$7 == 2) {
            akr $$14 = fdp.c;
        } else if ($$7 == 3) {
            akr $$15 = fdp.d;
        } else {
            $$16 = ffc.a(String.valueOf(this.C.p), this.C.q);
        }
        if (!$$5) {
            $$0.a(0.56f, 0.56f, 0.56f, 1.0f);
        } else if ($$5) {
            float $$17 = 0.9f + 0.1f * ayo.b((float)this.H * 0.2f);
            $$0.a($$17, $$17, $$17, 1.0f);
        }
        $$0.a($$16, $$1 + 3, $$2 + 3, 0.0f, 0.0f, 74, 74, 74, 74);
        if ($$5) {
            $$0.a(1.0f, 1.0f, 1.0f, 1.0f);
        } else {
            $$0.a(0.56f, 0.56f, 0.56f, 1.0f);
        }
        $$0.a(a, $$1, $$2, 80, 80);
        $$0.a(this.o, $$6, $$1 + 40, $$2 + 66, -1);
        $$0.a(1.0f, 1.0f, 1.0f, 1.0f);
    }
}

