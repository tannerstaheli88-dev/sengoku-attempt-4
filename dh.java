/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.ImmutableStringReader
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.exceptions.BuiltInExceptionProvider
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.BuiltInExceptionProvider;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

public interface dh<T extends Number> {
    public static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("argument.range.empty"));
    public static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("argument.range.swapped"));

    public Optional<T> a();

    public Optional<T> b();

    default public boolean c() {
        return this.a().isEmpty() && this.b().isEmpty();
    }

    default public Optional<T> d() {
        Optional<T> $$1;
        Optional<T> $$0 = this.a();
        return $$0.equals($$1 = this.b()) ? $$0 : Optional.empty();
    }

    public static <T extends Number, R extends dh<T>> Codec<R> a(Codec<T> $$02, a<T, R> $$1) {
        Codec $$22 = RecordCodecBuilder.create($$2 -> $$2.group((App)$$02.optionalFieldOf("min").forGetter(dh::a), (App)$$02.optionalFieldOf("max").forGetter(dh::b)).apply((Applicative)$$2, $$1::create));
        return Codec.either((Codec)$$22, $$02).xmap($$12 -> (dh)$$12.map($$0 -> $$0, $$1 -> $$1.create(Optional.of($$1), Optional.of($$1))), $$0 -> {
            Optional $$1 = $$0.d();
            return $$1.isPresent() ? Either.right((Object)((Number)$$1.get())) : Either.left((Object)$$0);
        });
    }

    public static <T extends Number, R extends dh<T>> R a(StringReader $$0, b<T, R> $$1, Function<String, T> $$2, Supplier<DynamicCommandExceptionType> $$3, Function<T, T> $$4) throws CommandSyntaxException {
        if (!$$0.canRead()) {
            throw a.createWithContext((ImmutableStringReader)$$0);
        }
        int $$5 = $$0.getCursor();
        try {
            Optional<T> $$8;
            Optional<T> $$6 = dh.a($$0, $$2, $$3).map($$4);
            if ($$0.canRead(2) && $$0.peek() == '.' && $$0.peek(1) == '.') {
                $$0.skip();
                $$0.skip();
                Optional<T> $$7 = dh.a($$0, $$2, $$3).map($$4);
                if ($$6.isEmpty() && $$7.isEmpty()) {
                    throw a.createWithContext((ImmutableStringReader)$$0);
                }
            } else {
                $$8 = $$6;
            }
            if ($$6.isEmpty() && $$8.isEmpty()) {
                throw a.createWithContext((ImmutableStringReader)$$0);
            }
            return $$1.create($$0, $$6, $$8);
        }
        catch (CommandSyntaxException $$9) {
            $$0.setCursor($$5);
            throw new CommandSyntaxException($$9.getType(), $$9.getRawMessage(), $$9.getInput(), $$5);
        }
    }

    private static <T extends Number> Optional<T> a(StringReader $$0, Function<String, T> $$1, Supplier<DynamicCommandExceptionType> $$2) throws CommandSyntaxException {
        int $$3 = $$0.getCursor();
        while ($$0.canRead() && dh.a($$0)) {
            $$0.skip();
        }
        String $$4 = $$0.getString().substring($$3, $$0.getCursor());
        if ($$4.isEmpty()) {
            return Optional.empty();
        }
        try {
            return Optional.of((Number)$$1.apply($$4));
        }
        catch (NumberFormatException $$5) {
            throw $$2.get().createWithContext((ImmutableStringReader)$$0, (Object)$$4);
        }
    }

    private static boolean a(StringReader $$0) {
        char $$1 = $$0.peek();
        if ($$1 >= '0' && $$1 <= '9' || $$1 == '-') {
            return true;
        }
        if ($$1 == '.') {
            return !$$0.canRead(2) || $$0.peek(1) != '.';
        }
        return false;
    }

    @FunctionalInterface
    public static interface a<T extends Number, R extends dh<T>> {
        public R create(Optional<T> var1, Optional<T> var2);
    }

    @FunctionalInterface
    public static interface b<T extends Number, R extends dh<T>> {
        public R create(StringReader var1, Optional<T> var2, Optional<T> var3) throws CommandSyntaxException;
    }

    public static final class c
    extends Record
    implements dh<Double> {
        private final Optional<Double> e;
        private final Optional<Double> f;
        private final Optional<Double> g;
        private final Optional<Double> h;
        public static final c c = new c(Optional.empty(), Optional.empty());
        public static final Codec<c> d = dh.a(Codec.DOUBLE, c::new);

        private c(Optional<Double> $$0, Optional<Double> $$1) {
            this($$0, $$1, dh$c.a($$0), dh$c.a($$1));
        }

        public c(Optional<Double> $$0, Optional<Double> $$1, Optional<Double> $$2, Optional<Double> $$3) {
            this.e = $$0;
            this.f = $$1;
            this.g = $$2;
            this.h = $$3;
        }

        private static c a(StringReader $$0, Optional<Double> $$1, Optional<Double> $$2) throws CommandSyntaxException {
            if ($$1.isPresent() && $$2.isPresent() && $$1.get() > $$2.get()) {
                throw b.createWithContext((ImmutableStringReader)$$0);
            }
            return new c($$1, $$2);
        }

        private static Optional<Double> a(Optional<Double> $$02) {
            return $$02.map($$0 -> $$0 * $$0);
        }

        public static c a(double $$0) {
            return new c(Optional.of($$0), Optional.of($$0));
        }

        public static c a(double $$0, double $$1) {
            return new c(Optional.of($$0), Optional.of($$1));
        }

        public static c b(double $$0) {
            return new c(Optional.of($$0), Optional.empty());
        }

        public static c c(double $$0) {
            return new c(Optional.empty(), Optional.of($$0));
        }

        public boolean d(double $$0) {
            if (this.e.isPresent() && this.e.get() > $$0) {
                return false;
            }
            return this.f.isEmpty() || !(this.f.get() < $$0);
        }

        public boolean e(double $$0) {
            if (this.g.isPresent() && this.g.get() > $$0) {
                return false;
            }
            return this.h.isEmpty() || !(this.h.get() < $$0);
        }

        public static c a(StringReader $$02) throws CommandSyntaxException {
            return dh$c.a($$02, (Double $$0) -> $$0);
        }

        public static c a(StringReader $$0, Function<Double, Double> $$1) throws CommandSyntaxException {
            return dh.a($$0, c::a, Double::parseDouble, () -> ((BuiltInExceptionProvider)CommandSyntaxException.BUILT_IN_EXCEPTIONS).readerInvalidDouble(), $$1);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "min;max;minSq;maxSq", "e", "f", "g", "h"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "min;max;minSq;maxSq", "e", "f", "g", "h"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "min;max;minSq;maxSq", "e", "f", "g", "h"}, this, $$0);
        }

        @Override
        public Optional<Double> a() {
            return this.e;
        }

        @Override
        public Optional<Double> b() {
            return this.f;
        }

        public Optional<Double> e() {
            return this.g;
        }

        public Optional<Double> f() {
            return this.h;
        }
    }

    public static final class d
    extends Record
    implements dh<Integer> {
        private final Optional<Integer> e;
        private final Optional<Integer> f;
        private final Optional<Long> g;
        private final Optional<Long> h;
        public static final d c = new d(Optional.empty(), Optional.empty());
        public static final Codec<d> d = dh.a(Codec.INT, d::new);

        private d(Optional<Integer> $$02, Optional<Integer> $$1) {
            this($$02, $$1, $$02.map($$0 -> $$0.longValue() * $$0.longValue()), dh$d.a($$1));
        }

        public d(Optional<Integer> $$0, Optional<Integer> $$1, Optional<Long> $$2, Optional<Long> $$3) {
            this.e = $$0;
            this.f = $$1;
            this.g = $$2;
            this.h = $$3;
        }

        private static d a(StringReader $$0, Optional<Integer> $$1, Optional<Integer> $$2) throws CommandSyntaxException {
            if ($$1.isPresent() && $$2.isPresent() && $$1.get() > $$2.get()) {
                throw b.createWithContext((ImmutableStringReader)$$0);
            }
            return new d($$1, $$2);
        }

        private static Optional<Long> a(Optional<Integer> $$02) {
            return $$02.map($$0 -> $$0.longValue() * $$0.longValue());
        }

        public static d a(int $$0) {
            return new d(Optional.of($$0), Optional.of($$0));
        }

        public static d a(int $$0, int $$1) {
            return new d(Optional.of($$0), Optional.of($$1));
        }

        public static d b(int $$0) {
            return new d(Optional.of($$0), Optional.empty());
        }

        public static d c(int $$0) {
            return new d(Optional.empty(), Optional.of($$0));
        }

        public boolean d(int $$0) {
            if (this.e.isPresent() && this.e.get() > $$0) {
                return false;
            }
            return this.f.isEmpty() || this.f.get() >= $$0;
        }

        public boolean a(long $$0) {
            if (this.g.isPresent() && this.g.get() > $$0) {
                return false;
            }
            return this.h.isEmpty() || this.h.get() >= $$0;
        }

        public static d a(StringReader $$02) throws CommandSyntaxException {
            return dh$d.a($$02, (Integer $$0) -> $$0);
        }

        public static d a(StringReader $$0, Function<Integer, Integer> $$1) throws CommandSyntaxException {
            return dh.a($$0, d::a, Integer::parseInt, () -> ((BuiltInExceptionProvider)CommandSyntaxException.BUILT_IN_EXCEPTIONS).readerInvalidInt(), $$1);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{d.class, "min;max;minSq;maxSq", "e", "f", "g", "h"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{d.class, "min;max;minSq;maxSq", "e", "f", "g", "h"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{d.class, "min;max;minSq;maxSq", "e", "f", "g", "h"}, this, $$0);
        }

        @Override
        public Optional<Integer> a() {
            return this.e;
        }

        @Override
        public Optional<Integer> b() {
            return this.f;
        }

        public Optional<Long> e() {
            return this.g;
        }

        public Optional<Long> f() {
            return this.h;
        }
    }
}

