package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum mo1 implements z42 {
    EVENT_TYPE_UNKNOWN(0),
    BLOCKED_IMPRESSION(1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6106b;

    mo1(int i) {
        this.f6106b = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + mo1.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f6106b + " name=" + name() + '>';
    }
}
