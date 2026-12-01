package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum mo2 implements z42 {
    UNSPECIFIED(0),
    IN_MEMORY(1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6110b;

    mo2(int i) {
        this.f6110b = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + mo2.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f6110b + " name=" + name() + '>';
    }
}
