/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public interface buj {
    public static final bui a = ($$0, $$1, $$2) -> true;
    public static final bui b = ($$0, $$1, $$2) -> {
        if ($$2 == null || !$$0.C_().a($$1)) {
            return false;
        }
        jd $$3 = $$1.d();
        return $$0.b_($$1).a(awk.a) && !$$0.a_($$3).g($$0, $$3);
    };
    public static final bui c = ($$0, $$1, $$2) -> {
        if ($$2 == null || !$$0.C_().a($$1)) {
            return false;
        }
        return $$0.b_($$1).a(awk.b);
    };
    public static final bui d = new bui(){

        @Override
        public boolean isSpawnPositionOk(dcz $$0, jd $$1, @Nullable bsx<?> $$2) {
            if ($$2 == null || !$$0.C_().a($$1)) {
                return false;
            }
            jd $$3 = $$1.d();
            jd $$4 = $$1.e();
            dtc $$5 = $$0.a_($$4);
            if (!$$5.a((dcc)$$0, $$4, $$2)) {
                return false;
            }
            return this.a($$0, $$1, $$2) && this.a($$0, $$3, $$2);
        }

        private boolean a(dcz $$0, jd $$1, bsx<?> $$2) {
            dtc $$3 = $$0.a_($$1);
            return ddh.a($$0, $$1, $$3, $$3.u(), $$2);
        }

        @Override
        public jd a(dcz $$0, jd $$1) {
            jd $$2 = $$1.e();
            if ($$0.a_($$2).a(ept.a)) {
                return $$2;
            }
            return $$1;
        }
    };
}

