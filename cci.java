/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class cci<T extends btn>
extends ccf<T> {
    private final bul i;

    public cci(bul $$0, Class<T> $$1, boolean $$2, @Nullable Predicate<btn> $$3) {
        super($$0, $$1, 10, $$2, false, $$3);
        this.i = $$0;
    }

    @Override
    public boolean b() {
        return !this.i.s() && super.b();
    }

    @Override
    public boolean c() {
        if (this.d != null) {
            return this.d.a(this.e, this.c);
        }
        return super.c();
    }
}

