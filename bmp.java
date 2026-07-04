/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 */
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public record bmp<T>(bmh<StringReader> a, bmf<T> b) {
    public Optional<T> a(bmk<StringReader> $$0) {
        return $$0.a(this.b);
    }

    public T a(StringReader $$02) throws CommandSyntaxException {
        Object r2;
        bmi.a<StringReader> $$12 = new bmi.a<StringReader>();
        bmt $$2 = new bmt(this.a(), $$12, $$02);
        Optional<T> $$3 = this.a($$2);
        if ($$3.isPresent()) {
            return $$3.get();
        }
        List $$4 = $$12.a().stream().mapMulti(($$0, $$1) -> {
            Object $$2 = $$0.c();
            if ($$2 instanceof Exception) {
                Exception $$3 = (Exception)$$2;
                $$1.accept($$3);
            }
        }).toList();
        for (Exception $$5 : $$4) {
            if (!($$5 instanceof CommandSyntaxException)) continue;
            CommandSyntaxException $$6 = (CommandSyntaxException)((Object)$$5);
            throw $$6;
        }
        if ($$4.size() == 1 && (r2 = $$4.get(0)) instanceof RuntimeException) {
            RuntimeException $$7 = (RuntimeException)r2;
            throw $$7;
        }
        throw new IllegalStateException("Failed to parse: " + $$12.a().stream().map(bmj::toString).collect(Collectors.joining(", ")));
    }

    public CompletableFuture<Suggestions> a(SuggestionsBuilder $$0) {
        StringReader $$1 = new StringReader($$0.getInput());
        $$1.setCursor($$0.getStart());
        bmi.a<StringReader> $$2 = new bmi.a<StringReader>();
        bmt $$3 = new bmt(this.a(), $$2, $$1);
        this.a($$3);
        List<bmj<StringReader>> $$4 = $$2.a();
        if ($$4.isEmpty()) {
            return $$0.buildFuture();
        }
        SuggestionsBuilder $$5 = $$0.createOffset($$2.b());
        for (bmj<StringReader> $$6 : $$4) {
            bmn<StringReader> bmn2 = $$6.b();
            if (bmn2 instanceof bms) {
                bms $$7 = (bms)bmn2;
                ey.a($$7.a(), $$5);
                continue;
            }
            ey.b($$6.b().possibleValues($$3), $$5);
        }
        return $$5.buildFuture();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{bmp.class, "rules;top", "a", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{bmp.class, "rules;top", "a", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{bmp.class, "rules;top", "a", "b"}, this, $$0);
    }
}

