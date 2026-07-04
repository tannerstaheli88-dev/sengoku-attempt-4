/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;

public class etl
extends ete {
    public static final MapCodec<etl> a = RecordCodecBuilder.mapCodec($$02 -> etl.a($$02).and($$02.group((App)dpy.b.fieldOf("patterns").forGetter($$0 -> $$0.b), (App)Codec.BOOL.fieldOf("append").forGetter($$0 -> $$0.c))).apply((Applicative)$$02, etl::new));
    private final dpy b;
    private final boolean c;

    etl(List<evc> $$0, dpy $$1, boolean $$2) {
        super($$0);
        this.b = $$1;
        this.c = $$2;
    }

    @Override
    protected cuq a(cuq $$02, err $$12) {
        if (this.c) {
            $$02.a(kq.Y, dpy.a, this.b, ($$0, $$1) -> new dpy.a().a((dpy)$$0).a((dpy)$$1).a());
        } else {
            $$02.b(kq.Y, this.b);
        }
        return $$02;
    }

    public etg<etl> b() {
        return eth.E;
    }

    public static a a(boolean $$0) {
        return new a($$0);
    }

    public static class a
    extends ete.a<a> {
        private final dpy.a a = new dpy.a();
        private final boolean b;

        a(boolean $$0) {
            this.b = $$0;
        }

        protected a a() {
            return this;
        }

        @Override
        public etf b() {
            return new etl(this.g(), this.a.a(), this.b);
        }

        public a a(jm<dpx> $$0, cti $$1) {
            this.a.a($$0, $$1);
            return this;
        }

        @Override
        protected /* synthetic */ ete.a c() {
            return this.a();
        }
    }
}

