/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.MapDecoder
 *  com.mojang.serialization.MapEncoder
 *  com.mojang.serialization.MapLike
 *  io.netty.buffer.ByteBuf
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapDecoder;
import com.mojang.serialization.MapEncoder;
import com.mojang.serialization.MapLike;
import io.netty.buffer.ByteBuf;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Predicate;
import org.slf4j.Logger;

public final class cxh {
    private static final Logger e = LogUtils.getLogger();
    public static final cxh a = new cxh(new ub());
    public static final Codec<cxh> b = Codec.withAlternative(ub.a, uz.i).xmap(cxh::new, $$0 -> $$0.f);
    public static final Codec<cxh> c = b.validate($$0 -> $$0.d().b("id", 8) ? DataResult.success((Object)$$0) : DataResult.error(() -> "Missing id for entity in: " + String.valueOf($$0)));
    @Deprecated
    public static final yx<ByteBuf, cxh> d = yv.o.a(cxh::new, (? super O $$0) -> $$0.f);
    private final ub f;

    private cxh(ub $$0) {
        this.f = $$0;
    }

    public static cxh a(ub $$0) {
        return new cxh($$0.i());
    }

    public static Predicate<cuq> a(kp<cxh> $$0, ub $$1) {
        return $$2 -> {
            cxh $$3 = $$2.a($$0, a);
            return $$3.b($$1);
        };
    }

    public boolean b(ub $$0) {
        return uq.a((uy)$$0, this.f, true);
    }

    public static void a(kp<cxh> $$0, cuq $$1, Consumer<ub> $$2) {
        cxh $$3 = $$1.a($$0, a).a($$2);
        if ($$3.f.g()) {
            $$1.c($$0);
        } else {
            $$1.b($$0, $$3);
        }
    }

    public static void a(kp<cxh> $$0, cuq $$1, ub $$2) {
        if (!$$2.g()) {
            $$1.b($$0, cxh.a($$2));
        } else {
            $$1.c($$0);
        }
    }

    public cxh a(Consumer<ub> $$0) {
        ub $$1 = this.f.i();
        $$0.accept($$1);
        return new cxh($$1);
    }

    public void a(bsr $$0) {
        ub $$1 = $$0.f(new ub());
        UUID $$2 = $$0.cz();
        $$1.a(this.f);
        $$0.g($$1);
        $$0.a_($$2);
    }

    public boolean a(dqh $$0, jo.a $$1) {
        ub $$2 = $$0.e($$1);
        ub $$3 = $$2.i();
        $$2.a(this.f);
        if (!$$2.equals($$3)) {
            try {
                $$0.d($$2, $$1);
                $$0.e();
                return true;
            }
            catch (Exception $$4) {
                e.warn("Failed to apply custom data to block entity at {}", (Object)$$0.aD_(), (Object)$$4);
                try {
                    $$0.d($$3, $$1);
                }
                catch (Exception $$5) {
                    e.warn("Failed to rollback block entity at {} after failure", (Object)$$0.aD_(), (Object)$$5);
                }
            }
        }
        return false;
    }

    public <T> DataResult<cxh> a(DynamicOps<uy> $$02, MapEncoder<T> $$1, T $$2) {
        return $$1.encode($$2, $$02, $$02.mapBuilder()).build((Object)this.f).map($$0 -> new cxh((ub)$$0));
    }

    public <T> DataResult<T> a(MapDecoder<T> $$0) {
        return this.a(up.a, $$0);
    }

    public <T> DataResult<T> a(DynamicOps<uy> $$0, MapDecoder<T> $$1) {
        MapLike $$2 = (MapLike)$$0.getMap((Object)this.f).getOrThrow();
        return $$1.decode($$0, $$2);
    }

    public int a() {
        return this.f.f();
    }

    public boolean b() {
        return this.f.g();
    }

    public ub c() {
        return this.f.i();
    }

    public boolean a(String $$0) {
        return this.f.e($$0);
    }

    public boolean equals(Object $$0) {
        if ($$0 == this) {
            return true;
        }
        if ($$0 instanceof cxh) {
            cxh $$1 = (cxh)$$0;
            return this.f.equals($$1.f);
        }
        return false;
    }

    public int hashCode() {
        return this.f.hashCode();
    }

    public String toString() {
        return this.f.toString();
    }

    @Deprecated
    public ub d() {
        return this.f;
    }
}

