/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public abstract class eus
implements evc {
    protected final List<evc> c;
    private final Predicate<err> a;

    protected eus(List<evc> $$0, Predicate<err> $$1) {
        this.c = $$0;
        this.a = $$1;
    }

    protected static <T extends eus> MapCodec<T> a(Function<List<evc>, T> $$0) {
        return RecordCodecBuilder.mapCodec($$1 -> $$1.group((App)evc.e.listOf().fieldOf("terms").forGetter($$0 -> $$0.c)).apply((Applicative)$$1, $$0));
    }

    protected static <T extends eus> Codec<T> b(Function<List<evc>, T> $$02) {
        return evc.e.listOf().xmap($$02, $$0 -> $$0.c);
    }

    public final boolean a(err $$0) {
        return this.a.test($$0);
    }

    @Override
    public void a(erx $$0) {
        evc.super.a($$0);
        for (int $$1 = 0; $$1 < this.c.size(); ++$$1) {
            this.c.get($$1).a($$0.a(".term[" + $$1 + "]"));
        }
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((err)object);
    }

    public static abstract class a
    implements evc.a {
        private final ImmutableList.Builder<evc> a = ImmutableList.builder();

        protected a(evc.a ... $$0) {
            for (evc.a $$1 : $$0) {
                this.a.add((Object)$$1.build());
            }
        }

        public void a(evc.a $$0) {
            this.a.add((Object)$$0.build());
        }

        @Override
        public evc build() {
            return this.a((List<evc>)this.a.build());
        }

        protected abstract evc a(List<evc> var1);
    }
}

