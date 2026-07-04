/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 */
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.stream.Stream;

public interface bmu {
    public static bmo<StringReader> a(String $$0) {
        return new b($$0);
    }

    public static bmo<StringReader> a(char $$0) {
        return new a($$0);
    }

    public static final class b
    extends Record
    implements bmo<StringReader> {
        private final String a;

        public b(String $$0) {
            this.a = $$0;
        }

        @Override
        public boolean a(bmk<StringReader> $$02, bmm $$1, bmg $$2) {
            $$02.b().skipWhitespace();
            int $$3 = $$02.c();
            String $$4 = $$02.b().readUnquotedString();
            if (!$$4.equals(this.a)) {
                $$02.a().a($$3, (bmk<S> $$0) -> Stream.of(this.a), (Object)CommandSyntaxException.BUILT_IN_EXCEPTIONS.literalIncorrect().create((Object)this.a));
                return false;
            }
            return true;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "value", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "value", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "value", "a"}, this, $$0);
        }

        public String c() {
            return this.a;
        }
    }

    public static final class a
    extends Record
    implements bmo<StringReader> {
        private final char a;

        public a(char $$0) {
            this.a = $$0;
        }

        @Override
        public boolean a(bmk<StringReader> $$02, bmm $$1, bmg $$2) {
            $$02.b().skipWhitespace();
            int $$3 = $$02.c();
            if (!$$02.b().canRead() || $$02.b().read() != this.a) {
                $$02.a().a($$3, (bmk<S> $$0) -> Stream.of(String.valueOf(this.a)), (Object)CommandSyntaxException.BUILT_IN_EXCEPTIONS.literalIncorrect().create((Object)Character.valueOf(this.a)));
                return false;
            }
            return true;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "value", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "value", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "value", "a"}, this, $$0);
        }

        public char c() {
            return this.a;
        }
    }
}

