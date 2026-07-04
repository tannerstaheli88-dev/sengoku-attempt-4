/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import jdk.jfr.consumer.RecordedEvent;

public record bof(String a, String b, String c) {
    public static bof a(RecordedEvent $$0) {
        return new bof($$0.getString("packetDirection"), $$0.getString("protocolId"), $$0.getString("packetId"));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{bof.class, "direction;protocolId;packetId", "a", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{bof.class, "direction;protocolId;packetId", "a", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{bof.class, "direction;protocolId;packetId", "a", "b", "c"}, this, $$0);
    }
}

