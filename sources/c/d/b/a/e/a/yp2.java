package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum yp2 implements z42 {
    NETWORKTYPE_UNSPECIFIED(0),
    CELL(1),
    WIFI(2);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8612b;

    yp2(int i) {
        this.f8612b = i;
    }

    public static yp2 d(int i) {
        if (i == 0) {
            return NETWORKTYPE_UNSPECIFIED;
        }
        if (i == 1) {
            return CELL;
        }
        if (i != 2) {
            return null;
        }
        return WIFI;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + yp2.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f8612b + " name=" + name() + '>';
    }
}
