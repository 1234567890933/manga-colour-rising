package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum nc2 implements z42 {
    UNSUPPORTED(0),
    ARM7(2),
    X86(4),
    ARM64(5),
    X86_64(6),
    UNKNOWN(999);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6243b;

    nc2(int i2) {
        this.f6243b = i2;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + nc2.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f6243b + " name=" + name() + '>';
    }
}
