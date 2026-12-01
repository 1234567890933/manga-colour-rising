package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class rd2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final rd2 f7075c = new rd2(1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7077b;

    public rd2(float f) {
        this.f7076a = f;
        this.f7077b = Math.round(f * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && rd2.class == obj.getClass() && this.f7076a == ((rd2) obj).f7076a;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(1.0f) + ((Float.floatToRawIntBits(this.f7076a) + 527) * 31);
    }
}
