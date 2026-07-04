/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public interface erp {
    public static final ero<cxo> a = new ero<cxo>(){

        @Override
        public kp<cxo> a() {
            return kq.ab;
        }

        @Override
        public Stream<cuq> a(cxo $$0) {
            return $$0.b();
        }

        public cxo c() {
            return cxo.a;
        }

        @Override
        public cxo a(cxo $$0, Stream<cuq> $$1) {
            return cxo.a($$1.toList());
        }

        @Override
        public /* synthetic */ Object b() {
            return this.c();
        }
    };
    public static final ero<cxf> b = new ero<cxf>(){

        @Override
        public kp<cxf> a() {
            return kq.F;
        }

        public cxf c() {
            return cxf.a;
        }

        @Override
        public Stream<cuq> a(cxf $$0) {
            return $$0.a();
        }

        @Override
        public cxf a(cxf $$0, Stream<cuq> $$1) {
            cxf.a $$2 = new cxf.a($$0).a();
            $$1.forEach($$2::a);
            return $$2.d();
        }

        @Override
        public /* synthetic */ Object b() {
            return this.c();
        }
    };
    public static final ero<cxg> c = new ero<cxg>(){

        @Override
        public kp<cxg> a() {
            return kq.E;
        }

        public cxg c() {
            return cxg.a;
        }

        @Override
        public Stream<cuq> a(cxg $$0) {
            return $$0.a().stream();
        }

        @Override
        public cxg a(cxg $$0, Stream<cuq> $$1) {
            return cxg.a($$1.toList());
        }

        @Override
        public /* synthetic */ Object b() {
            return this.c();
        }
    };
    public static final Map<kp<?>, ero<?>> d = Stream.of(a, b, c).collect(Collectors.toMap(ero::a, $$0 -> $$0));
    public static final Codec<ero<?>> e = lt.aq.r().comapFlatMap($$0 -> {
        ero<?> $$1 = d.get($$0);
        return $$1 != null ? DataResult.success($$1) : DataResult.error(() -> "No items in component");
    }, ero::a);
}

