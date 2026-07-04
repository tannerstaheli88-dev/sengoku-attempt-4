/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.UnaryOperator;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class eua
extends ete {
    private static final Logger b = LogUtils.getLogger();
    public static final MapCodec<eua> a = RecordCodecBuilder.mapCodec($$02 -> eua.a($$02).and($$02.group((App)xb.a.optionalFieldOf("name").forGetter($$0 -> $$0.c), (App)err.b.e.optionalFieldOf("entity").forGetter($$0 -> $$0.d), (App)eua$a.c.optionalFieldOf("target", (Object)eua$a.a).forGetter($$0 -> $$0.e))).apply((Applicative)$$02, eua::new));
    private final Optional<wz> c;
    private final Optional<err.b> d;
    private final a e;

    private eua(List<evc> $$0, Optional<wz> $$1, Optional<err.b> $$2, a $$3) {
        super($$0);
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
    }

    public etg<eua> b() {
        return eth.p;
    }

    @Override
    public Set<euk<?>> a() {
        return this.d.map($$0 -> Set.of($$0.a())).orElse(Set.of());
    }

    public static UnaryOperator<wz> a(err $$02, @Nullable err.b $$1) {
        bsr $$22;
        if ($$1 != null && ($$22 = $$02.c($$1.a())) != null) {
            et $$3 = $$22.dg().a(2);
            return $$2 -> {
                try {
                    return xc.a($$3, $$2, $$22, 0);
                }
                catch (CommandSyntaxException $$3) {
                    b.warn("Failed to resolve text component", (Throwable)$$3);
                    return $$2;
                }
            };
        }
        return $$0 -> $$0;
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        this.c.ifPresent($$2 -> $$0.b(this.e.a(), (wz)eua.a($$1, this.d.orElse(null)).apply((wz)$$2)));
        return $$0;
    }

    public static ete.a<?> a(wz $$0, a $$1) {
        return eua.a((List<evc> $$2) -> new eua((List<evc>)$$2, Optional.of($$0), Optional.empty(), $$1));
    }

    public static ete.a<?> a(wz $$0, a $$1, err.b $$2) {
        return eua.a((List<evc> $$3) -> new eua((List<evc>)$$3, Optional.of($$0), Optional.of($$2), $$1));
    }

    public static final class a
    extends Enum<a>
    implements azk {
        public static final /* enum */ a a = new a("custom_name");
        public static final /* enum */ a b = new a("item_name");
        public static final Codec<a> c;
        private final String d;
        private static final /* synthetic */ a[] e;

        public static a[] values() {
            return (a[])e.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(String $$0) {
            this.d = $$0;
        }

        @Override
        public String c() {
            return this.d;
        }

        public kp<wz> a() {
            return switch (this.ordinal()) {
                default -> throw new MatchException(null, null);
                case 1 -> kq.h;
                case 0 -> kq.g;
            };
        }

        private static /* synthetic */ a[] b() {
            return new a[]{a, b};
        }

        static {
            e = eua$a.b();
            c = azk.a(a::values);
        }
    }
}

