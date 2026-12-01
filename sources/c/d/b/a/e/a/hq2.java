package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum hq2 implements z42 {
    UNSPECIFIED(0),
    CONNECTING(1),
    CONNECTED(2),
    DISCONNECTING(3),
    DISCONNECTED(4),
    SUSPENDED(5);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5066b;

    hq2(int i2) {
        this.f5066b = i2;
    }

    public static hq2 d(int i2) {
        if (i2 == 0) {
            return UNSPECIFIED;
        }
        if (i2 == 1) {
            return CONNECTING;
        }
        if (i2 == 2) {
            return CONNECTED;
        }
        if (i2 == 3) {
            return DISCONNECTING;
        }
        if (i2 == 4) {
            return DISCONNECTED;
        }
        if (i2 != 5) {
            return null;
        }
        return SUSPENDED;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + hq2.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f5066b + " name=" + name() + '>';
    }
}
