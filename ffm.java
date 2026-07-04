/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;
import org.slf4j.Logger;

public class ffm
extends ffn {
    private static final wz b = wz.c("multiplayer.applyingPack");
    private static final Logger c = LogUtils.getLogger();
    private static final wz d = wz.c("mco.connect.connecting");
    private final fcp e;
    private final fod f;

    public ffm(fod $$0, fcp $$1) {
        this.f = $$0;
        this.e = $$1;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void run() {
        void $$6;
        try {
            fcq $$0 = this.f();
        }
        catch (CancellationException $$1) {
            c.info("User aborted connecting to realms");
            return;
        }
        catch (fdj $$2) {
            switch ($$2.a.a()) {
                case 6002: {
                    ffm.a(new fer(this.f, this.e));
                    return;
                }
                case 6006: {
                    boolean $$3 = fgo.Q().b(this.e.g);
                    ffm.a($$3 ? new fdv(this.f, this.e.a, this.e.i()) : new feb(wz.c("mco.brokenworld.nonowner.title"), wz.c("mco.brokenworld.nonowner.error"), this.f));
                    return;
                }
            }
            this.a($$2);
            c.error("Couldn't connect to world", (Throwable)$$2);
            return;
        }
        catch (TimeoutException $$4) {
            this.a(wz.c("mco.errorMessage.connectionFailure"));
            return;
        }
        catch (Exception $$5) {
            c.error("Couldn't connect to world", (Throwable)$$5);
            this.a($$5);
            return;
        }
        boolean $$7 = $$6.b != null && $$6.c != null;
        fed $$8 = $$7 ? this.a((fcq)$$6, ffm.a(this.e), this::a) : this.a((fcq)$$6);
        ffm.a($$8);
    }

    private static UUID a(fcp $$0) {
        if ($$0.o != null) {
            return UUID.nameUUIDFromBytes(("minigame:" + $$0.o).getBytes(StandardCharsets.UTF_8));
        }
        return UUID.nameUUIDFromBytes(("realms:" + $$0.c + ":" + $$0.n).getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public wz a() {
        return d;
    }

    private fcq f() throws fdj, TimeoutException, CancellationException {
        fby $$0 = fby.a();
        for (int $$1 = 0; $$1 < 40; ++$$1) {
            if (this.d()) {
                throw new CancellationException();
            }
            try {
                return $$0.c(this.e.a);
            }
            catch (fdk $$2) {
                ffm.a($$2.c);
                continue;
            }
        }
        throw new TimeoutException();
    }

    public fed a(fcq $$0) {
        return new fee(this.f, (ffn)new ffj(this.f, this.e, $$0));
    }

    private fjo a(fcq $$0, UUID $$1, Function<fcq, fod> $$2) {
        xn $$32 = wz.c("mco.configure.world.resourcepack.question");
        return fej.a(this.f, $$32, $$3 -> {
            ffm.a(new fno(b));
            ((CompletableFuture)this.a($$0, $$1).thenRun(() -> ffm.a((fod)$$2.apply($$0)))).exceptionally($$1 -> {
                fgo.Q().ae().i();
                c.error("Failed to download resource pack from {}", (Object)$$0, $$1);
                ffm.a(new feb(wz.c("mco.download.resourcePack.fail"), this.f));
                return null;
            });
        });
    }

    private CompletableFuture<?> a(fcq $$0, UUID $$1) {
        try {
            gtc $$2 = fgo.Q().ae();
            CompletableFuture<Void> $$3 = $$2.b($$1);
            $$2.g();
            $$2.a($$1, new URL($$0.b), $$0.c);
            return $$3;
        }
        catch (Exception $$4) {
            CompletableFuture $$5 = new CompletableFuture();
            $$5.completeExceptionally($$4);
            return $$5;
        }
    }
}

