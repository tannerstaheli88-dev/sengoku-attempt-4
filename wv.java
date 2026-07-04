/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public final class wv
extends Record {
    private final ww l;
    private final ww m;
    public static final Codec<wv> a = RecordCodecBuilder.create($$0 -> $$0.group((App)ww.a.fieldOf("chat").forGetter(wv::a), (App)ww.a.fieldOf("narration").forGetter(wv::b)).apply((Applicative)$$0, wv::new));
    public static final yx<wk, wv> b = yx.a(ww.b, wv::a, ww.b, wv::b, wv::new);
    public static final yx<wk, jm<wv>> c = yv.a(lu.aG, b);
    public static final ww d = ww.a("chat.type.text");
    public static final akq<wv> e = wv.a("chat");
    public static final akq<wv> f = wv.a("say_command");
    public static final akq<wv> g = wv.a("msg_command_incoming");
    public static final akq<wv> h = wv.a("msg_command_outgoing");
    public static final akq<wv> i = wv.a("team_msg_command_incoming");
    public static final akq<wv> j = wv.a("team_msg_command_outgoing");
    public static final akq<wv> k = wv.a("emote_command");

    public wv(ww $$0, ww $$1) {
        this.l = $$0;
        this.m = $$1;
    }

    private static akq<wv> a(String $$0) {
        return akq.a(lu.aG, akr.b($$0));
    }

    public static void a(qq<wv> $$0) {
        $$0.a(e, new wv(d, ww.a("chat.type.text.narrate")));
        $$0.a(f, new wv(ww.a("chat.type.announcement"), ww.a("chat.type.text.narrate")));
        $$0.a(g, new wv(ww.b("commands.message.display.incoming"), ww.a("chat.type.text.narrate")));
        $$0.a(h, new wv(ww.c("commands.message.display.outgoing"), ww.a("chat.type.text.narrate")));
        $$0.a(i, new wv(ww.d("chat.type.team.text"), ww.a("chat.type.text.narrate")));
        $$0.a(j, new wv(ww.d("chat.type.team.sent"), ww.a("chat.type.text.narrate")));
        $$0.a(k, new wv(ww.a("chat.type.emote"), ww.a("chat.type.emote")));
    }

    public static a a(akq<wv> $$0, bsr $$1) {
        return wv.a($$0, $$1.dO().H_(), $$1.S_());
    }

    public static a a(akq<wv> $$0, et $$1) {
        return wv.a($$0, $$1.v(), $$1.b());
    }

    public static a a(akq<wv> $$0, ka $$1, wz $$2) {
        jz<wv> $$3 = $$1.d(lu.aG);
        return new a($$3.g($$0), $$2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{wv.class, "chat;narration", "l", "m"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{wv.class, "chat;narration", "l", "m"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{wv.class, "chat;narration", "l", "m"}, this, $$0);
    }

    public ww a() {
        return this.l;
    }

    public ww b() {
        return this.m;
    }

    public static final class a
    extends Record {
        private final jm<wv> b;
        private final wz c;
        private final Optional<wz> d;
        public static final yx<wk, a> a = yx.a(c, a::a, xb.d, a::b, xb.e, a::c, a::new);

        a(jm<wv> $$0, wz $$1) {
            this($$0, $$1, Optional.empty());
        }

        public a(jm<wv> $$0, wz $$1, Optional<wz> $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public wz a(wz $$0) {
            return this.b.a().a().a($$0, this);
        }

        public wz b(wz $$0) {
            return this.b.a().b().a($$0, this);
        }

        public a c(wz $$0) {
            return new a(this.b, this.c, Optional.of($$0));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "chatType;name;targetName", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "chatType;name;targetName", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "chatType;name;targetName", "b", "c", "d"}, this, $$0);
        }

        public jm<wv> a() {
            return this.b;
        }

        public wz b() {
            return this.c;
        }

        public Optional<wz> c() {
            return this.d;
        }
    }
}

