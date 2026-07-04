/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.CacheBuilder
 *  com.google.common.cache.CacheLoader
 *  com.google.common.cache.LoadingCache
 *  com.google.common.hash.Hashing
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.SignatureState
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture$Type
 *  com.mojang.authlib.minecraft.MinecraftProfileTextures
 *  com.mojang.authlib.minecraft.MinecraftSessionService
 *  com.mojang.authlib.properties.Property
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.hash.Hashing;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.SignatureState;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTextures;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.properties.Property;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class grm {
    static final Logger a = LogUtils.getLogger();
    private final MinecraftSessionService b;
    private final LoadingCache<a, CompletableFuture<grl>> c;
    private final b d;
    private final b e;
    private final b f;

    public grm(gqm $$0, Path $$1, final MinecraftSessionService $$2, final Executor $$3) {
        this.b = $$2;
        this.d = new b($$0, $$1, MinecraftProfileTexture.Type.SKIN);
        this.e = new b($$0, $$1, MinecraftProfileTexture.Type.CAPE);
        this.f = new b($$0, $$1, MinecraftProfileTexture.Type.ELYTRA);
        this.c = CacheBuilder.newBuilder().expireAfterAccess(Duration.ofSeconds(15L)).build((CacheLoader)new CacheLoader<a, CompletableFuture<grl>>(){

            public CompletableFuture<grl> a(a $$0) {
                return CompletableFuture.supplyAsync(() -> {
                    Property $$22 = $$0.b();
                    if ($$22 == null) {
                        return MinecraftProfileTextures.EMPTY;
                    }
                    MinecraftProfileTextures $$32 = $$2.unpackTextures($$22);
                    if ($$32.signatureState() == SignatureState.INVALID) {
                        a.warn("Profile contained invalid signature for textures property (profile id: {})", (Object)$$0.a());
                    }
                    return $$32;
                }, ad.g()).thenComposeAsync($$1 -> grm.this.a($$0.a(), (MinecraftProfileTextures)$$1), $$3);
            }

            public /* synthetic */ Object load(Object object) throws Exception {
                return this.a((a)object);
            }
        });
    }

    public Supplier<grl> a(GameProfile $$0) {
        CompletableFuture<grl> $$1 = this.c($$0);
        grl $$2 = grd.a($$0);
        return () -> $$1.getNow($$2);
    }

    public grl b(GameProfile $$0) {
        grl $$1 = this.c($$0).getNow(null);
        if ($$1 != null) {
            return $$1;
        }
        return grd.a($$0);
    }

    public CompletableFuture<grl> c(GameProfile $$0) {
        Property $$1 = this.b.getPackedTextures($$0);
        return (CompletableFuture)this.c.getUnchecked((Object)new a($$0.getId(), $$1));
    }

    CompletableFuture<grl> a(UUID $$0, MinecraftProfileTextures $$1) {
        grl.a $$7;
        CompletableFuture<akr> $$62;
        MinecraftProfileTexture $$2 = $$1.skin();
        if ($$2 != null) {
            CompletableFuture<akr> $$3 = this.d.a($$2);
            grl.a $$4 = grl.a.a($$2.getMetadata("model"));
        } else {
            grl $$5 = grd.a($$0);
            $$62 = CompletableFuture.completedFuture($$5.a());
            $$7 = $$5.e();
        }
        String $$8 = x.a($$2, MinecraftProfileTexture::getUrl);
        MinecraftProfileTexture $$9 = $$1.cape();
        CompletableFuture<Object> $$10 = $$9 != null ? this.e.a($$9) : CompletableFuture.completedFuture(null);
        MinecraftProfileTexture $$11 = $$1.elytra();
        CompletableFuture<Object> $$12 = $$11 != null ? this.f.a($$11) : CompletableFuture.completedFuture(null);
        return CompletableFuture.allOf($$62, $$10, $$12).thenApply($$6 -> new grl((akr)$$62.join(), $$8, (akr)$$10.join(), (akr)$$12.join(), $$7, $$1.signatureState() == SignatureState.SIGNED));
    }

    static class b {
        private final gqm a;
        private final Path b;
        private final MinecraftProfileTexture.Type c;
        private final Map<String, CompletableFuture<akr>> d = new Object2ObjectOpenHashMap();

        b(gqm $$0, Path $$1, MinecraftProfileTexture.Type $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        public CompletableFuture<akr> a(MinecraftProfileTexture $$0) {
            String $$1 = $$0.getHash();
            CompletableFuture<akr> $$2 = this.d.get($$1);
            if ($$2 == null) {
                $$2 = this.b($$0);
                this.d.put($$1, $$2);
            }
            return $$2;
        }

        private CompletableFuture<akr> b(MinecraftProfileTexture $$0) {
            String $$1 = Hashing.sha1().hashUnencodedChars((CharSequence)$$0.getHash()).toString();
            akr $$2 = this.a($$1);
            Path $$3 = this.b.resolve($$1.length() > 2 ? $$1.substring(0, 2) : "xx").resolve($$1);
            CompletableFuture<akr> $$4 = new CompletableFuture<akr>();
            gpz $$5 = new gpz($$3.toFile(), $$0.getUrl(), grd.a(), this.c == MinecraftProfileTexture.Type.SKIN, () -> $$4.complete($$2));
            this.a.a($$2, $$5);
            return $$4;
        }

        private akr a(String $$0) {
            String $$1 = switch (this.c) {
                default -> throw new MatchException(null, null);
                case MinecraftProfileTexture.Type.SKIN -> "skins";
                case MinecraftProfileTexture.Type.CAPE -> "capes";
                case MinecraftProfileTexture.Type.ELYTRA -> "elytra";
            };
            return akr.b($$1 + "/" + $$0);
        }
    }

    record a(UUID a, @Nullable Property b) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "profileId;packedTextures", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "profileId;packedTextures", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "profileId;packedTextures", "a", "b"}, this, $$0);
        }
    }
}

