/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Either
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.DynamicOps
 */
import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class akl<E>
implements Codec<jq<E>> {
    private final akq<? extends jz<E>> a;
    private final Codec<jm<E>> b;
    private final Codec<List<jm<E>>> c;
    private final Codec<Either<awu<E>, List<jm<E>>>> d;

    private static <E> Codec<List<jm<E>>> a(Codec<jm<E>> $$03, boolean $$1) {
        Codec $$2 = $$03.listOf().validate(axw.b(jm::f));
        if ($$1) {
            return $$2;
        }
        return Codec.either((Codec)$$2, $$03).xmap($$02 -> (List)$$02.map($$0 -> $$0, List::of), $$0 -> $$0.size() == 1 ? Either.right((Object)((jm)$$0.get(0))) : Either.left((Object)$$0));
    }

    public static <E> Codec<jq<E>> a(akq<? extends jz<E>> $$0, Codec<jm<E>> $$1, boolean $$2) {
        return new akl<E>($$0, $$1, $$2);
    }

    private akl(akq<? extends jz<E>> $$0, Codec<jm<E>> $$1, boolean $$2) {
        this.a = $$0;
        this.b = $$1;
        this.c = akl.a($$1, $$2);
        this.d = Codec.either(awu.b($$0), this.c);
    }

    public <T> DataResult<Pair<jq<E>, T>> decode(DynamicOps<T> $$0, T $$1) {
        akp $$2;
        Optional $$3;
        if ($$0 instanceof akp && ($$3 = ($$2 = (akp)$$0).b(this.a)).isPresent()) {
            jn $$4 = $$3.get();
            return this.d.decode($$0, $$1).flatMap($$12 -> {
                DataResult $$2 = (DataResult)((Either)$$12.getFirst()).map($$1 -> akl.a($$4, $$1), $$0 -> DataResult.success(jq.a($$0)));
                return $$2.map($$1 -> Pair.of((Object)$$1, (Object)$$12.getSecond()));
            });
        }
        return this.a($$0, $$1);
    }

    private static <E> DataResult<jq<E>> a(jn<E> $$0, awu<E> $$1) {
        return $$0.a($$1).map(DataResult::success).orElseGet(() -> DataResult.error(() -> "Missing tag: '" + String.valueOf($$1.b()) + "' in '" + String.valueOf($$1.a().a()) + "'"));
    }

    public <T> DataResult<T> a(jq<E> $$0, DynamicOps<T> $$1, T $$2) {
        akp $$3;
        Optional $$4;
        if ($$1 instanceof akp && ($$4 = ($$3 = (akp)$$1).a(this.a)).isPresent()) {
            if (!$$0.a($$4.get())) {
                return DataResult.error(() -> "HolderSet " + String.valueOf($$0) + " is not valid in current registry set");
            }
            return this.d.encode((Object)$$0.c().mapRight(List::copyOf), $$1, $$2);
        }
        return this.b($$0, $$1, $$2);
    }

    private <T> DataResult<Pair<jq<E>, T>> a(DynamicOps<T> $$02, T $$1) {
        return this.b.listOf().decode($$02, $$1).flatMap($$0 -> {
            ArrayList<jm.a> $$1 = new ArrayList<jm.a>();
            for (jm $$2 : (List)$$0.getFirst()) {
                if ($$2 instanceof jm.a) {
                    jm.a $$3 = (jm.a)$$2;
                    $$1.add($$3);
                    continue;
                }
                return DataResult.error(() -> "Can't decode element " + String.valueOf($$2) + " without registry");
            }
            return DataResult.success((Object)new Pair(jq.a($$1), $$0.getSecond()));
        });
    }

    private <T> DataResult<T> b(jq<E> $$0, DynamicOps<T> $$1, T $$2) {
        return this.c.encode($$0.a().toList(), $$1, $$2);
    }

    public /* synthetic */ DataResult encode(Object object, DynamicOps dynamicOps, Object object2) {
        return this.a((jq)object, dynamicOps, object2);
    }
}

