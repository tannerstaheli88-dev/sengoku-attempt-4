/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandExceptionType
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandExceptionType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;

public class et
implements ev<et>,
ey {
    public static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("permissions.requires.player"));
    public static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("permissions.requires.entity"));
    private final es c;
    private final exc d;
    private final aqu e;
    private final int f;
    private final String g;
    private final wz h;
    private final MinecraftServer i;
    private final boolean j;
    @Nullable
    private final bsr k;
    private final eq l;
    private final ff.a m;
    private final exb n;
    private final er o;
    private final azm p;

    public et(es $$0, exc $$1, exb $$2, aqu $$3, int $$4, String $$5, wz $$6, MinecraftServer $$7, @Nullable bsr $$8) {
        this($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7, $$8, false, eq.a, ff.a.a, er.a, azm.immediate($$7));
    }

    protected et(es $$0, exc $$1, exb $$2, aqu $$3, int $$4, String $$5, wz $$6, MinecraftServer $$7, @Nullable bsr $$8, boolean $$9, eq $$10, ff.a $$11, er $$12, azm $$13) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$3;
        this.j = $$9;
        this.k = $$8;
        this.f = $$4;
        this.g = $$5;
        this.h = $$6;
        this.i = $$7;
        this.l = $$10;
        this.m = $$11;
        this.n = $$2;
        this.o = $$12;
        this.p = $$13;
    }

    public et a(es $$0) {
        if (this.c == $$0) {
            return this;
        }
        return new et($$0, this.d, this.n, this.e, this.f, this.g, this.h, this.i, this.k, this.j, this.l, this.m, this.o, this.p);
    }

    public et a(bsr $$0) {
        if (this.k == $$0) {
            return this;
        }
        return new et(this.c, this.d, this.n, this.e, this.f, $$0.ah().getString(), $$0.S_(), this.i, $$0, this.j, this.l, this.m, this.o, this.p);
    }

    public et a(exc $$0) {
        if (this.d.equals($$0)) {
            return this;
        }
        return new et(this.c, $$0, this.n, this.e, this.f, this.g, this.h, this.i, this.k, this.j, this.l, this.m, this.o, this.p);
    }

    public et a(exb $$0) {
        if (this.n.c($$0)) {
            return this;
        }
        return new et(this.c, this.d, $$0, this.e, this.f, this.g, this.h, this.i, this.k, this.j, this.l, this.m, this.o, this.p);
    }

    public et a(eq $$0) {
        if (Objects.equals(this.l, $$0)) {
            return this;
        }
        return new et(this.c, this.d, this.n, this.e, this.f, this.g, this.h, this.i, this.k, this.j, $$0, this.m, this.o, this.p);
    }

    public et a(eq $$0, BinaryOperator<eq> $$1) {
        eq $$2 = (eq)$$1.apply(this.l, $$0);
        return this.a($$2);
    }

    public et a() {
        if (this.j || this.c.l_()) {
            return this;
        }
        return new et(this.c, this.d, this.n, this.e, this.f, this.g, this.h, this.i, this.k, true, this.l, this.m, this.o, this.p);
    }

    public et a(int $$0) {
        if ($$0 == this.f) {
            return this;
        }
        return new et(this.c, this.d, this.n, this.e, $$0, this.g, this.h, this.i, this.k, this.j, this.l, this.m, this.o, this.p);
    }

    public et b(int $$0) {
        if ($$0 <= this.f) {
            return this;
        }
        return new et(this.c, this.d, this.n, this.e, $$0, this.g, this.h, this.i, this.k, this.j, this.l, this.m, this.o, this.p);
    }

    public et a(ff.a $$0) {
        if ($$0 == this.m) {
            return this;
        }
        return new et(this.c, this.d, this.n, this.e, this.f, this.g, this.h, this.i, this.k, this.j, this.l, $$0, this.o, this.p);
    }

    public et a(aqu $$0) {
        if ($$0 == this.e) {
            return this;
        }
        double $$1 = dwy.a(this.e.D_(), $$0.D_());
        exc $$2 = new exc(this.d.c * $$1, this.d.d, this.d.e * $$1);
        return new et(this.c, $$2, this.n, $$0, this.f, this.g, this.h, this.i, this.k, this.j, this.l, this.m, this.o, this.p);
    }

    public et a(bsr $$0, ff.a $$1) {
        return this.b($$1.a($$0));
    }

    public et b(exc $$0) {
        exc $$1 = this.m.a(this);
        double $$2 = $$0.c - $$1.c;
        double $$3 = $$0.d - $$1.d;
        double $$4 = $$0.e - $$1.e;
        double $$5 = Math.sqrt($$2 * $$2 + $$4 * $$4);
        float $$6 = ayo.g((float)(-(ayo.d($$3, $$5) * 57.2957763671875)));
        float $$7 = ayo.g((float)(ayo.d($$4, $$2) * 57.2957763671875) - 90.0f);
        return this.a(new exb($$6, $$7));
    }

    public et a(er $$0, azm $$1) {
        if ($$0 == this.o && $$1 == this.p) {
            return this;
        }
        return new et(this.c, this.d, this.n, this.e, this.f, this.g, this.h, this.i, this.k, this.j, this.l, this.m, $$0, $$1);
    }

    public wz b() {
        return this.h;
    }

    public String c() {
        return this.g;
    }

    @Override
    public boolean c(int $$0) {
        return this.f >= $$0;
    }

    public exc d() {
        return this.d;
    }

    public aqu e() {
        return this.e;
    }

    @Nullable
    public bsr f() {
        return this.k;
    }

    public bsr g() throws CommandSyntaxException {
        if (this.k == null) {
            throw b.create();
        }
        return this.k;
    }

    public aqv h() throws CommandSyntaxException {
        bsr bsr2 = this.k;
        if (bsr2 instanceof aqv) {
            aqv $$0 = (aqv)bsr2;
            return $$0;
        }
        throw a.create();
    }

    @Nullable
    public aqv i() {
        aqv $$0;
        bsr bsr2 = this.k;
        return bsr2 instanceof aqv ? ($$0 = (aqv)bsr2) : null;
    }

    public boolean j() {
        return this.k instanceof aqv;
    }

    public exb k() {
        return this.n;
    }

    public MinecraftServer l() {
        return this.i;
    }

    public ff.a m() {
        return this.m;
    }

    public er n() {
        return this.o;
    }

    public azm o() {
        return this.p;
    }

    public boolean a(aqv $$0) {
        aqv $$1 = this.i();
        if ($$0 == $$1) {
            return false;
        }
        return $$1 != null && $$1.Z() || $$0.Z();
    }

    public void a(xo $$0, boolean $$1, wv.a $$2) {
        if (this.j) {
            return;
        }
        aqv $$3 = this.i();
        if ($$3 != null) {
            $$3.a($$0, $$1, $$2);
        } else {
            this.c.a($$2.a($$0.a()));
        }
    }

    public void a(wz $$0) {
        if (this.j) {
            return;
        }
        aqv $$1 = this.i();
        if ($$1 != null) {
            $$1.a($$0);
        } else {
            this.c.a($$0);
        }
    }

    public void a(Supplier<wz> $$0, boolean $$1) {
        boolean $$3;
        boolean $$2 = this.c.k_() && !this.j;
        boolean bl2 = $$3 = $$1 && this.c.M_() && !this.j;
        if (!$$2 && !$$3) {
            return;
        }
        wz $$4 = $$0.get();
        if ($$2) {
            this.c.a($$4);
        }
        if ($$3) {
            this.c($$4);
        }
    }

    private void c(wz $$0) {
        xn $$1 = wz.a("chat.type.admin", this.b(), $$0).a(n.h, n.u);
        if (this.i.aM().b(dcs.p)) {
            for (aqv $$2 : this.i.ah().t()) {
                if ($$2 == this.c || !this.i.ah().f($$2.fX())) continue;
                $$2.a($$1);
            }
        }
        if (this.c != this.i && this.i.aM().b(dcs.m)) {
            this.i.a($$1);
        }
    }

    public void b(wz $$0) {
        if (this.c.w_() && !this.j) {
            this.c.a(wz.i().b($$0).a(n.m));
        }
    }

    @Override
    public eq p() {
        return this.l;
    }

    @Override
    public Collection<String> q() {
        return Lists.newArrayList((Object[])this.i.O());
    }

    @Override
    public Collection<String> r() {
        return this.i.aK().f();
    }

    @Override
    public Stream<akr> s() {
        return lt.b.t().map(avo::a);
    }

    @Override
    public Stream<akr> t() {
        return this.i.aJ().e();
    }

    @Override
    public CompletableFuture<Suggestions> a(CommandContext<?> $$0) {
        return Suggestions.empty();
    }

    @Override
    public CompletableFuture<Suggestions> a(akq<? extends jz<?>> $$0, ey.a $$1, SuggestionsBuilder $$22, CommandContext<?> $$3) {
        return this.v().c($$0).map($$2 -> {
            this.a((jz<?>)$$2, $$1, $$22);
            return $$22.buildFuture();
        }).orElseGet(Suggestions::empty);
    }

    @Override
    public Set<akq<dcw>> u() {
        return this.i.J();
    }

    @Override
    public ka v() {
        return this.i.bc();
    }

    @Override
    public cpl w() {
        return this.e.J();
    }

    @Override
    public CommandDispatcher<et> x() {
        return this.l().aF().a();
    }

    @Override
    public void a(CommandExceptionType $$0, Message $$1, boolean $$2, @Nullable hv $$3) {
        if ($$3 != null) {
            $$3.a($$1.getString());
        }
        if (!$$2) {
            this.b(xc.a($$1));
        }
    }

    @Override
    public boolean y() {
        return this.j;
    }

    @Override
    public /* synthetic */ ev b(eq eq2) {
        return this.a(eq2);
    }
}

