/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.authlib.GameProfile;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.UUID;

public interface gad
extends gac {
    public static a a(GameProfile $$0, xp $$1, gab $$2) {
        return new a($$0, $$1, $$2);
    }

    public static b a(wz $$0, Instant $$1) {
        return new b($$0, $$1);
    }

    public wz b();

    default public wz c() {
        return this.b();
    }

    public boolean a(UUID var1);

    public record a(GameProfile c, xp d, gab e) implements gad
    {
        private final GameProfile c;
        private final xp d;
        private final gab e;
        public static final MapCodec<a> b = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)axw.x.fieldOf("profile").forGetter(a::f), (App)xp.a.forGetter(a::g), (App)gab.d.optionalFieldOf("trust_level", (Object)gab.a).forGetter(a::h)).apply((Applicative)$$0, a::new));
        private static final DateTimeFormatter f = DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT);

        @Override
        public wz b() {
            if (!this.d.o().a()) {
                wz $$0 = this.d.o().b(this.d.c());
                return $$0 != null ? $$0 : wz.i();
            }
            return this.d.d();
        }

        @Override
        public wz c() {
            wz $$0 = this.b();
            wz $$1 = this.i();
            return wz.a("gui.chatSelection.message.narrate", new Object[]{this.c.getName(), $$0, $$1});
        }

        public wz d() {
            wz $$0 = this.i();
            return wz.a("gui.chatSelection.heading", new Object[]{this.c.getName(), $$0});
        }

        private wz i() {
            LocalDateTime $$0 = LocalDateTime.ofInstant(this.d.e(), ZoneOffset.systemDefault());
            return wz.b($$0.format(f)).a(n.u, n.h);
        }

        @Override
        public boolean a(UUID $$0) {
            return this.d.a($$0);
        }

        public UUID e() {
            return this.c.getId();
        }

        @Override
        public gac.a a() {
            return gac.a.a;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "profile;message;trustLevel", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "profile;message;trustLevel", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "profile;message;trustLevel", "c", "d", "e"}, this, $$0);
        }

        public GameProfile f() {
            return this.c;
        }

        public xp g() {
            return this.d;
        }

        public gab h() {
            return this.e;
        }
    }

    public static final class b
    extends Record
    implements gad {
        private final wz c;
        private final Instant d;
        public static final MapCodec<b> b = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)xb.a.fieldOf("message").forGetter(b::d), (App)axw.o.fieldOf("time_stamp").forGetter(b::e)).apply((Applicative)$$0, b::new));

        public b(wz $$0, Instant $$1) {
            this.c = $$0;
            this.d = $$1;
        }

        @Override
        public wz b() {
            return this.c;
        }

        @Override
        public boolean a(UUID $$0) {
            return false;
        }

        @Override
        public gac.a a() {
            return gac.a.b;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "message;timeStamp", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "message;timeStamp", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "message;timeStamp", "c", "d"}, this, $$0);
        }

        public wz d() {
            return this.c;
        }

        public Instant e() {
            return this.d;
        }
    }
}

