/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.google.common.collect.Lists
 *  com.mojang.brigadier.ImmutableStringReader
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.Lifecycle
 */
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Lists;
import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Lifecycle;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class uz {
    public static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("argument.nbt.trailing"));
    public static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("argument.nbt.expected.key"));
    public static final SimpleCommandExceptionType c = new SimpleCommandExceptionType((Message)wz.c("argument.nbt.expected.value"));
    public static final Dynamic2CommandExceptionType d = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("argument.nbt.list.mixed", $$0, $$1));
    public static final Dynamic2CommandExceptionType e = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("argument.nbt.array.mixed", $$0, $$1));
    public static final DynamicCommandExceptionType f = new DynamicCommandExceptionType($$0 -> wz.b("argument.nbt.array.invalid", $$0));
    public static final char g = ',';
    public static final char h = ':';
    private static final char k = '[';
    private static final char l = ']';
    private static final char m = '}';
    private static final char n = '{';
    private static final Pattern o = Pattern.compile("[-+]?(?:[0-9]+[.]|[0-9]*[.][0-9]+)(?:e[-+]?[0-9]+)?", 2);
    private static final Pattern p = Pattern.compile("[-+]?(?:[0-9]+[.]?|[0-9]*[.][0-9]+)(?:e[-+]?[0-9]+)?d", 2);
    private static final Pattern q = Pattern.compile("[-+]?(?:[0-9]+[.]?|[0-9]*[.][0-9]+)(?:e[-+]?[0-9]+)?f", 2);
    private static final Pattern r = Pattern.compile("[-+]?(?:0|[1-9][0-9]*)b", 2);
    private static final Pattern s = Pattern.compile("[-+]?(?:0|[1-9][0-9]*)l", 2);
    private static final Pattern t = Pattern.compile("[-+]?(?:0|[1-9][0-9]*)s", 2);
    private static final Pattern u = Pattern.compile("[-+]?(?:0|[1-9][0-9]*)");
    public static final Codec<ub> i = Codec.STRING.comapFlatMap($$0 -> {
        try {
            return DataResult.success((Object)new uz(new StringReader($$0)).a(), (Lifecycle)Lifecycle.stable());
        }
        catch (CommandSyntaxException $$1) {
            return DataResult.error(() -> ((CommandSyntaxException)$$1).getMessage());
        }
    }, ub::toString);
    public static final Codec<ub> j = Codec.withAlternative(i, ub.a);
    private final StringReader v;

    public static ub a(String $$0) throws CommandSyntaxException {
        return new uz(new StringReader($$0)).a();
    }

    @VisibleForTesting
    ub a() throws CommandSyntaxException {
        ub $$0 = this.f();
        this.v.skipWhitespace();
        if (this.v.canRead()) {
            throw a.createWithContext((ImmutableStringReader)this.v);
        }
        return $$0;
    }

    public uz(StringReader $$0) {
        this.v = $$0;
    }

    protected String b() throws CommandSyntaxException {
        this.v.skipWhitespace();
        if (!this.v.canRead()) {
            throw b.createWithContext((ImmutableStringReader)this.v);
        }
        return this.v.readString();
    }

    protected uy c() throws CommandSyntaxException {
        this.v.skipWhitespace();
        int $$0 = this.v.getCursor();
        if (StringReader.isQuotedStringStart((char)this.v.peek())) {
            return uw.a(this.v.readQuotedString());
        }
        String $$1 = this.v.readUnquotedString();
        if ($$1.isEmpty()) {
            this.v.setCursor($$0);
            throw c.createWithContext((ImmutableStringReader)this.v);
        }
        return this.b($$1);
    }

    private uy b(String $$0) {
        try {
            if (q.matcher($$0).matches()) {
                return ue.a(Float.parseFloat($$0.substring(0, $$0.length() - 1)));
            }
            if (r.matcher($$0).matches()) {
                return tz.a(Byte.parseByte($$0.substring(0, $$0.length() - 1)));
            }
            if (s.matcher($$0).matches()) {
                return uj.a(Long.parseLong($$0.substring(0, $$0.length() - 1)));
            }
            if (t.matcher($$0).matches()) {
                return ut.a(Short.parseShort($$0.substring(0, $$0.length() - 1)));
            }
            if (u.matcher($$0).matches()) {
                return ug.a(Integer.parseInt($$0));
            }
            if (p.matcher($$0).matches()) {
                return uc.a(Double.parseDouble($$0.substring(0, $$0.length() - 1)));
            }
            if (o.matcher($$0).matches()) {
                return uc.a(Double.parseDouble($$0));
            }
            if ("true".equalsIgnoreCase($$0)) {
                return tz.c;
            }
            if ("false".equalsIgnoreCase($$0)) {
                return tz.b;
            }
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        return uw.a($$0);
    }

    public uy d() throws CommandSyntaxException {
        this.v.skipWhitespace();
        if (!this.v.canRead()) {
            throw c.createWithContext((ImmutableStringReader)this.v);
        }
        char $$0 = this.v.peek();
        if ($$0 == '{') {
            return this.f();
        }
        if ($$0 == '[') {
            return this.e();
        }
        return this.c();
    }

    protected uy e() throws CommandSyntaxException {
        if (this.v.canRead(3) && !StringReader.isQuotedStringStart((char)this.v.peek(1)) && this.v.peek(2) == ';') {
            return this.h();
        }
        return this.g();
    }

    public ub f() throws CommandSyntaxException {
        this.a('{');
        ub $$0 = new ub();
        this.v.skipWhitespace();
        while (this.v.canRead() && this.v.peek() != '}') {
            int $$1 = this.v.getCursor();
            String $$2 = this.b();
            if ($$2.isEmpty()) {
                this.v.setCursor($$1);
                throw b.createWithContext((ImmutableStringReader)this.v);
            }
            this.a(':');
            $$0.a($$2, this.d());
            if (!this.i()) break;
            if (this.v.canRead()) continue;
            throw b.createWithContext((ImmutableStringReader)this.v);
        }
        this.a('}');
        return $$0;
    }

    private uy g() throws CommandSyntaxException {
        this.a('[');
        this.v.skipWhitespace();
        if (!this.v.canRead()) {
            throw c.createWithContext((ImmutableStringReader)this.v);
        }
        uh $$0 = new uh();
        va<?> $$1 = null;
        while (this.v.peek() != ']') {
            int $$2 = this.v.getCursor();
            uy $$3 = this.d();
            va<?> $$4 = $$3.c();
            if ($$1 == null) {
                $$1 = $$4;
            } else if ($$4 != $$1) {
                this.v.setCursor($$2);
                throw d.createWithContext((ImmutableStringReader)this.v, (Object)$$4.b(), (Object)$$1.b());
            }
            $$0.add($$3);
            if (!this.i()) break;
            if (this.v.canRead()) continue;
            throw c.createWithContext((ImmutableStringReader)this.v);
        }
        this.a(']');
        return $$0;
    }

    private uy h() throws CommandSyntaxException {
        this.a('[');
        int $$0 = this.v.getCursor();
        char $$1 = this.v.read();
        this.v.read();
        this.v.skipWhitespace();
        if (!this.v.canRead()) {
            throw c.createWithContext((ImmutableStringReader)this.v);
        }
        if ($$1 == 'B') {
            return new ty(this.a(ty.a, tz.a));
        }
        if ($$1 == 'L') {
            return new ui(this.a(ui.a, uj.a));
        }
        if ($$1 == 'I') {
            return new uf(this.a(uf.a, ug.a));
        }
        this.v.setCursor($$0);
        throw f.createWithContext((ImmutableStringReader)this.v, (Object)String.valueOf($$1));
    }

    private <T extends Number> List<T> a(va<?> $$0, va<?> $$1) throws CommandSyntaxException {
        ArrayList $$2 = Lists.newArrayList();
        while (this.v.peek() != ']') {
            int $$3 = this.v.getCursor();
            uy $$4 = this.d();
            va<?> $$5 = $$4.c();
            if ($$5 != $$1) {
                this.v.setCursor($$3);
                throw e.createWithContext((ImmutableStringReader)this.v, (Object)$$5.b(), (Object)$$0.b());
            }
            if ($$1 == tz.a) {
                $$2.add(((ur)$$4).i());
            } else if ($$1 == uj.a) {
                $$2.add(((ur)$$4).f());
            } else {
                $$2.add(((ur)$$4).g());
            }
            if (!this.i()) break;
            if (this.v.canRead()) continue;
            throw c.createWithContext((ImmutableStringReader)this.v);
        }
        this.a(']');
        return $$2;
    }

    private boolean i() {
        this.v.skipWhitespace();
        if (this.v.canRead() && this.v.peek() == ',') {
            this.v.skip();
            this.v.skipWhitespace();
            return true;
        }
        return false;
    }

    private void a(char $$0) throws CommandSyntaxException {
        this.v.skipWhitespace();
        this.v.expect($$0);
    }
}

