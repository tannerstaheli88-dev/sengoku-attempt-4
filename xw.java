/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Objects;
import java.util.Optional;
import javax.annotation.Nullable;

public class xw {
    public static final xw a = new xw(null, null, null, null, null, null, null, null, null, null);
    public static final akr b = akr.b("default");
    @Nullable
    final xy c;
    @Nullable
    final Boolean d;
    @Nullable
    final Boolean e;
    @Nullable
    final Boolean f;
    @Nullable
    final Boolean g;
    @Nullable
    final Boolean h;
    @Nullable
    final wx i;
    @Nullable
    final xf j;
    @Nullable
    final String k;
    @Nullable
    final akr l;

    private static xw a(Optional<xy> $$0, Optional<Boolean> $$1, Optional<Boolean> $$2, Optional<Boolean> $$3, Optional<Boolean> $$4, Optional<Boolean> $$5, Optional<wx> $$6, Optional<xf> $$7, Optional<String> $$8, Optional<akr> $$9) {
        xw $$10 = new xw($$0.orElse(null), $$1.orElse(null), $$2.orElse(null), $$3.orElse(null), $$4.orElse(null), $$5.orElse(null), $$6.orElse(null), $$7.orElse(null), $$8.orElse(null), $$9.orElse(null));
        if ($$10.equals(a)) {
            return a;
        }
        return $$10;
    }

