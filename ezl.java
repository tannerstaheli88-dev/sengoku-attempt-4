/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.Function;

public interface ezl {
    public float getAdvance();

    default public float a(boolean $$0) {
        return this.getAdvance() + ($$0 ? this.a() : 0.0f);
    }

    default public float a() {
        return 1.0f;
    }

    default public float b() {
        return 1.0f;
    }

    public flh bake(Function<ezn, flh> var1);

    public static interface a
    extends ezl {
        @Override
        default public flh bake(Function<ezn, flh> $$0) {
            return fli.a;
        }
    }
}

