/*
 * Decompiled with CFR 0.152.
 */
import java.util.stream.Stream;

public abstract class eix
extends eiy {
    @Override
    public final Stream<jd> a_(eiw $$0, ayw $$1, jd $$2) {
        if (this.a($$0, $$1, $$2)) {
            return Stream.of($$2);
        }
        return Stream.of(new jd[0]);
    }

    protected abstract boolean a(eiw var1, ayw var2, jd var3);
}

