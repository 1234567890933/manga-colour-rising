package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum a82 implements z42 {
    SAFE(0),
    DANGEROUS(1),
    UNKNOWN(2),
    POTENTIALLY_UNWANTED(3),
    DANGEROUS_HOST(4);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3437b;

    a82(int i) {
        this.f3437b = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + a82.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f3437b + " name=" + name() + '>';
    }
}
