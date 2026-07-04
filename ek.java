/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonNull
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  com.mojang.brigadier.ImmutableStringReader
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  javax.annotation.Nullable
 */
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.Function;
import javax.annotation.Nullable;

public final class ek
extends Record {
    @Nullable
    private final Float c;
    @Nullable
    private final Float d;
    public static final ek a = new ek(null, null);
    public static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("argument.range.ints"));

    public ek(@Nullable Float $$0, @Nullable Float $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    public static ek a(float $$0) {
        return new ek(Float.valueOf($$0), Float.valueOf($$0));
    }

    public static ek a(float $$0, float $$1) {
        return new ek(Float.valueOf($$0), Float.valueOf($$1));
    }

    public static ek b(float $$0) {
        return new ek(Float.valueOf($$0), null);
    }

    public static ek c(float $$0) {
        return new ek(null, Float.valueOf($$0));
    }

    public boolean d(float $$0) {
        if (this.c != null && this.d != null && this.c.floatValue() > this.d.floatValue() && this.c.floatValue() > $$0 && this.d.floatValue() < $$0) {
            return false;
        }
        if (this.c != null && this.c.floatValue() > $$0) {
            return false;
        }
        return this.d == null || !(this.d.floatValue() < $$0);
    }

    public boolean a(double $$0) {
        if (this.c != null && this.d != null && this.c.floatValue() > this.d.floatValue() && (double)(this.c.floatValue() * this.c.floatValue()) > $$0 && (double)(this.d.floatValue() * this.d.floatValue()) < $$0) {
            return false;
        }
        if (this.c != null && (double)(this.c.floatValue() * this.c.floatValue()) > $$0) {
            return false;
        }
        return this.d == null || !((double)(this.d.floatValue() * this.d.floatValue()) < $$0);
    }

    public JsonElement a() {
        if (this == a) {
            return JsonNull.INSTANCE;
        }
        if (this.c != null && this.d != null && this.c.equals(this.d)) {
            return new JsonPrimitive((Number)this.c);
        }
        JsonObject $$0 = new JsonObject();
        if (this.c != null) {
            $$0.addProperty("min", (Number)this.c);
        }
        if (this.d != null) {
            $$0.addProperty("max", (Number)this.c);
        }
        return $$0;
    }

    public static ek a(@Nullable JsonElement $$0) {
        if ($$0 == null || $$0.isJsonNull()) {
            return a;
        }
        if (aye.b($$0)) {
            float $$1 = aye.e($$0, "value");
            return new ek(Float.valueOf($$1), Float.valueOf($$1));
        }
        JsonObject $$2 = aye.m($$0, "value");
        Float $$3 = $$2.has("min") ? Float.valueOf(aye.m($$2, "min")) : null;
        Float $$4 = $$2.has("max") ? Float.valueOf(aye.m($$2, "max")) : null;
        return new ek($$3, $$4);
    }

    public static ek a(StringReader $$02, boolean $$1) throws CommandSyntaxException {
        return ek.a($$02, $$1, $$0 -> $$0);
    }

    public static ek a(StringReader $$0, boolean $$1, Function<Float, Float> $$2) throws CommandSyntaxException {
        Float $$6;
        if (!$$0.canRead()) {
            throw dh.a.createWithContext((ImmutableStringReader)$$0);
        }
        int $$3 = $$0.getCursor();
        Float $$4 = ek.a(ek.b($$0, $$1), $$2);
        if ($$0.canRead(2) && $$0.peek() == '.' && $$0.peek(1) == '.') {
            $$0.skip();
            $$0.skip();
            Float $$5 = ek.a(ek.b($$0, $$1), $$2);
            if ($$4 == null && $$5 == null) {
                $$0.setCursor($$3);
                throw dh.a.createWithContext((ImmutableStringReader)$$0);
            }
        } else {
            if (!$$1 && $$0.canRead() && $$0.peek() == '.') {
                $$0.setCursor($$3);
                throw b.createWithContext((ImmutableStringReader)$$0);
            }
            $$6 = $$4;
        }
        if ($$4 == null && $$6 == null) {
            $$0.setCursor($$3);
            throw dh.a.createWithContext((ImmutableStringReader)$$0);
        }
        return new ek($$4, $$6);
    }

    @Nullable
    private static Float b(StringReader $$0, boolean $$1) throws CommandSyntaxException {
        int $$2 = $$0.getCursor();
        while ($$0.canRead() && ek.c($$0, $$1)) {
            $$0.skip();
        }
        String $$3 = $$0.getString().substring($$2, $$0.getCursor());
        if ($$3.isEmpty()) {
            return null;
        }
        try {
            return Float.valueOf(Float.parseFloat($$3));
        }
        catch (NumberFormatException $$4) {
            if ($$1) {
                throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerInvalidDouble().createWithContext((ImmutableStringReader)$$0, (Object)$$3);
            }
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.readerInvalidInt().createWithContext((ImmutableStringReader)$$0, (Object)$$3);
        }
    }

    private static boolean c(StringReader $$0, boolean $$1) {
        char $$2 = $$0.peek();
        if ($$2 >= '0' && $$2 <= '9' || $$2 == '-') {
            return true;
        }
        if ($$1 && $$2 == '.') {
            return !$$0.canRead(2) || $$0.peek(1) != '.';
        }
        return false;
    }

    @Nullable
    private static Float a(@Nullable Float $$0, Function<Float, Float> $$1) {
        return $$0 == null ? null : $$1.apply($$0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ek.class, "min;max", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ek.class, "min;max", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ek.class, "min;max", "c", "d"}, this, $$0);
    }

    @Nullable
    public Float b() {
        return this.c;
    }

    @Nullable
    public Float c() {
        return this.d;
    }
}

