/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 */
import com.mojang.brigadier.StringReader;

public class bmt
extends bmk<StringReader> {
    private final StringReader a;

    public bmt(bmh<StringReader> $$0, bmi<StringReader> $$1, StringReader $$2) {
        super($$0, $$1);
        this.a = $$2;
    }

    public StringReader d() {
        return this.a;
    }

    @Override
    public int c() {
        return this.a.getCursor();
    }

    @Override
    public void a(int $$0) {
        this.a.setCursor($$0);
    }

    @Override
    public /* synthetic */ Object b() {
        return this.d();
    }
}

