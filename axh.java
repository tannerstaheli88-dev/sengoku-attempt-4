/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Locale;

public final class axh
extends Record {
    private final int b;
    private static final String c = "#";
    public static final Codec<axh> a = Codec.STRING.comapFlatMap($$0 -> {
        if (!$$0.startsWith(c)) {
            return DataResult.error(() -> "Not a color code: " + $$0);
        }
        try {
            int $$1 = (int)Long.parseLong($$0.substring(1), 16);
            return DataResult.success((Object)new axh($$1));
        }
        catch (NumberFormatException $$2) {
            return DataResult.error(() -> "Exception parsing color code: " + $$2.getMessage());
        }
    }, axh::b);

    public axh(int $$0) {
        this.b = $$0;
    }

    private String b() {
        return String.format(Locale.ROOT, "#%08X", this.b);
    }

    @Override
    public String toString() {
        return this.b();
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{axh.class, "rgba", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{axh.class, "rgba", "b"}, this, $$0);
    }

    public int a() {
        return this.b;
    }
}

