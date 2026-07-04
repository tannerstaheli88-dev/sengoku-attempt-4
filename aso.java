/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.regex.Pattern;

public final class aso
extends Record {
    private final List<a> b;
    private static final Pattern c = Pattern.compile("[-_a-zA-Z0-9.]+");
    private static final Codec<aso> d = RecordCodecBuilder.create($$0 -> $$0.group((App)aso$a.c.listOf().fieldOf("entries").forGetter(aso::a)).apply((Applicative)$$0, aso::new));
    public static final ate<aso> a = ate.a("overlays", d);

    public aso(List<a> $$0) {
        this.b = $$0;
    }

    private static DataResult<String> a(String $$0) {
        if (!c.matcher($$0).matches()) {
            return DataResult.error(() -> $$0 + " is not accepted directory name");
        }
        return DataResult.success((Object)$$0);
    }

    public List<String> a(int $$0) {
        return this.b.stream().filter($$1 -> $$1.a($$0)).map(a::b).toList();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aso.class, "overlays", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aso.class, "overlays", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aso.class, "overlays", "b"}, this, $$0);
    }

    public List<a> a() {
        return this.b;
    }

    public record a(ayg<Integer> a, String b) {
        static final Codec<a> c = RecordCodecBuilder.create($$0 -> $$0.group((App)ayg.a(Codec.INT).fieldOf("formats").forGetter(a::a), (App)Codec.STRING.validate(aso::a).fieldOf("directory").forGetter(a::b)).apply((Applicative)$$0, a::new));

        public boolean a(int $$0) {
            return this.a.a($$0);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "format;overlay", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "format;overlay", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "format;overlay", "a", "b"}, this, $$0);
        }
    }
}

