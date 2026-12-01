package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum za1 implements z42 {
    ENUM_FALSE(0),
    ENUM_TRUE(1),
    ENUM_FAILURE(2),
    ENUM_UNKNOWN(1000);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8721b;

    za1(int i) {
        this.f8721b = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + za1.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f8721b + " name=" + name() + '>';
    }
}