    private xw(@Nullable xy $$0, @Nullable Boolean $$1, @Nullable Boolean $$2, @Nullable Boolean $$3, @Nullable Boolean $$4, @Nullable Boolean $$5, @Nullable wx $$6, @Nullable xf $$7, @Nullable String $$8, @Nullable akr $$9) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
        this.g = $$4;
        this.h = $$5;
        this.i = $$6;
        this.j = $$7;
        this.k = $$8;
        this.l = $$9;
    }

    @Nullable
    public xy a() {
        return this.c;
    }

    public boolean b() {
        return this.d == Boolean.TRUE;
    }

    public boolean c() {
        return this.e == Boolean.TRUE;
    }

    public boolean d() {
        return this.g == Boolean.TRUE;
    }

    public boolean e() {
        return this.f == Boolean.TRUE;
    }

    public boolean f() {
        return this.h == Boolean.TRUE;
    }

    public boolean g() {
        return this == a;
    }

    @Nullable
    public wx h() {
        return this.i;
    }

    @Nullable
    public xf i() {
        return this.j;
    }

    @Nullable
    public String j() {
        return this.k;
    }

    public akr k() {
        return this.l != null ? this.l : b;
    }

    private static <T> xw a(xw $$0, @Nullable T $$1, @Nullable T $$2) {
        if ($$1 != null && $$2 == null && $$0.equals(a)) {
            return a;
        }
        return $$0;
    }

    public xw a(@Nullable xy $$0) {
        if (Objects.equals(this.c, $$0)) {
            return this;
        }
        return xw.a(new xw($$0, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l), this.c, $$0);
    }

    public xw a(@Nullable n $$0) {
        return this.a($$0 != null ? xy.a($$0) : null);
    }

    public xw a(int $$0) {
        return this.a(xy.a($$0));
    }

    public xw a(@Nullable Boolean $$0) {
        if (Objects.equals(this.d, $$0)) {
            return this;
        }
        return xw.a(new xw(this.c, $$0, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l), this.d, $$0);
    }

    public xw b(@Nullable Boolean $$0) {
        if (Objects.equals(this.e, $$0)) {
            return this;
        }
        return xw.a(new xw(this.c, this.d, $$0, this.f, this.g, this.h, this.i, this.j, this.k, this.l), this.e, $$0);
    }

    public xw c(@Nullable Boolean $$0) {
        if (Objects.equals(this.f, $$0)) {
            return this;
        }
        return xw.a(new xw(this.c, this.d, this.e, $$0, this.g, this.h, this.i, this.j, this.k, this.l), this.f, $$0);
    }

    public xw d(@Nullable Boolean $$0) {
        if (Objects.equals(this.g, $$0)) {
            return this;
        }
        return xw.a(new xw(this.c, this.d, this.e, this.f, $$0, this.h, this.i, this.j, this.k, this.l), this.g, $$0);
    }

    public xw e(@Nullable Boolean $$0) {
        if (Objects.equals(this.h, $$0)) {
            return this;
        }
        return xw.a(new xw(this.c, this.d, this.e, this.f, this.g, $$0, this.i, this.j, this.k, this.l), this.h, $$0);
    }

    public xw a(@Nullable wx $$0) {
        if (Objects.equals(this.i, $$0)) {
            return this;
        }
        return xw.a(new xw(this.c, this.d, this.e, this.f, this.g, this.h, $$0, this.j, this.k, this.l), this.i, $$0);
    }

    public xw a(@Nullable xf $$0) {
        if (Objects.equals(this.j, $$0)) {
            return this;
        }
        return xw.a(new xw(this.c, this.d, this.e, this.f, this.g, this.h, this.i, $$0, this.k, this.l), this.j, $$0);
    }

    public xw a(@Nullable String $$0) {
        if (Objects.equals(this.k, $$0)) {
            return this;
        }
        return xw.a(new xw(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, $$0, this.l), this.k, $$0);
    }

    public xw a(@Nullable akr $$0) {
        if (Objects.equals(this.l, $$0)) {
            return this;
        }
        return xw.a(new xw(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, $$0), this.l, $$0);
    }

    public xw b(n $$0) {
        xy $$1 = this.c;
        Boolean $$2 = this.d;
        Boolean $$3 = this.e;
        Boolean $$4 = this.g;
        Boolean $$5 = this.f;
        Boolean $$6 = this.h;
        switch ($$0) {
            case q: {
                $$6 = true;
                break;
            }
            case r: {
                $$2 = true;
                break;
            }
            case s: {
                $$4 = true;
                break;
            }
            case t: {
                $$5 = true;
                break;
            }
            case u: {
                $$3 = true;
                break;
            }
            case v: {
                return a;
            }
            default: {
                $$1 = xy.a($$0);
            }
        }
        return new xw($$1, $$2, $$3, $$5, $$4, $$6, this.i, this.j, this.k, this.l);
    }

    public xw c(n $$0) {
        xy $$1 = this.c;
        Boolean $$2 = this.d;
        Boolean $$3 = this.e;
        Boolean $$4 = this.g;
        Boolean $$5 = this.f;
        Boolean $$6 = this.h;
        switch ($$0) {
            case q: {
                $$6 = true;
                break;
            }
            case r: {
                $$2 = true;
                break;
            }
            case s: {
                $$4 = true;
                break;
            }
            case t: {
                $$5 = true;
                break;
            }
            case u: {
                $$3 = true;
                break;
            }
            case v: {
                return a;
            }
            default: {
                $$6 = false;
                $$2 = false;
                $$4 = false;
                $$5 = false;
                $$3 = false;
                $$1 = xy.a($$0);
            }
        }
        return new xw($$1, $$2, $$3, $$5, $$4, $$6, this.i, this.j, this.k, this.l);
    }

    public xw a(n ... $$0) {
        xy $$1 = this.c;
        Boolean $$2 = this.d;
        Boolean $$3 = this.e;
        Boolean $$4 = this.g;
        Boolean $$5 = this.f;
        Boolean $$6 = this.h;
        block8: for (n $$7 : $$0) {
            switch ($$7) {
                case q: {
                    $$6 = true;
                    continue block8;
                }
                case r: {
                    $$2 = true;
                    continue block8;
                }
                case s: {
                    $$4 = true;
                    continue block8;
                }
                case t: {
                    $$5 = true;
                    continue block8;
                }
                case u: {
                    $$3 = true;
                    continue block8;
                }
                case v: {
                    return a;
                }
                default: {
                    $$1 = xy.a($$7);
                }
            }
        }
        return new xw($$1, $$2, $$3, $$5, $$4, $$6, this.i, this.j, this.k, this.l);
    }

    public xw a(xw $$0) {
        if (this == a) {
            return $$0;
        }
        if ($$0 == a) {
            return this;
        }
        return new xw(this.c != null ? this.c : $$0.c, this.d != null ? this.d : $$0.d, this.e != null ? this.e : $$0.e, this.f != null ? this.f : $$0.f, this.g != null ? this.g : $$0.g, this.h != null ? this.h : $$0.h, this.i != null ? this.i : $$0.i, this.j != null ? this.j : $$0.j, this.k != null ? this.k : $$0.k, this.l != null ? this.l : $$0.l);
    }

    public String toString() {
        final StringBuilder $$0 = new StringBuilder("{");
        class A {
            private boolean b;

            A() {
            }

            private void a() {
                if (this.b) {
                    $$0.append(',');
                }
                this.b = true;
            }

            void a(String $$02, @Nullable Boolean $$1) {
                if ($$1 != null) {
                    this.a();
                    if (!$$1.booleanValue()) {
                        $$0.append('!');
                    }
                    $$0.append($$02);
                }
            }

            void a(String $$02, @Nullable Object $$1) {
                if ($$1 != null) {
                    this.a();
                    $$0.append($$02);
                    $$0.append('=');
                    $$0.append($$1);
                }
            }
        }
        A $$1 = new A();
        $$1.a("color", this.c);
        $$1.a("bold", this.d);
        $$1.a("italic", this.e);
        $$1.a("underlined", this.f);
        $$1.a("strikethrough", this.g);
        $$1.a("obfuscated", this.h);
        $$1.a("clickEvent", this.i);
        $$1.a("hoverEvent", this.j);
        $$1.a("insertion", this.k);
        $$1.a("font", this.l);
        $$0.append("}");
        return $$0.toString();
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if ($$0 instanceof xw) {
            xw $$1 = (xw)$$0;
            return this.d == $$1.d && Objects.equals(this.a(), $$1.a()) && this.e == $$1.e && this.h == $$1.h && this.g == $$1.g && this.f == $$1.f && Objects.equals(this.i, $$1.i) && Objects.equals(this.j, $$1.j) && Objects.equals(this.k, $$1.k) && Objects.equals(this.l, $$1.l);
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
    }

    public static class b {
        public static final MapCodec<xw> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)xy.a.optionalFieldOf("color").forGetter($$0 -> Optional.ofNullable($$0.c)), (App)Codec.BOOL.optionalFieldOf("bold").forGetter($$0 -> Optional.ofNullable($$0.d)), (App)Codec.BOOL.optionalFieldOf("italic").forGetter($$0 -> Optional.ofNullable($$0.e)), (App)Codec.BOOL.optionalFieldOf("underlined").forGetter($$0 -> Optional.ofNullable($$0.f)), (App)Codec.BOOL.optionalFieldOf("strikethrough").forGetter($$0 -> Optional.ofNullable($$0.g)), (App)Codec.BOOL.optionalFieldOf("obfuscated").forGetter($$0 -> Optional.ofNullable($$0.h)), (App)wx.a.optionalFieldOf("clickEvent").forGetter($$0 -> Optional.ofNullable($$0.i)), (App)xf.a.optionalFieldOf("hoverEvent").forGetter($$0 -> Optional.ofNullable($$0.j)), (App)Codec.STRING.optionalFieldOf("insertion").forGetter($$0 -> Optional.ofNullable($$0.k)), (App)akr.a.optionalFieldOf("font").forGetter($$0 -> Optional.ofNullable($$0.l))).apply((Applicative)$$02, xw::a));
        public static final Codec<xw> b = a.codec();
        public static final yx<wk, xw> c = yv.c(b);
    }
}

