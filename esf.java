/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;

public class esf {
    public static final Codec<esh> a = lt.D.r().dispatch(esh::a, esi::a);
    public static final esi b = esf.a("empty", esc.a);
    public static final esi c = esf.a("item", ese.a);
    public static final esi d = esf.a("loot_table", esk.a);
    public static final esi e = esf.a("dynamic", esb.a);
    public static final esi f = esf.a("tag", esm.a);
    public static final esi g = esf.a("alternatives", ery.a);
    public static final esi h = esf.a("sequence", esl.a);
    public static final esi i = esf.a("group", esd.a);

    private static esi a(String $$0, MapCodec<? extends esh> $$1) {
        return jz.a(lt.D, akr.b($$0), new esi($$1));
    }
}

