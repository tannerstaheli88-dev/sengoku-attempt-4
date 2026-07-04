/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import org.slf4j.Logger;

public abstract class eql {
    private static final Logger a = LogUtils.getLogger();
    private boolean b;

    public abstract ub a(ub var1, jo.a var2);

    public void c() {
        this.a(true);
    }

    public void a(boolean $$0) {
        this.b = $$0;
    }

    public boolean d() {
        return this.b;
    }

    public void a(File $$0, jo.a $$1) {
        if (!this.d()) {
            return;
        }
        ub $$2 = new ub();
        $$2.a("data", this.a(new ub(), $$1));
        uq.e($$2);
        try {
            uo.a($$2, $$0.toPath());
        }
        catch (IOException $$3) {
            a.error("Could not save data {}", (Object)this, (Object)$$3);
        }
        this.a(false);
    }

    public record a<T extends eql>(Supplier<T> a, BiFunction<ub, jo.a, T> b, azw c) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "constructor;deserializer;type", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "constructor;deserializer;type", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "constructor;deserializer;type", "a", "b", "c"}, this, $$0);
        }
    }
}

