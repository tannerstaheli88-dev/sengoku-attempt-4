/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.function.Predicate;

public class cmd {
    public static final Codec<cmd> a = RecordCodecBuilder.create($$02 -> $$02.group((App)axw.k.fieldOf("ticks_since_last_warning").orElse((Object)0).forGetter($$0 -> $$0.g), (App)axw.k.fieldOf("warning_level").orElse((Object)0).forGetter($$0 -> $$0.h), (App)axw.k.fieldOf("cooldown_ticks").orElse((Object)0).forGetter($$0 -> $$0.i)).apply((Applicative)$$02, cmd::new));
    public static final int b = 4;
    private static final double c = 16.0;
    private static final int d = 48;
    private static final int e = 12000;
    private static final int f = 200;
    private int g;
    private int h;
    private int i;

    public cmd(int $$0, int $$1, int $$2) {
        this.g = $$0;
        this.h = $$1;
        this.i = $$2;
    }

    public void a() {
        if (this.g >= 12000) {
            this.f();
            this.g = 0;
        } else {
            ++this.g;
        }
        if (this.i > 0) {
            --this.i;
        }
    }

    public void b() {
        this.g = 0;
        this.h = 0;
        this.i = 0;
    }

    public static OptionalInt a(aqu $$02, jd $$1, aqv $$2) {
        if (cmd.a($$02, $$1)) {
            return OptionalInt.empty();
        }
        List<aqv> $$3 = cmd.b($$02, $$1);
        if (!$$3.contains($$2)) {
            $$3.add($$2);
        }
        if ($$3.stream().anyMatch($$0 -> $$0.ab().map(cmd::d).orElse(false))) {
            return OptionalInt.empty();
        }
        Optional<cmd> $$4 = $$3.stream().flatMap($$0 -> $$0.ab().stream()).max(Comparator.comparingInt(cmd::c));
        if ($$4.isPresent()) {
            cmd $$5 = $$4.get();
            $$5.e();
            $$3.forEach($$12 -> $$12.ab().ifPresent($$1 -> $$1.a($$5)));
            return OptionalInt.of($$5.h);
        }
        return OptionalInt.empty();
    }

    private boolean d() {
        return this.i > 0;
    }

    private static boolean a(aqu $$0, jd $$1) {
        ewx $$2 = ewx.a(exc.b($$1), 48.0, 48.0, 48.0);
        return !$$0.a(cmb.class, $$2).isEmpty();
    }

    private static List<aqv> b(aqu $$0, jd $$12) {
        exc $$2 = exc.b($$12);
        Predicate<aqv> $$3 = $$1 -> $$1.dm().a((jw)$$2, 16.0);
        return $$0.a($$3.and(btn::bE).and(bsw.f));
    }

    private void e() {
        if (!this.d()) {
            this.g = 0;
            this.i = 200;
            this.a(this.c() + 1);
        }
    }

    private void f() {
        this.a(this.c() - 1);
    }

    public void a(int $$0) {
        this.h = ayo.a($$0, 0, 4);
    }

    public int c() {
        return this.h;
    }

    private void a(cmd $$0) {
        this.h = $$0.h;
        this.i = $$0.i;
        this.g = $$0.g;
    }
}

