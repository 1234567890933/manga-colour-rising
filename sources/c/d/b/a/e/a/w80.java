package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum w80 implements z42 {
    UNKNOWN(0),
    ENABLED(1),
    DISABLED(2);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8107b;

    w80(int i) {
        this.f8107b = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + w80.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f8107b + " name=" + name() + '>';
    }
}
