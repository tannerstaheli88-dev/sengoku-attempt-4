/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.OptionalInt;
import javax.annotation.Nullable;

public interface dbt {
    public void a(@Nullable cmx var1);

    @Nullable
    public cmx gk();

    public dbv gm();

    public void a(dbv var1);

    public void a(dbu var1);

    public void n(cuq var1);

    public int t();

    public void t(int var1);

    public boolean gn();

    public avo go();

    default public boolean gw() {
        return false;
    }

    default public void a(cmx $$02, wz $$12, int $$22) {
        dbv $$4;
        OptionalInt $$3 = $$02.a(new brb(($$0, $$1, $$2) -> new cre($$0, $$1, this), $$12));
        if ($$3.isPresent() && !($$4 = this.gm()).isEmpty()) {
            $$02.a($$3.getAsInt(), $$4, $$22, this.t(), this.gn(), this.gw());
        }
    }

    public boolean gs();
}

