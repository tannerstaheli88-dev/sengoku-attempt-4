/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.util.concurrent.RateLimiter
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.apache.commons.compress.archivers.tar.TarArchiveEntry
 *  org.apache.commons.compress.archivers.tar.TarArchiveOutputStream
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.google.common.util.concurrent.RateLimiter;
import com.mojang.logging.LogUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.GZIPOutputStream;
import javax.annotation.Nullable;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarArchiveOutputStream;
import org.slf4j.Logger;

public class fes
extends gwq {
    private static final Logger a = LogUtils.getLogger();
    private static final ReentrantLock b = new ReentrantLock();
    private static final int c = 200;
    private static final int B = 80;
    private static final int C = 95;
    private static final int D = 1;
    private static final String[] E = new String[]{"", ".", ". .", ". . ."};
    private static final wz F = wz.c("mco.upload.verifying");
    private final fel G;
    private final erg H;
    @Nullable
    private final ffp I;
    private final long J;
    private final int K;
    private final fcc L;
    private final RateLimiter M;
    @Nullable
    private volatile wz[] N;
    private volatile wz O = wz.c("mco.upload.preparing");
    @Nullable
    private volatile String P;
    private volatile boolean Q;
    private volatile boolean R;
    private volatile boolean S = true;
    private volatile boolean T;
    @Nullable
    private fim U;
    @Nullable
    private fim V;
    private int W;
    @Nullable
    private Long X;
    @Nullable
    private Long Y;
    private long Z;
    private final flz aa = new flz(this);

    public fes(@Nullable ffp $$0, long $$1, int $$2, fel $$3, erg $$4) {
        super(fgg.a);
        this.I = $$0;
        this.J = $$1;
        this.K = $$2;
        this.G = $$3;
        this.H = $$4;
        this.L = new fcc();
        this.M = RateLimiter.create((double)0.1f);
    }

    @Override
    public void aT_() {
        this.U = this.aa.b(fim.a(wy.k, (fim $$0) -> this.C()).a());
        this.U.k = false;
        this.V = this.aa.b(fim.a(wy.e, (fim $$0) -> this.D()).a());
        if (!this.T) {
            if (this.G.b == -1) {
                this.T = true;
                this.F();
            } else {
                ArrayList<ffn> $$02 = new ArrayList<ffn>();
                if (this.I != null) {
                    $$02.add(this.I);
                }
                $$02.add(new ffv(this.J, this.G.b, () -> {
                    if (!this.T) {
                        this.T = true;
                        this.l.execute(() -> {
                            this.l.a(this);
                            this.F();
                        });
                    }
                }));
                this.l.a(new fed(this.G, $$02.toArray(new ffn[0])));
            }
        }
        this.aa.a($$1 -> {
            fik cfr_ignored_0 = (fik)this.c($$1);
        });
        this.c();
    }

    @Override
    protected void c() {
        this.aa.a();
    }

    private void C() {
        this.l.a(new fdx(new fbt(new fof()), this.J));
    }

    private void D() {
        this.Q = true;
        this.l.a(this.G);
    }

    @Override
    public boolean a(int $$0, int $$1, int $$2) {
        if ($$0 == 256) {
            if (this.S) {
                this.D();
            } else {
                this.C();
            }
            return true;
        }
        return super.a($$0, $$1, $$2);
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        wz[] $$4;
        super.a($$0, $$1, $$2, $$3);
        if (!this.R && this.L.a != 0L && this.L.a == this.L.b && this.V != null) {
            this.O = F;
            this.V.j = false;
        }
        $$0.a(this.o, this.O, this.m / 2, 50, -1);
        if (this.S) {
            $$0.a(this.o, E[this.W / 10 % E.length], this.m / 2 + this.o.a(this.O) / 2 + 5, 50, -1, false);
        }
        if (this.L.a != 0L && !this.Q) {
            this.c($$0);
            this.d($$0);
        }
        if (($$4 = this.N) != null) {
            for (int $$5 = 0; $$5 < $$4.length; ++$$5) {
                $$0.a(this.o, $$4[$$5], this.m / 2, 110 + 12 * $$5, -65536);
            }
        }
    }

    private void c(fhz $$0) {
        double $$1 = Math.min((double)this.L.a / (double)this.L.b, 1.0);
        this.P = String.format(Locale.ROOT, "%.1f", $$1 * 100.0);
        int $$2 = (this.m - 200) / 2;
        int $$3 = $$2 + (int)Math.round(200.0 * $$1);
        $$0.a($$2 - 1, 79, $$3 + 1, 96, -1);
        $$0.a($$2, 80, $$3, 95, -8355712);
        $$0.a(this.o, wz.a("mco.upload.percent", new Object[]{this.P}), this.m / 2, 84, -1);
    }

    private void d(fhz $$0) {
        if (this.W % 20 == 0) {
            if (this.X != null && this.Y != null) {
                long $$1 = ad.c() - this.Y;
                if ($$1 == 0L) {
                    $$1 = 1L;
                }
                this.Z = 1000L * (this.L.a - this.X) / $$1;
                this.a($$0, this.Z);
            }
            this.X = this.L.a;
            this.Y = ad.c();
        } else {
            this.a($$0, this.Z);
        }
    }

    private void a(fhz $$0, long $$1) {
        String $$2 = this.P;
        if ($$1 > 0L && $$2 != null) {
            int $$3 = this.o.b($$2);
            String $$4 = "(" + fbu.b($$1) + "/s)";
            $$0.a(this.o, $$4, this.m / 2 + $$3 / 2 + 15, 84, -1, false);
        }
    }

    @Override
    public void e() {
        super.e();
        ++this.W;
        if (this.M.tryAcquire(1)) {
            wz $$0 = this.E();
            this.l.aV().c($$0);
        }
    }

    private wz E() {
        wz[] $$1;
        ArrayList $$0 = Lists.newArrayList();
        $$0.add(this.O);
        if (this.P != null) {
            $$0.add(wz.a("mco.upload.percent", new Object[]{this.P}));
        }
        if (($$1 = this.N) != null) {
            $$0.addAll(Arrays.asList($$1));
        }
        return wy.a($$0);
    }

    private void F() {
        new Thread(() -> {
            File $$02 = null;
            fby $$1 = fby.a();
            try {
                if (!b.tryLock(1L, TimeUnit.SECONDS)) {
                    this.O = wz.c("mco.upload.close.failure");
                    return;
                }
                fdb $$2 = null;
                for (int $$3 = 0; $$3 < 20; ++$$3) {
                    block37: {
                        if (!this.Q) break block37;
                        this.G();
                        return;
                    }
                    try {
                        $$2 = $$1.e(this.J, fff.a(this.J));
                        if ($$2 == null) continue;
                        break;
                    }
                    catch (fdk $$4) {
                        Thread.sleep($$4.c * 1000);
                    }
                }
                if ($$2 == null) {
                    this.O = wz.c("mco.upload.close.failure");
                    return;
                }
                fff.a(this.J, $$2.a());
                if (!$$2.c()) {
                    this.O = wz.c("mco.upload.close.failure");
                    return;
                }
                if (this.Q) {
                    this.G();
                    return;
                }
                File $$5 = new File(this.l.p.getAbsolutePath(), "saves");
                $$02 = this.b(new File($$5, this.H.a()));
                if (this.Q) {
                    this.G();
                    return;
                }
                if (!this.a($$02)) {
                    long $$6 = $$02.length();
                    fbu $$7 = fbu.a($$6);
                    fbu $$8 = fbu.a(0x140000000L);
                    if (fbu.b($$6, $$7).equals(fbu.b(0x140000000L, $$8)) && $$7 != fbu.a) {
                        fbu $$9 = fbu.values()[$$7.ordinal() - 1];
                        this.a(wz.a("mco.upload.size.failure.line1", new Object[]{this.H.b()}), wz.a("mco.upload.size.failure.line2", new Object[]{fbu.b($$6, $$9), fbu.b(0x140000000L, $$9)}));
                        return;
                    }
                    this.a(wz.a("mco.upload.size.failure.line1", new Object[]{this.H.b()}), wz.a("mco.upload.size.failure.line2", new Object[]{fbu.b($$6, $$7), fbu.b(0x140000000L, $$8)}));
                    return;
                }
                this.O = wz.a("mco.upload.uploading", new Object[]{this.H.b()});
                fbw $$10 = new fbw($$02, this.J, this.K, $$2, this.l.X(), ab.b().c(), this.H.l().c(), this.L);
                $$10.a((fet $$0) -> {
                    if ($$0.a >= 200 && $$0.a < 300) {
                        this.R = true;
                        this.O = wz.c("mco.upload.done");
                        if (this.U != null) {
                            this.U.b(wy.d);
                        }
                        fff.b(this.J);
                    } else if ($$0.a == 400 && $$0.b != null) {
                        this.a(wz.a("mco.upload.failed", new Object[]{$$0.b}));
                    } else {
                        this.a(wz.a("mco.upload.failed", $$0.a));
                    }
                });
                while (!$$10.b()) {
                    if (this.Q) {
                        $$10.a();
                        this.G();
                        return;
                    }
                    try {
                        Thread.sleep(500L);
                    }
                    catch (InterruptedException $$11) {
                        a.error("Failed to check Realms file upload status");
                    }
                }
            }
            catch (IOException $$12) {
                this.a(wz.a("mco.upload.failed", new Object[]{$$12.getMessage()}));
            }
            catch (fdj $$13) {
                this.a(wz.a("mco.upload.failed", $$13.a.b()));
            }
            catch (InterruptedException $$14) {
                a.error("Could not acquire upload lock");
            }
            finally {
                this.R = true;
                if (!b.isHeldByCurrentThread()) {
                    return;
                }
                b.unlock();
                this.S = false;
                if (this.U != null) {
                    this.U.k = true;
                }
                if (this.V != null) {
                    this.V.k = false;
                }
                if ($$02 != null) {
                    a.debug("Deleting file {}", (Object)$$02.getAbsolutePath());
                    $$02.delete();
                }
            }
        }).start();
    }

    private void a(wz ... $$0) {
        this.N = $$0;
    }

    private void G() {
        this.O = wz.c("mco.upload.cancelled");
        a.debug("Upload was cancelled");
    }

    private boolean a(File $$0) {
        return $$0.length() < 0x140000000L;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private File b(File $$0) throws IOException {
        try (TarArchiveOutputStream $$1 = null;){
            File $$2 = File.createTempFile("realms-upload-file", ".tar.gz");
            $$1 = new TarArchiveOutputStream((OutputStream)new GZIPOutputStream(new FileOutputStream($$2)));
            $$1.setLongFileMode(3);
            this.a($$1, $$0.getAbsolutePath(), "world", true);
            $$1.finish();
            File file = $$2;
            return file;
        }
    }

    private void a(TarArchiveOutputStream $$0, String $$1, String $$2, boolean $$3) throws IOException {
        if (this.Q) {
            return;
        }
        File $$4 = new File($$1);
        String $$5 = $$3 ? $$2 : $$2 + $$4.getName();
        TarArchiveEntry $$6 = new TarArchiveEntry($$4, $$5);
        $$0.putArchiveEntry($$6);
        if ($$4.isFile()) {
            try (FileInputStream $$7 = new FileInputStream($$4);){
                ((InputStream)$$7).transferTo((OutputStream)$$0);
            }
            $$0.closeArchiveEntry();
        } else {
            $$0.closeArchiveEntry();
            File[] $$8 = $$4.listFiles();
            if ($$8 != null) {
                for (File $$9 : $$8) {
                    this.a($$0, $$9.getAbsolutePath(), $$5 + "/", false);
                }
            }
        }
    }
}

