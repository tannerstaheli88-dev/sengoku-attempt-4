/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.CacheBuilder
 *  com.google.common.cache.CacheLoader
 *  com.google.common.cache.LoadingCache
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.yggdrasil.ProfileResult
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.DynamicOps
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.yggdrasil.ProfileResult;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.DynamicOps;
import java.time.Duration;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.BooleanSupplier;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class dru
extends dqh {
    private static final String b = "profile";
    private static final String c = "note_block_sound";
    private static final String d = "custom_name";
    private static final Logger e = LogUtils.getLogger();
    @Nullable
    private static Executor f;
    @Nullable
    private static LoadingCache<String, CompletableFuture<Optional<GameProfile>>> g;
    @Nullable
    private static LoadingCache<UUID, CompletableFuture<Optional<GameProfile>>> h;
    public static final Executor a;
    @Nullable
    private cxu i;
    @Nullable
    private akr j;
    private int k;
    private boolean l;
    @Nullable
    private wz m;

    public dru(jd $$0, dtc $$1) {
        super(dqj.p, $$0, $$1);
    }

    public static void a(final alm $$0, Executor $$1) {
        f = $$1;
        final BooleanSupplier $$2 = () -> h == null;
        g = CacheBuilder.newBuilder().expireAfterAccess(Duration.ofMinutes(10L)).maximumSize(256L).build((CacheLoader)new CacheLoader<String, CompletableFuture<Optional<GameProfile>>>(){

            public CompletableFuture<Optional<GameProfile>> a(String $$02) {
                return dru.a($$02, $$0);
            }

            public /* synthetic */ Object load(Object object) throws Exception {
                return this.a((String)object);
            }
        });
        h = CacheBuilder.newBuilder().expireAfterAccess(Duration.ofMinutes(10L)).maximumSize(256L).build((CacheLoader)new CacheLoader<UUID, CompletableFuture<Optional<GameProfile>>>(){

            public CompletableFuture<Optional<GameProfile>> a(UUID $$02) {
                return dru.a($$02, $$0, $$2);
            }

            public /* synthetic */ Object load(Object object) throws Exception {
                return this.a((UUID)object);
            }
        });
    }

    static CompletableFuture<Optional<GameProfile>> a(String $$02, alm $$1) {
        return $$1.f().b($$02).thenCompose($$0 -> {
            LoadingCache<UUID, CompletableFuture<Optional<GameProfile>>> $$12 = h;
            if ($$12 == null || $$0.isEmpty()) {
                return CompletableFuture.completedFuture(Optional.empty());
            }
            return ((CompletableFuture)$$12.getUnchecked((Object)((GameProfile)$$0.get()).getId())).thenApply($$1 -> $$1.or(() -> $$0));
        });
    }

    static CompletableFuture<Optional<GameProfile>> a(UUID $$0, alm $$1, BooleanSupplier $$2) {
        return CompletableFuture.supplyAsync(() -> {
            if ($$2.getAsBoolean()) {
                return Optional.empty();
            }
            ProfileResult $$3 = $$1.c().fetchProfile($$0, true);
            return Optional.ofNullable($$3).map(ProfileResult::profile);
        }, ad.g());
    }

    public static void b() {
        f = null;
        g = null;
        h = null;
    }

    @Override
    protected void b(ub $$0, jo.a $$1) {
        super.b($$0, $$1);
        if (this.i != null) {
            $$0.a(b, (uy)cxu.a.encodeStart((DynamicOps)up.a, (Object)this.i).getOrThrow());
        }
        if (this.j != null) {
            $$0.a(c, this.j.toString());
        }
        if (this.m != null) {
            $$0.a(d, wz.a.a(this.m, $$1));
        }
    }

    @Override
    protected void a(ub $$02, jo.a $$1) {
        super.a($$02, $$1);
        if ($$02.e(b)) {
            cxu.a.parse((DynamicOps)up.a, (Object)$$02.c(b)).resultOrPartial($$0 -> e.error("Failed to load profile from player head: {}", $$0)).ifPresent(this::a);
        }
        if ($$02.b(c, 8)) {
            this.j = akr.c($$02.l(c));
        }
        this.m = $$02.b(d, 8) ? dru.a($$02.l(d), $$1) : null;
    }

    public static void a(dcw $$0, jd $$1, dtc $$2, dru $$3) {
        if ($$2.b(dnb.a) && $$2.c(dnb.a).booleanValue()) {
            $$3.l = true;
            ++$$3.k;
        } else {
            $$3.l = false;
        }
    }

    public float a(float $$0) {
        if (this.l) {
            return (float)this.k + $$0;
        }
        return this.k;
    }

    @Nullable
    public cxu c() {
        return this.i;
    }

    @Nullable
    public akr d() {
        return this.j;
    }

    public acb f() {
        return acb.a(this);
    }

    @Override
    public ub a(jo.a $$0) {
        return this.e($$0);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(@Nullable cxu $$0) {
        dru dru2 = this;
        synchronized (dru2) {
            this.i = $$0;
        }
        this.j();
    }

    private void j() {
        if (this.i == null || this.i.b()) {
            this.e();
            return;
        }
        this.i.a().thenAcceptAsync($$0 -> {
            this.i = $$0;
            this.e();
        }, a);
    }

    public static CompletableFuture<Optional<GameProfile>> a(String $$0) {
        LoadingCache<String, CompletableFuture<Optional<GameProfile>>> $$1 = g;
        if ($$1 != null && azl.f($$0)) {
            return (CompletableFuture)$$1.getUnchecked((Object)$$0);
        }
        return CompletableFuture.completedFuture(Optional.empty());
    }

    public static CompletableFuture<Optional<GameProfile>> a(UUID $$0) {
        LoadingCache<UUID, CompletableFuture<Optional<GameProfile>>> $$1 = h;
        if ($$1 != null) {
            return (CompletableFuture)$$1.getUnchecked((Object)$$0);
        }
        return CompletableFuture.completedFuture(Optional.empty());
    }

    @Override
    protected void a(dqh.b $$0) {
        super.a($$0);
        this.a($$0.a(kq.W));
        this.j = $$0.a(kq.X);
        this.m = $$0.a(kq.g);
    }

    @Override
    protected void a(km.a $$0) {
        super.a($$0);
        $$0.a(kq.W, this.i);
        $$0.a(kq.X, this.j);
        $$0.a(kq.g, this.m);
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        $$0.r(b);
        $$0.r(c);
        $$0.r(d);
    }

    public /* synthetic */ zg az_() {
        return this.f();
    }

    static {
        a = $$0 -> {
            Executor $$1 = f;
            if ($$1 != null) {
                $$1.execute($$0);
            }
        };
    }
}

