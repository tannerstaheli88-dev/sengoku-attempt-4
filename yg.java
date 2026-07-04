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
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public interface yg
extends xa {
    public static final MapCodec<yg> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.STRING.fieldOf("text").forGetter(yg::b)).apply((Applicative)$$0, yg::a));
    public static final xa.a<yg> b = new xa.a<yg>(a, "text");
    public static final yg c = new yg(){

        public String toString() {
            return "empty";
        }

        @Override
        public String b() {
            return "";
        }
    };

    public static yg a(String $$0) {
        return $$0.isEmpty() ? c : new a($$0);
    }

    public String b();

    @Override
    default public xa.a<?> a() {
        return b;
    }

    public static final class a
    extends Record
    implements yg {
        private final String d;

        public a(String $$0) {
            this.d = $$0;
        }

        @Override
        public <T> Optional<T> a(xe.a<T> $$0) {
            return $$0.accept(this.d);
        }

        @Override
        public <T> Optional<T> a(xe.b<T> $$0, xw $$1) {
            return $$0.accept($$1, this.d);
        }

        @Override
        public String toString() {
            return "literal{" + this.d + "}";
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "text", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "text", "d"}, this, $$0);
        }

        @Override
        public String b() {
            return this.d;
        }
    }
}

