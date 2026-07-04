/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 */
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;

public class eon
extends eos<a> {
    protected eon(dvl $$0) {
        super(ddf.b, $$0, new a((Long2ObjectOpenHashMap<dvd>)new Long2ObjectOpenHashMap()));
    }

    @Override
    protected int a(long $$0) {
        long $$1 = kf.e($$0);
        dvd $$2 = this.a($$1, false);
        if ($$2 == null) {
            return 0;
        }
        return $$2.a(kf.b(jd.a($$0)), kf.b(jd.b($$0)), kf.b(jd.c($$0)));
    }

    protected static final class a
    extends eop<a> {
        public a(Long2ObjectOpenHashMap<dvd> $$0) {
            super($$0);
        }

        public a a() {
            return new a((Long2ObjectOpenHashMap<dvd>)this.a.clone());
        }

        @Override
        public /* synthetic */ eop b() {
            return this.a();
        }
    }
}

