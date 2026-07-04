/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;

public interface ens<P extends enq> {
    public static final Codec<enq> a = lt.af.r().dispatch("processor_type", enq::a, ens::codec);
    public static final Codec<enr> b = a.listOf().xmap(enr::new, enr::a);
    public static final Codec<enr> c = Codec.withAlternative((Codec)b.fieldOf("processors").codec(), b);
    public static final Codec<jm<enr>> d = akn.a(lu.aS, c);
    public static final ens<emu> e = ens.a("block_ignore", emu.a);
    public static final ens<emw> f = ens.a("block_rot", emw.a);
    public static final ens<emz> g = ens.a("gravity", emz.a);
    public static final ens<ena> h = ens.a("jigsaw_replacement", ena.a);
    public static final ens<enm> i = ens.a("rule", enm.a);
    public static final ens<ene> j = ens.a("nop", ene.a);
    public static final ens<emt> k = ens.a("block_age", emt.a);
    public static final ens<ems> l = ens.a("blackstone_replace", ems.a);
    public static final ens<enb> m = ens.a("lava_submerged_block", enb.a);
    public static final ens<enj> n = ens.a("protected_blocks", enj.b);
    public static final ens<emy> o = ens.a("capped", emy.a);

    public MapCodec<P> codec();

    public static <P extends enq> ens<P> a(String $$0, MapCodec<P> $$1) {
        return jz.a(lt.af, $$0, () -> $$1);
    }
}

