/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;
import java.util.List;
import java.util.function.Predicate;

public class euq
extends eus {
    public static final MapCodec<euq> a = euq.a(euq::new);

    euq(List<evc> $$0) {
        super($$0, (Predicate<err>)((Object)ad.b($$0)));
    }

    @Override
    public evd b() {
        return eve.b;
    }

    public static a a(evc.a ... $$0) {
        return new a($$0);
    }

    public static class a
    extends eus.a {
        public a(evc.a ... $$0) {
            super($$0);
        }

        @Override
        public a or(evc.a $$0) {
            this.a($$0);
            return this;
        }

        @Override
        protected evc a(List<evc> $$0) {
            return new euq($$0);
        }
    }
}

