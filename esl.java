/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.mojang.serialization.MapCodec
 */
import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import java.util.List;

public class esl
extends esa {
    public static final MapCodec<esl> a = esl.a(esl::new);

    esl(List<esh> $$0, List<evc> $$1) {
        super($$0, $$1);
    }

    @Override
    public esi a() {
        return esf.h;
    }

    @Override
    protected erz a(List<? extends erz> $$0) {
        return switch ($$0.size()) {
            case 0 -> c;
            case 1 -> $$0.get(0);
            case 2 -> $$0.get(0).and($$0.get(1));
            default -> ($$1, $$2) -> {
                for (erz $$3 : $$0) {
                    if ($$3.expand($$1, $$2)) continue;
                    return false;
                }
                return true;
            };
        };
    }

    public static a a(esh.a<?> ... $$0) {
        return new a($$0);
    }

    public static class a
    extends esh.a<a> {
        private final ImmutableList.Builder<esh> a = ImmutableList.builder();

        public a(esh.a<?> ... $$0) {
            for (esh.a<?> $$1 : $$0) {
                this.a.add((Object)$$1.b());
            }
        }

        protected a a() {
            return this;
        }

        @Override
        public a c(esh.a<?> $$0) {
            this.a.add((Object)$$0.b());
            return this;
        }

        @Override
        public esh b() {
            return new esl((List<esh>)this.a.build(), this.f());
        }

        @Override
        protected /* synthetic */ esh.a aH_() {
            return this.a();
        }
    }
}

