/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.Function;
import java.util.function.Predicate;

public interface gqp {
    public static final akk a = new akk("textures", ".png");

    public void a(aue var1, a var2);

    public gqr a();

    public static interface b
    extends Function<gqo, gqf> {
        default public void a() {
        }
    }

    public static interface a {
        default public void a(akr $$0, auc $$1) {
            this.a($$0, $$2 -> $$2.loadSprite($$0, $$1));
        }

        public void a(akr var1, b var2);

        public void a(Predicate<akr> var1);
    }
}

