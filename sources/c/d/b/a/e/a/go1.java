package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum go1 implements z42 {
    BLOCKED_REASON_UNKNOWN(1),
    BLOCKED_REASON_BACKGROUND(2);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4830b;

    go1(int i) {
        this.f4830b = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + go1.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f4830b + " name=" + name() + '>';
    }
}
