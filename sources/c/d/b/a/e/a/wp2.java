package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum wp2 implements z42 {
    CELLULAR_NETWORK_TYPE_UNSPECIFIED(0),
    TWO_G(1),
    THREE_G(2),
    LTE(4);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8217b;

    wp2(int i) {
        this.f8217b = i;
    }

    public static wp2 d(int i) {
        if (i == 0) {
            return CELLULAR_NETWORK_TYPE_UNSPECIFIED;
        }
        if (i == 1) {
            return TWO_G;
        }
        if (i == 2) {
            return THREE_G;
        }
        if (i != 4) {
            return null;
        }
        return LTE;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + wp2.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f8217b + " name=" + name() + '>';
    }
}
