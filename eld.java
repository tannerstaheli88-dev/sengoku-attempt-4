/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Stream;

public interface eld {
    public static final Codec<eld> b = lt.ah.r().dispatch(eld::b, Function.identity());

    public void a(ayw var1, BiConsumer<akq<elb>, akq<elb>> var2);

    public Stream<akq<elb>> a();

    public static elc a(String $$0, String $$1) {
        return eld.a(qx.a($$0), qx.a($$1));
    }

    public static elc a(akq<elb> $$0, akq<elb> $$1) {
        return new elc($$0, $$1);
    }

    public static elg a(String $$0, bpb<String> $$12) {
        bpb.a $$2 = bpb.a();
        $$12.e().forEach($$1 -> $$2.a(qx.a((String)$$1.b()), $$1.a().a()));
        return eld.a(qx.a($$0), $$2.a());
    }

    public static elg a(akq<elb> $$0, bpb<akq<elb>> $$1) {
        return new elg($$0, $$1);
    }

    public static elh a(bpb<List<eld>> $$0) {
        return new elh($$0);
    }

    public MapCodec<? extends eld> b();
}

