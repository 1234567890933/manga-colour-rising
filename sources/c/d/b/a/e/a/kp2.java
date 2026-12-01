package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum kp2 implements z42 {
    ENUM_FALSE(0),
    ENUM_TRUE(1),
    ENUM_UNKNOWN(1000);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5696b;

    kp2(int i) {
        this.f5696b = i;
    }

    public static kp2 d(int i) {
        if (i == 0) {
            return ENUM_FALSE;
        }
        if (i == 1) {
            return ENUM_TRUE;
        }
        if (i != 1000) {
            return null;
        }
        return ENUM_UNKNOWN;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + kp2.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f5696b + " name=" + name() + '>';
    }
}
