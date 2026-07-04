/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  javax.annotation.Nullable
 */
import com.mojang.authlib.GameProfile;
import javax.annotation.Nullable;

public interface eyf {
    public static final String a_ = "*";
    public static final eyf cC = new eyf(){

        @Override
        public String cB() {
            return eyf.a_;
        }
    };

    public String cB();

    @Nullable
    default public wz S_() {
        return null;
    }

    default public wz gY() {
        wz $$02 = this.S_();
        if ($$02 != null) {
            return $$02.f().a($$0 -> $$0.a(new xf(xf.a.a, wz.b(this.cB()))));
        }
        return wz.b(this.cB());
    }

    public static eyf c(final String $$0) {
        if ($$0.equals(a_)) {
            return cC;
        }
        final xn $$1 = wz.b($$0);
        return new eyf(){

            @Override
            public String cB() {
                return $$0;
            }

            @Override
            public wz gY() {
                return $$1;
            }
        };
    }

    public static eyf a(GameProfile $$0) {
        final String $$1 = $$0.getName();
        return new eyf(){

            @Override
            public String cB() {
                return $$1;
            }
        };
    }
}

