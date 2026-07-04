/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public interface eor
extends eow {
    @Nullable
    public dvd a(kf var1);

    public int b(jd var1);

    public static final class a
    extends Enum<a>
    implements eor {
        public static final /* enum */ a a = new a();
        private static final /* synthetic */ a[] b;

        public static a[] values() {
            return (a[])b.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        @Override
        @Nullable
        public dvd a(kf $$0) {
            return null;
        }

        @Override
        public int b(jd $$0) {
            return 0;
        }

        @Override
        public void a(jd $$0) {
        }

        @Override
        public boolean K_() {
            return false;
        }

        @Override
        public int a() {
            return 0;
        }

        @Override
        public void a(kf $$0, boolean $$1) {
        }

        @Override
        public void a(dcd $$0, boolean $$1) {
        }

        @Override
        public void b(dcd $$0) {
        }

        private static /* synthetic */ a[] c() {
            return new a[]{a};
        }

        static {
            b = eor$a.c();
        }
    }
}

