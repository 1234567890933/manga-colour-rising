package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum a81 implements z42 {
    UNKNOWN_ENCRYPTION_METHOD(0),
    BITSLICER(1),
    TINK_HYBRID(2),
    UNENCRYPTED(3),
    DG(4),
    DG_XTEA(5);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3433b;

    a81(int i2) {
        this.f3433b = i2;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + a81.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f3433b + " name=" + name() + '>';
    }
}
