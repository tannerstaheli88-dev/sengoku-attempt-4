/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class enr {
    private final List<enq> a;

    public enr(List<enq> $$0) {
        this.a = $$0;
    }

    public List<enq> a() {
        return this.a;
    }

    public String toString() {
        return "ProcessorList[" + String.valueOf(this.a) + "]";
    }
}

