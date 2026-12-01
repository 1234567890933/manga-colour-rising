package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum hp2 implements z42 {
    PLATFORM_UNSPECIFIED(0),
    IOS(1),
    ANDROID(2);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5059b;

    hp2(int i) {
        this.f5059b = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + hp2.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f5059b + " name=" + name() + '>';
    }
}
