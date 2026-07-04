/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.util.function.Predicate;

public interface evc
extends ers,
Predicate<err> {
    public static final Codec<evc> d = lt.F.r().dispatch("condition", evc::b, evd::a);
    public static final Codec<evc> e = Codec.lazyInitialized(() -> Codec.withAlternative(d, eup.b));
    public static final Codec<jm<evc>> f = akn.a(lu.be, e);

    public evd b();

    @FunctionalInterface
    public static interface a {
        public evc build();

        default public a invert() {
            return euz.a(this);
        }

        default public euq.a or(a $$0) {
            return euq.a(this, $$0);
        }

        default public eup.a and(a $$0) {
            return eup.a(this, $$0);
        }
    }
}

