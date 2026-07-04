/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public interface eno<P extends enn> {
    public static final eno<emq> a = eno.a("always_true", emq.a);
    public static final eno<emv> b = eno.a("block_match", emv.a);
    public static final eno<emx> c = eno.a("blockstate_match", emx.a);
    public static final eno<env> d = eno.a("tag_match", env.a);
    public static final eno<enk> e = eno.a("random_block_match", enk.a);
    public static final eno<enl> f = eno.a("random_blockstate_match", enl.a);

    public MapCodec<P> codec();

    public static <P extends enn> eno<P> a(String $$0, MapCodec<P> $$1) {
        return jz.a(lt.m, $$0, () -> $$1);
    }
}

