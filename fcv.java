/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
import com.google.gson.annotations.SerializedName;
import java.util.Set;

public class fcv
extends fdc
implements fcw {
    @SerializedName(value="seed")
    private final String a;
    @SerializedName(value="worldTemplateId")
    private final long b;
    @SerializedName(value="levelType")
    private final int c;
    @SerializedName(value="generateStructures")
    private final boolean d;
    @SerializedName(value="experiments")
    private final Set<String> e;

    public fcv(String $$0, long $$1, int $$2, boolean $$3, Set<String> $$4) {
        this.a = $$0;
        this.b = $$1;
        this.c = $$2;
        this.d = $$3;
        this.e = $$4;
    }
}

