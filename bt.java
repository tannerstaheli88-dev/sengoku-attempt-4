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

public final class bt
extends Record {
    private final Optional<Boolean> b;
    private final Optional<Boolean> c;
    private final Optional<Boolean> d;
    private final Optional<Boolean> e;
    private final Optional<Boolean> f;
    private final Optional<Boolean> g;
    private final Optional<Boolean> h;
    public static final Codec<bt> a = RecordCodecBuilder.create($$0 -> $$0.group((App)Codec.BOOL.optionalFieldOf("is_on_ground").forGetter(bt::a), (App)Codec.BOOL.optionalFieldOf("is_on_fire").forGetter(bt::b), (App)Codec.BOOL.optionalFieldOf("is_sneaking").forGetter(bt::c), (App)Codec.BOOL.optionalFieldOf("is_sprinting").forGetter(bt::d), (App)Codec.BOOL.optionalFieldOf("is_swimming").forGetter(bt::e), (App)Codec.BOOL.optionalFieldOf("is_flying").forGetter(bt::f), (App)Codec.BOOL.optionalFieldOf("is_baby").forGetter(bt::g)).apply((Applicative)$$0, bt::new));

    public bt(Optional<Boolean> $$0, Optional<Boolean> $$1, Optional<Boolean> $$2, Optional<Boolean> $$3, Optional<Boolean> $$4, Optional<Boolean> $$5, Optional<Boolean> $$6) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
        this.g = $$5;
        this.h = $$6;
    }

    /*
     * Unable to fully structure code
     */
    public boolean a(bsr $$0) {
        block9: {
            if (this.b.isPresent() && $$0.aF() != this.b.get().booleanValue()) {
                return false;
            }
            if (this.c.isPresent() && $$0.bR() != this.c.get().booleanValue()) {
                return false;
            }
            if (this.d.isPresent() && $$0.cb() != this.d.get().booleanValue()) {
                return false;
            }
            if (this.e.isPresent() && $$0.cc() != this.e.get().booleanValue()) {
                return false;
            }
            if (this.f.isPresent() && $$0.cd() != this.f.get().booleanValue()) {
                return false;
            }
            if (!this.g.isPresent()) break block9;
            if (!($$0 instanceof btn)) ** GOTO lbl-1000
            $$1 = (btn)$$0;
            if ($$1.fA()) ** GOTO lbl-1000
            if ($$1 instanceof cmx) {
                $$2 = (cmx)$$1;
                ** if (!$$2.fZ().b) goto lbl-1000
            }
            ** GOTO lbl-1000
lbl-1000:
            // 2 sources

            {
                v0 = true;
                ** GOTO lbl22
            }
lbl-1000:
            // 3 sources

            {
                v0 = $$3 = false;
            }
lbl22:
            // 2 sources

            if ($$3 != this.g.get()) {
                return false;
            }
        }
        return this.h.isPresent() == false || $$0 instanceof btn == false || ($$4 = (btn)$$0).o_() == this.h.get().booleanValue();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{bt.class, "isOnGround;isOnFire;isCrouching;isSprinting;isSwimming;isFlying;isBaby", "b", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{bt.class, "isOnGround;isOnFire;isCrouching;isSprinting;isSwimming;isFlying;isBaby", "b", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{bt.class, "isOnGround;isOnFire;isCrouching;isSprinting;isSwimming;isFlying;isBaby", "b", "c", "d", "e", "f", "g", "h"}, this, $$0);
    }

    public Optional<Boolean> a() {
        return this.b;
    }

    public Optional<Boolean> b() {
        return this.c;
    }

    public Optional<Boolean> c() {
        return this.d;
    }

    public Optional<Boolean> d() {
        return this.e;
    }

    public Optional<Boolean> e() {
        return this.f;
    }

    public Optional<Boolean> f() {
        return this.g;
    }

    public Optional<Boolean> g() {
        return this.h;
    }

    public static class a {
        private Optional<Boolean> a = Optional.empty();
        private Optional<Boolean> b = Optional.empty();
        private Optional<Boolean> c = Optional.empty();
        private Optional<Boolean> d = Optional.empty();
        private Optional<Boolean> e = Optional.empty();
        private Optional<Boolean> f = Optional.empty();
        private Optional<Boolean> g = Optional.empty();

        public static a a() {
            return new a();
        }

        public a a(Boolean $$0) {
            this.a = Optional.of($$0);
            return this;
        }

        public a b(Boolean $$0) {
            this.b = Optional.of($$0);
            return this;
        }

        public a c(Boolean $$0) {
            this.c = Optional.of($$0);
            return this;
        }

        public a d(Boolean $$0) {
            this.d = Optional.of($$0);
            return this;
        }

        public a e(Boolean $$0) {
            this.e = Optional.of($$0);
            return this;
        }

        public a f(Boolean $$0) {
            this.f = Optional.of($$0);
            return this;
        }

        public a g(Boolean $$0) {
            this.g = Optional.of($$0);
            return this;
        }

        public bt b() {
            return new bt(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }
    }
}

