/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public class kb {
    public static <E> Codec<jq<E>> a(akq<? extends jz<E>> $$0, Codec<E> $$1) {
        return kb.a($$0, $$1, false);
    }

    public static <E> Codec<jq<E>> a(akq<? extends jz<E>> $$0, Codec<E> $$1, boolean $$2) {
        return akl.a($$0, akn.a($$0, $$1), $$2);
    }

    public static <E> Codec<jq<E>> a(akq<? extends jz<E>> $$0) {
        return kb.a($$0, false);
    }

    public static <E> Codec<jq<E>> a(akq<? extends jz<E>> $$0, boolean $$1) {
        return akl.a($$0, ako.a($$0), $$1);
    }
}

