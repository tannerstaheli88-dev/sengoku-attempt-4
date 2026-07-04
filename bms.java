/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 */
import com.mojang.brigadier.StringReader;
import java.util.stream.Stream;

public interface bms
extends bmn<StringReader> {
    public Stream<akr> a();

    @Override
    default public Stream<String> possibleValues(bmk<StringReader> $$0) {
        return this.a().map(akr::toString);
    }
}

