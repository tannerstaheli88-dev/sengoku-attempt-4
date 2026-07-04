/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.UnaryOperator;

public interface atq {
    public static final UnaryOperator<wz> a = UnaryOperator.identity();
    public static final atq b = atq.a(a, true);
    public static final atq c = atq.a(atq.a("pack.source.builtin"), true);
    public static final atq d = atq.a(atq.a("pack.source.feature"), false);
    public static final atq e = atq.a(atq.a("pack.source.world"), true);
    public static final atq f = atq.a(atq.a("pack.source.server"), true);

    public wz a(wz var1);

    public boolean a();

    public static atq a(final UnaryOperator<wz> $$0, final boolean $$1) {
        return new atq(){

            @Override
            public wz a(wz $$02) {
                return (wz)$$0.apply($$02);
            }

            @Override
            public boolean a() {
                return $$1;
            }
        };
    }

    private static UnaryOperator<wz> a(String $$0) {
        xn $$12 = wz.c($$0);
        return $$1 -> wz.a("pack.nameAndSource", $$1, $$12).a(n.h);
    }
}

