/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.UserApiService
 */
import com.mojang.authlib.minecraft.UserApiService;
import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public interface fzr {
    public static final fzr a = new fzr(){

        @Override
        public CompletableFuture<Optional<cmz>> a() {
            return CompletableFuture.completedFuture(Optional.empty());
        }

        @Override
        public boolean b() {
            return false;
        }
    };

    public static fzr a(UserApiService $$0, fhb $$1, Path $$2) {
        if ($$1.g() == fhb.a.c) {
            return new fyy($$0, $$1.b(), $$2);
        }
        return a;
    }

    public CompletableFuture<Optional<cmz>> a();

    public boolean b();
}

