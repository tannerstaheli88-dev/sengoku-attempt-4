/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Duration;
import jdk.jfr.consumer.RecordedEvent;

public record bnz(Duration a, dcd b, aqi c, dvz d, String e) implements boi
{
    public static bnz a(RecordedEvent $$0) {
        return new bnz($$0.getDuration(), new dcd($$0.getInt("chunkPosX"), $$0.getInt("chunkPosX")), new aqi($$0.getInt("worldPosX"), $$0.getInt("worldPosZ")), dvz.a($$0.getString("status")), $$0.getString("level"));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{bnz.class, "duration;chunkPos;worldPos;status;level", "a", "b", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{bnz.class, "duration;chunkPos;worldPos;status;level", "a", "b", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{bnz.class, "duration;chunkPos;worldPos;status;level", "a", "b", "c", "d", "e"}, this, $$0);
    }
}

