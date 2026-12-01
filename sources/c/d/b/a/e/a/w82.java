package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum w82 implements z42 {
    AD_RESOURCE_UNKNOWN(0),
    AD_RESOURCE_CREATIVE(1),
    AD_RESOURCE_POST_CLICK(2),
    AD_RESOURCE_AUTO_CLICK_DESTINATION(3);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8113b;

    w82(int i) {
        this.f8113b = i;
    }

    public static w82 d(int i) {
        if (i == 0) {
            return AD_RESOURCE_UNKNOWN;
        }
        if (i == 1) {
            return AD_RESOURCE_CREATIVE;
        }
        if (i == 2) {
            return AD_RESOURCE_POST_CLICK;
        }
        if (i != 3) {
            return null;
        }
        return AD_RESOURCE_AUTO_CLICK_DESTINATION;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + w82.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f8113b + " name=" + name() + '>';
    }
}
