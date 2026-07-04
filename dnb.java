/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import java.util.Map;

public class dnb
extends deu {
    public static final MapCodec<dnb> c = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)dnb$a.b.fieldOf("kind").forGetter(deu::b), dnb.u()).apply((Applicative)$$0, dnb::new));
    public static final int d = dui.a();
    private static final int b = d + 1;
    public static final duc e = dts.ba;
    protected static final exv f = dfy.a(4.0, 0.0, 4.0, 12.0, 8.0, 12.0);
    protected static final exv g = dfy.a(3.0, 0.0, 3.0, 13.0, 8.0, 13.0);

    public MapCodec<? extends dnb> a() {
        return c;
    }

    protected dnb(a $$0, dtb.d $$1) {
        super($$0, $$1);
        this.k((dtc)this.o().a(e, 0));
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        if (this.b() == dnb$b.h) {
            return g;
        }
        return f;
    }

    @Override
    protected exv f(dtc $$0, dcc $$1, jd $$2) {
        return exs.a();
    }

    @Override
    public dtc a(cyd $$0) {
        return (dtc)super.a($$0).a(e, dui.a($$0.i()));
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        return (dtc)$$0.a(e, $$1.a($$0.c(e), b));
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        return (dtc)$$0.a(e, $$1.a($$0.c(e), b));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        super.a($$0);
        $$0.a(new duf[]{e});
    }

    public static interface a
    extends azk {
        public static final Map<String, a> a = new Object2ObjectArrayMap();
        public static final Codec<a> b = Codec.stringResolver(azk::c, a::get);
    }

    public static final class b
    extends Enum<b>
    implements a {
        public static final /* enum */ b c = new b("skeleton");
        public static final /* enum */ b d = new b("wither_skeleton");
        public static final /* enum */ b e = new b("player");
        public static final /* enum */ b f = new b("zombie");
        public static final /* enum */ b g = new b("creeper");
        public static final /* enum */ b h = new b("piglin");
        public static final /* enum */ b i = new b("dragon");
        private final String j;
        private static final /* synthetic */ b[] k;

        public static b[] values() {
            return (b[])k.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private b(String $$0) {
            this.j = $$0;
            a.put($$0, this);
        }

        @Override
        public String c() {
            return this.j;
        }

        private static /* synthetic */ b[] a() {
            return new b[]{c, d, e, f, g, h, i};
        }

        static {
            k = dnb$b.a();
        }
    }
}

