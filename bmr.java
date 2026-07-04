/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.ImmutableStringReader
 *  com.mojang.brigadier.StringReader
 */
import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.StringReader;
import java.util.Optional;

public abstract class bmr<C, V>
implements bml<StringReader, V>,
bms {
    private final bmf<akr> b;
    protected final C a;

    protected bmr(bmf<akr> $$0, C $$1) {
        this.b = $$0;
        this.a = $$1;
    }

    @Override
    public Optional<V> a(bmk<StringReader> $$0) {
        $$0.b().skipWhitespace();
        int $$1 = $$0.c();
        Optional<akr> $$2 = $$0.b(this.b);
        if ($$2.isPresent()) {
            try {
                return Optional.of(this.a((ImmutableStringReader)$$0.b(), $$2.get()));
            }
            catch (Exception $$3) {
                $$0.a().a($$1, this, $$3);
                return Optional.empty();
            }
        }
        $$0.a().a($$1, this, (Object)akr.c.createWithContext((ImmutableStringReader)$$0.b()));
        return Optional.empty();
    }

    protected abstract V a(ImmutableStringReader var1, akr var2) throws Exception;
}

