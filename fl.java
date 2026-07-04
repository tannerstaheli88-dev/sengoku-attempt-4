/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.brigadier.ImmutableStringReader
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
import com.google.common.collect.Lists;
import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class fl
implements ArgumentType<g> {
    private static final Collection<String> d = Arrays.asList("foo", "foo.bar", "foo[0]", "[0]", "[]", "{foo=bar}");
    public static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("arguments.nbtpath.node.invalid"));
    public static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("arguments.nbtpath.too_deep"));
    public static final DynamicCommandExceptionType c = new DynamicCommandExceptionType($$0 -> wz.b("arguments.nbtpath.nothing_found", $$0));
    static final DynamicCommandExceptionType e = new DynamicCommandExceptionType($$0 -> wz.b("commands.data.modify.expected_list", $$0));
    static final DynamicCommandExceptionType f = new DynamicCommandExceptionType($$0 -> wz.b("commands.data.modify.invalid_index", $$0));
    private static final char g = '[';
    private static final char h = ']';
    private static final char i = '{';
    private static final char j = '}';
    private static final char k = '\"';
    private static final char l = '\'';

    public static fl a() {
        return new fl();
    }

    public static g a(CommandContext<et> $$0, String $$1) {
        return (g)$$0.getArgument($$1, g.class);
    }

    public g a(StringReader $$0) throws CommandSyntaxException {
        ArrayList $$1 = Lists.newArrayList();
        int $$2 = $$0.getCursor();
        Object2IntOpenHashMap $$3 = new Object2IntOpenHashMap();
        boolean $$4 = true;
        while ($$0.canRead() && $$0.peek() != ' ') {
            char $$6;
            h $$5 = fl.a($$0, $$4);
            $$1.add($$5);
            $$3.put((Object)$$5, $$0.getCursor() - $$2);
            $$4 = false;
            if (!$$0.canRead() || ($$6 = $$0.peek()) == ' ' || $$6 == '[' || $$6 == '{') continue;
            $$0.expect('.');
        }
        return new g($$0.getString().substring($$2, $$0.getCursor()), $$1.toArray(new h[0]), (Object2IntMap<h>)$$3);
    }

    private static h a(StringReader $$0, boolean $$1) throws CommandSyntaxException {
        return switch ($$0.peek()) {
            case '{' -> {
                if (!$$1) {
                    throw a.createWithContext((ImmutableStringReader)$$0);
                }
                ub $$2 = new uz($$0).f();
                yield new f($$2);
            }
            case '[' -> {
                $$0.skip();
                char $$3 = $$0.peek();
                if ($$3 == '{') {
                    ub $$4 = new uz($$0).f();
                    $$0.expect(']');
                    yield new d($$4);
                }
                if ($$3 == ']') {
                    $$0.skip();
                    yield fl$a.a;
                }
                int $$5 = $$0.readInt();
                $$0.expect(']');
                yield new c($$5);
            }
            case '\"', '\'' -> fl.a($$0, $$0.readString());
            default -> fl.a($$0, fl.b($$0));
        };
    }

    private static h a(StringReader $$0, String $$1) throws CommandSyntaxException {
        if ($$0.canRead() && $$0.peek() == '{') {
            ub $$2 = new uz($$0).f();
            return new e($$1, $$2);
        }
        return new b($$1);
    }

    private static String b(StringReader $$0) throws CommandSyntaxException {
        int $$1 = $$0.getCursor();
        while ($$0.canRead() && fl.a($$0.peek())) {
            $$0.skip();
        }
        if ($$0.getCursor() == $$1) {
            throw a.createWithContext((ImmutableStringReader)$$0);
        }
        return $$0.getString().substring($$1, $$0.getCursor());
    }

    public Collection<String> getExamples() {
        return d;
    }

    private static boolean a(char $$0) {
        return $$0 != ' ' && $$0 != '\"' && $$0 != '\'' && $$0 != '[' && $$0 != ']' && $$0 != '.' && $$0 != '{' && $$0 != '}';
    }

    static Predicate<uy> a(ub $$0) {
        return $$1 -> uq.a((uy)$$0, $$1, true);
    }

    public /* synthetic */ Object parse(StringReader stringReader) throws CommandSyntaxException {
        return this.a(stringReader);
    }

    public static class g {
        private final String b;
        private final Object2IntMap<h> c;
        private final h[] d;
        public static final Codec<g> a = Codec.STRING.comapFlatMap($$0 -> {
            try {
                g $$1 = new fl().a(new StringReader($$0));
                return DataResult.success((Object)$$1);
            }
            catch (CommandSyntaxException $$2) {
                return DataResult.error(() -> "Failed to parse path " + $$0 + ": " + $$2.getMessage());
            }
        }, g::a);

        public static g a(String $$0) throws CommandSyntaxException {
            return new fl().a(new StringReader($$0));
        }

        public g(String $$0, h[] $$1, Object2IntMap<h> $$2) {
            this.b = $$0;
            this.d = $$1;
            this.c = $$2;
        }

        public List<uy> a(uy $$0) throws CommandSyntaxException {
            List<uy> $$1 = Collections.singletonList($$0);
            for (h $$2 : this.d) {
                if (!($$1 = $$2.a($$1)).isEmpty()) continue;
                throw this.a($$2);
            }
            return $$1;
        }

        public int b(uy $$0) {
            List<uy> $$1 = Collections.singletonList($$0);
            for (h $$2 : this.d) {
                if (!($$1 = $$2.a($$1)).isEmpty()) continue;
                return 0;
            }
            return $$1.size();
        }

        private List<uy> d(uy $$0) throws CommandSyntaxException {
            List<uy> $$1 = Collections.singletonList($$0);
            for (int $$2 = 0; $$2 < this.d.length - 1; ++$$2) {
                h $$3 = this.d[$$2];
                int $$4 = $$2 + 1;
                if (!($$1 = $$3.a($$1, this.d[$$4]::a)).isEmpty()) continue;
                throw this.a($$3);
            }
            return $$1;
        }

        public List<uy> a(uy $$0, Supplier<uy> $$1) throws CommandSyntaxException {
            List<uy> $$2 = this.d($$0);
            h $$3 = this.d[this.d.length - 1];
            return $$3.a($$2, $$1);
        }

        private static int a(List<uy> $$02, Function<uy, Integer> $$12) {
            return $$02.stream().map($$12).reduce(0, ($$0, $$1) -> $$0 + $$1);
        }

        public static boolean a(uy $$0, int $$1) {
            block4: {
                block3: {
                    if ($$1 >= 512) {
                        return true;
                    }
                    if (!($$0 instanceof ub)) break block3;
                    ub $$2 = (ub)$$0;
                    for (String $$3 : $$2.e()) {
                        uy $$4 = $$2.c($$3);
                        if ($$4 == null || !fl$g.a($$4, $$1 + 1)) continue;
                        return true;
                    }
                    break block4;
                }
                if (!($$0 instanceof uh)) break block4;
                uh $$5 = (uh)$$0;
                for (uy $$6 : $$5) {
                    if (!fl$g.a($$6, $$1 + 1)) continue;
                    return true;
                }
            }
            return false;
        }

        public int a(uy $$0, uy $$1) throws CommandSyntaxException {
            if (fl$g.a($$1, this.b())) {
                throw b.create();
            }
            uy $$2 = $$1.d();
            List<uy> $$32 = this.d($$0);
            if ($$32.isEmpty()) {
                return 0;
            }
            h $$4 = this.d[this.d.length - 1];
            MutableBoolean $$5 = new MutableBoolean(false);
            return fl$g.a($$32, (uy $$3) -> $$4.a((uy)$$3, () -> {
                if ($$5.isFalse()) {
                    $$5.setTrue();
                    return $$2;
                }
                return $$2.d();
            }));
        }

        private int b() {
            return this.d.length;
        }

        public int a(int $$0, ub $$1, List<uy> $$2) throws CommandSyntaxException {
            ArrayList<uy> $$3 = new ArrayList<uy>($$2.size());
            for (uy $$4 : $$2) {
                uy $$5 = $$4.d();
                $$3.add($$5);
                if (!fl$g.a($$5, this.b())) continue;
                throw b.create();
            }
            List<uy> $$6 = this.a((uy)$$1, uh::new);
            int $$7 = 0;
            boolean $$8 = false;
            for (uy $$9 : $$6) {
                if (!($$9 instanceof ua)) {
                    throw e.create((Object)$$9);
                }
                ua $$10 = (ua)$$9;
                boolean $$11 = false;
                int $$12 = $$0 < 0 ? $$10.size() + $$0 + 1 : $$0;
                for (uy $$13 : $$3) {
                    try {
                        if (!$$10.b($$12, $$8 ? $$13.d() : $$13)) continue;
                        ++$$12;
                        $$11 = true;
                    }
                    catch (IndexOutOfBoundsException $$14) {
                        throw f.create((Object)$$12);
                    }
                }
                $$8 = true;
                $$7 += $$11 ? 1 : 0;
            }
            return $$7;
        }

        public int c(uy $$0) {
            List<uy> $$1 = Collections.singletonList($$0);
            for (int $$2 = 0; $$2 < this.d.length - 1; ++$$2) {
                $$1 = this.d[$$2].a($$1);
            }
            h $$3 = this.d[this.d.length - 1];
            return fl$g.a($$1, $$3::a);
        }

        private CommandSyntaxException a(h $$0) {
            int $$1 = this.c.getInt((Object)$$0);
            return c.create((Object)this.b.substring(0, $$1));
        }

        public String toString() {
            return this.b;
        }

        public String a() {
            return this.b;
        }
    }

    static interface h {
        public void a(uy var1, List<uy> var2);

        public void a(uy var1, Supplier<uy> var2, List<uy> var3);

        public uy a();

        public int a(uy var1, Supplier<uy> var2);

        public int a(uy var1);

        default public List<uy> a(List<uy> $$0) {
            return this.a($$0, this::a);
        }

        default public List<uy> a(List<uy> $$0, Supplier<uy> $$12) {
            return this.a($$0, (uy $$1, List<uy> $$2) -> this.a((uy)$$1, $$12, (List<uy>)$$2));
        }

        default public List<uy> a(List<uy> $$0, BiConsumer<uy, List<uy>> $$1) {
            ArrayList $$2 = Lists.newArrayList();
            for (uy $$3 : $$0) {
                $$1.accept($$3, $$2);
            }
            return $$2;
        }
    }

    static class f
    implements h {
        private final Predicate<uy> a;

        public f(ub $$0) {
            this.a = fl.a($$0);
        }

        @Override
        public void a(uy $$0, List<uy> $$1) {
            if ($$0 instanceof ub && this.a.test($$0)) {
                $$1.add($$0);
            }
        }

        @Override
        public void a(uy $$0, Supplier<uy> $$1, List<uy> $$2) {
            this.a($$0, $$2);
        }

        @Override
        public uy a() {
            return new ub();
        }

        @Override
        public int a(uy $$0, Supplier<uy> $$1) {
            return 0;
        }

        @Override
        public int a(uy $$0) {
            return 0;
        }
    }

    static class d
    implements h {
        private final ub a;
        private final Predicate<uy> b;

        public d(ub $$0) {
            this.a = $$0;
            this.b = fl.a($$0);
        }

        @Override
        public void a(uy $$0, List<uy> $$1) {
            if ($$0 instanceof uh) {
                uh $$2 = (uh)$$0;
                $$2.stream().filter(this.b).forEach($$1::add);
            }
        }

        @Override
        public void a(uy $$0, Supplier<uy> $$1, List<uy> $$22) {
            MutableBoolean $$3 = new MutableBoolean();
            if ($$0 instanceof uh) {
                uh $$4 = (uh)$$0;
                $$4.stream().filter(this.b).forEach($$2 -> {
                    $$22.add((uy)$$2);
                    $$3.setTrue();
                });
                if ($$3.isFalse()) {
                    ub $$5 = this.a.i();
                    $$4.add($$5);
                    $$22.add($$5);
                }
            }
        }

        @Override
        public uy a() {
            return new uh();
        }

        @Override
        public int a(uy $$0, Supplier<uy> $$1) {
            int $$2 = 0;
            if ($$0 instanceof uh) {
                uh $$3 = (uh)$$0;
                int $$4 = $$3.size();
                if ($$4 == 0) {
                    $$3.add($$1.get());
                    ++$$2;
                } else {
                    for (int $$5 = 0; $$5 < $$4; ++$$5) {
                        uy $$7;
                        uy $$6 = $$3.k($$5);
                        if (!this.b.test($$6) || ($$7 = $$1.get()).equals($$6) || !$$3.a($$5, $$7)) continue;
                        ++$$2;
                    }
                }
            }
            return $$2;
        }

        @Override
        public int a(uy $$0) {
            int $$1 = 0;
            if ($$0 instanceof uh) {
                uh $$2 = (uh)$$0;
                for (int $$3 = $$2.size() - 1; $$3 >= 0; --$$3) {
                    if (!this.b.test($$2.k($$3))) continue;
                    $$2.c($$3);
                    ++$$1;
                }
            }
            return $$1;
        }
    }

    static class a
    implements h {
        public static final a a = new a();

        private a() {
        }

        @Override
        public void a(uy $$0, List<uy> $$1) {
            if ($$0 instanceof ua) {
                $$1.addAll((ua)$$0);
            }
        }

        @Override
        public void a(uy $$0, Supplier<uy> $$1, List<uy> $$2) {
            if ($$0 instanceof ua) {
                ua $$3 = (ua)$$0;
                if ($$3.isEmpty()) {
                    uy $$4 = $$1.get();
                    if ($$3.b(0, $$4)) {
                        $$2.add($$4);
                    }
                } else {
                    $$2.addAll($$3);
                }
            }
        }

        @Override
        public uy a() {
            return new uh();
        }

        @Override
        public int a(uy $$0, Supplier<uy> $$1) {
            if ($$0 instanceof ua) {
                ua $$2 = (ua)$$0;
                int $$3 = $$2.size();
                if ($$3 == 0) {
                    $$2.b(0, $$1.get());
                    return 1;
                }
                uy $$4 = $$1.get();
                int $$5 = $$3 - (int)$$2.stream().filter((Predicate<uy>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, equals(java.lang.Object ), (Luy;)Z)((uy)$$4)).count();
                if ($$5 == 0) {
                    return 0;
                }
                $$2.clear();
                if (!$$2.b(0, $$4)) {
                    return 0;
                }
                for (int $$6 = 1; $$6 < $$3; ++$$6) {
                    $$2.b($$6, $$1.get());
                }
                return $$5;
            }
            return 0;
        }

        @Override
        public int a(uy $$0) {
            ua $$1;
            int $$2;
            if ($$0 instanceof ua && ($$2 = ($$1 = (ua)$$0).size()) > 0) {
                $$1.clear();
                return $$2;
            }
            return 0;
        }
    }

    static class c
    implements h {
        private final int a;

        public c(int $$0) {
            this.a = $$0;
        }

        @Override
        public void a(uy $$0, List<uy> $$1) {
            if ($$0 instanceof ua) {
                int $$4;
                ua $$2 = (ua)$$0;
                int $$3 = $$2.size();
                int n2 = $$4 = this.a < 0 ? $$3 + this.a : this.a;
                if (0 <= $$4 && $$4 < $$3) {
                    $$1.add((uy)$$2.get($$4));
                }
            }
        }

        @Override
        public void a(uy $$0, Supplier<uy> $$1, List<uy> $$2) {
            this.a($$0, $$2);
        }

        @Override
        public uy a() {
            return new uh();
        }

        @Override
        public int a(uy $$0, Supplier<uy> $$1) {
            if ($$0 instanceof ua) {
                int $$4;
                ua $$2 = (ua)$$0;
                int $$3 = $$2.size();
                int n2 = $$4 = this.a < 0 ? $$3 + this.a : this.a;
                if (0 <= $$4 && $$4 < $$3) {
                    uy $$5 = (uy)$$2.get($$4);
                    uy $$6 = $$1.get();
                    if (!$$6.equals($$5) && $$2.a($$4, $$6)) {
                        return 1;
                    }
                }
            }
            return 0;
        }

        @Override
        public int a(uy $$0) {
            if ($$0 instanceof ua) {
                int $$3;
                ua $$1 = (ua)$$0;
                int $$2 = $$1.size();
                int n2 = $$3 = this.a < 0 ? $$2 + this.a : this.a;
                if (0 <= $$3 && $$3 < $$2) {
                    $$1.c($$3);
                    return 1;
                }
            }
            return 0;
        }
    }

    static class e
    implements h {
        private final String a;
        private final ub b;
        private final Predicate<uy> c;

        public e(String $$0, ub $$1) {
            this.a = $$0;
            this.b = $$1;
            this.c = fl.a($$1);
        }

        @Override
        public void a(uy $$0, List<uy> $$1) {
            uy $$2;
            if ($$0 instanceof ub && this.c.test($$2 = ((ub)$$0).c(this.a))) {
                $$1.add($$2);
            }
        }

        @Override
        public void a(uy $$0, Supplier<uy> $$1, List<uy> $$2) {
            if ($$0 instanceof ub) {
                ub $$3 = (ub)$$0;
                uy $$4 = $$3.c(this.a);
                if ($$4 == null) {
                    $$4 = this.b.i();
                    $$3.a(this.a, $$4);
                    $$2.add($$4);
                } else if (this.c.test($$4)) {
                    $$2.add($$4);
                }
            }
        }

        @Override
        public uy a() {
            return new ub();
        }

        @Override
        public int a(uy $$0, Supplier<uy> $$1) {
            uy $$4;
            ub $$2;
            uy $$3;
            if ($$0 instanceof ub && this.c.test($$3 = ($$2 = (ub)$$0).c(this.a)) && !($$4 = $$1.get()).equals($$3)) {
                $$2.a(this.a, $$4);
                return 1;
            }
            return 0;
        }

        @Override
        public int a(uy $$0) {
            ub $$1;
            uy $$2;
            if ($$0 instanceof ub && this.c.test($$2 = ($$1 = (ub)$$0).c(this.a))) {
                $$1.r(this.a);
                return 1;
            }
            return 0;
        }
    }

    static class b
    implements h {
        private final String a;

        public b(String $$0) {
            this.a = $$0;
        }

        @Override
        public void a(uy $$0, List<uy> $$1) {
            uy $$2;
            if ($$0 instanceof ub && ($$2 = ((ub)$$0).c(this.a)) != null) {
                $$1.add($$2);
            }
        }

        @Override
        public void a(uy $$0, Supplier<uy> $$1, List<uy> $$2) {
            if ($$0 instanceof ub) {
                uy $$5;
                ub $$3 = (ub)$$0;
                if ($$3.e(this.a)) {
                    uy $$4 = $$3.c(this.a);
                } else {
                    $$5 = $$1.get();
                    $$3.a(this.a, $$5);
                }
                $$2.add($$5);
            }
        }

        @Override
        public uy a() {
            return new ub();
        }

        @Override
        public int a(uy $$0, Supplier<uy> $$1) {
            if ($$0 instanceof ub) {
                uy $$4;
                ub $$2 = (ub)$$0;
                uy $$3 = $$1.get();
                if (!$$3.equals($$4 = $$2.a(this.a, $$3))) {
                    return 1;
                }
            }
            return 0;
        }

        @Override
        public int a(uy $$0) {
            ub $$1;
            if ($$0 instanceof ub && ($$1 = (ub)$$0).e(this.a)) {
                $$1.r(this.a);
                return 1;
            }
            return 0;
        }
    }
}

