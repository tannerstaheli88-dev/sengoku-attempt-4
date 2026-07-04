/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record czs(cuq a, cuq b, cuq c) implements czc
{
    private final cuq a;
    private final cuq b;
    private final cuq c;

    @Override
    public cuq a(int $$0) {
        return switch ($$0) {
            case 0 -> this.a;
            case 1 -> this.b;
            case 2 -> this.c;
            default -> throw new IllegalArgumentException("Recipe does not contain slot " + $$0);
        };
    }

    @Override
    public int a() {
        return 3;
    }

    @Override
    public boolean b() {
        return this.a.e() && this.b.e() && this.c.e();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{czs.class, "template;base;addition", "a", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{czs.class, "template;base;addition", "a", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{czs.class, "template;base;addition", "a", "b", "c"}, this, $$0);
    }

    public cuq c() {
        return this.a;
    }

    public cuq d() {
        return this.b;
    }

    public cuq e() {
        return this.c;
    }
}

