/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import java.util.function.BooleanSupplier;
import javax.annotation.Nullable;
import org.slf4j.Logger;

@FunctionalInterface
public interface xv {
    public static final Logger a = LogUtils.getLogger();
    public static final xv b = xp::b;
    public static final xv c = $$0 -> {
        a.error("Received chat message from {}, but they have no chat session initialized and secure chat is enforced", (Object)$$0.g());
        return null;
    };

    @Nullable
    public xp updateAndValidate(xp var1);

    public static class a
    implements xv {
        private final azb d;
        private final BooleanSupplier e;
        @Nullable
        private xp f;
        private boolean g = true;

        public a(azb $$0, BooleanSupplier $$1) {
            this.d = $$0;
            this.e = $$1;
        }

        private boolean a(xp $$0) {
            if ($$0.equals(this.f)) {
                return true;
            }
            if (this.f != null && !$$0.k().a(this.f.k())) {
                a.error("Received out-of-order chat message from {}: expected index > {} for session {}, but was {} for session {}", new Object[]{$$0.g(), this.f.k().b(), this.f.k().d(), $$0.k().b(), $$0.k().d()});
                return false;
            }
            return true;
        }

        private boolean b(xp $$0) {
            if (this.e.getAsBoolean()) {
                a.error("Received message from player with expired profile public key: {}", (Object)$$0);
                return false;
            }
            if (!$$0.a(this.d)) {
                a.error("Received message with invalid signature from {}", (Object)$$0.g());
                return false;
            }
            return this.a($$0);
        }

        @Override
        @Nullable
        public xp updateAndValidate(xp $$0) {
            boolean bl2 = this.g = this.g && this.b($$0);
            if (!this.g) {
                return null;
            }
            this.f = $$0;
            return $$0;
        }
    }
}

