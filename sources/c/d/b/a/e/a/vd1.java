package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum vd1 implements z42 {
    UNKNOWN_PROTO(0),
    AFMA_SIGNALS(1),
    UNITY_SIGNALS(2),
    PARTNER_SIGNALS(3);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7903b;

    vd1(int i) {
        this.f7903b = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + vd1.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f7903b + " name=" + name() + '>';
    }
}
