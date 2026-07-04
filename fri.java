/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class fri
extends frh {
    private static final wz a = wz.c("options.skinCustomisation.title");

    public fri(fod $$0, fgs $$1) {
        super($$0, $$1, a);
    }

    @Override
    protected void m() {
        ArrayList<fik> $$0 = new ArrayList<fik>();
        for (cmy $$12 : cmy.values()) {
            $$0.add(fit.b(this.c.a($$12)).a($$12.d(), ($$1, $$2) -> this.c.a($$12, (boolean)$$2)));
        }
        $$0.add(this.c.v().a(this.c));
        this.r.a((List<fik>)$$0);
    }
}

