/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import javax.annotation.Nullable;
import org.slf4j.Logger;

@FunctionalInterface
public interface gqo {
    public static final Logger a = LogUtils.getLogger();

    public static gqo create(Collection<atd<?>> $$0) {
        return ($$1, $$2) -> {
            void $$10;
            void $$5;
            try {
                aug $$3 = $$2.f().a($$0);
            }
            catch (Exception $$4) {
                a.error("Unable to parse metadata from {}", (Object)$$1, (Object)$$4);
                return null;
            }
            try (InputStream $$6 = $$2.d();){
                faj $$7 = faj.a($$6);
            }
            catch (IOException $$9) {
                a.error("Using missing texture, unable to load {}", (Object)$$1, (Object)$$9);
                return null;
            }
            grw $$11 = $$5.a(grw.a).orElse(grw.e);
            gry $$12 = $$11.a($$10.a(), $$10.b());
            if (ayo.c($$10.a(), $$12.a()) && ayo.c($$10.b(), $$12.b())) {
                return new gqf($$1, $$12, (faj)$$10, (aug)$$5);
            }
            a.error("Image {} size {},{} is not multiple of frame size {},{}", new Object[]{$$1, $$10.a(), $$10.b(), $$12.a(), $$12.b()});
            $$10.close();
            return null;
        };
    }

    @Nullable
    public gqf loadSprite(akr var1, auc var2);
}

