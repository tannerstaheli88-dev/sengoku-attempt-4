/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import java.time.Instant;
import java.util.UUID;
import java.util.function.BooleanSupplier;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class xt {
    static final Logger a = LogUtils.getLogger();
    @Nullable
    xu b;
    Instant c = Instant.EPOCH;

    public xt(UUID $$0, UUID $$1) {
        this.b = xu.a($$0, $$1);
    }

    public c a(azc $$0) {
        return $$1 -> {
            xu $$22 = this.b;
            if ($$22 == null) {
                return null;
            }
            this.b = $$22.a();
            return new xl($$0.sign($$2 -> xp.a($$2, $$22, $$1)));
        };
    }

    public b a(final cna $$0) {
        final azb $$1 = $$0.a();
        return new b(){

            @Override
            public xp unpack(@Nullable xl $$02, xs $$12) throws a {
                if ($$02 == null) {
                    throw new a(xt$a.a);
                }
                if ($$0.b().a()) {
                    throw new a(xt$a.c);
                }
                xu $$2 = xt.this.b;
                if ($$2 == null) {
                    throw new a(xt$a.b);
                }
                if ($$12.b().isBefore(xt.this.c)) {
                    this.setChainBroken();
                    throw new a(xt$a.e);
                }
                xt.this.c = $$12.b();
                xp $$3 = new xp($$2, $$02, $$12, null, xd.c);
                if (!$$3.a($$1)) {
                    this.setChainBroken();
                    throw new a(xt$a.d);
                }
                if ($$3.a(Instant.now())) {
                    a.warn("Received expired chat: '{}'. Is the client/server system time unsynchronized?", (Object)$$12.a());
                }
                xt.this.b = $$2.a();
                return $$3;
            }

            @Override
            public void setChainBroken() {
                xt.this.b = null;
            }
        };
    }

    @FunctionalInterface
    public static interface c {
        public static final c a = $$0 -> null;

        @Nullable
        public xl pack(xs var1);
    }

    public static class a
    extends xz {
        static final wz a = wz.c("chat.disabled.missingProfileKey");
        static final wz b = wz.c("chat.disabled.chain_broken");
        static final wz c = wz.c("chat.disabled.expiredProfileKey");
        static final wz d = wz.c("chat.disabled.invalid_signature");
        static final wz e = wz.c("chat.disabled.out_of_order_chat");

        public a(wz $$0) {
            super($$0);
        }
    }

    @FunctionalInterface
    public static interface b {
        public static b unsigned(UUID $$0, BooleanSupplier $$1) {
            return ($$2, $$3) -> {
                if ($$1.getAsBoolean()) {
                    throw new a(xt$a.a);
                }
                return xp.a($$0, $$3.a());
            };
        }

        public xp unpack(@Nullable xl var1, xs var2) throws a;

        default public void setChainBroken() {
        }
    }
}

