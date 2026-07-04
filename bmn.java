/*
 * Decompiled with CFR 0.152.
 */
import java.util.stream.Stream;

public interface bmn<S> {
    public Stream<String> possibleValues(bmk<S> var1);

    public static <S> bmn<S> b() {
        return $$0 -> Stream.empty();
    }
}

