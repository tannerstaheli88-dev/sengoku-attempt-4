/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 */
import com.mojang.brigadier.StringReader;
import java.util.Optional;

public class bmv
implements bml<StringReader, uy> {
    public static final bml<StringReader, uy> a = new bmv();

    private bmv() {
    }

    @Override
    public Optional<uy> a(bmk<StringReader> $$0) {
        $$0.b().skipWhitespace();
        int $$1 = $$0.c();
        try {
            return Optional.of(new uz($$0.b()).d());
        }
        catch (Exception $$2) {
            $$0.a().a($$1, $$2);
            return Optional.empty();
        }
    }
}

