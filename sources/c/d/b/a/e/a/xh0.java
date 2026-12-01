package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum xh0 implements z42 {
    ENUM_SIGNAL_SOURCE_UNKNOWN(0),
    ENUM_SIGNAL_SOURCE_DISABLE(1),
    ENUM_SIGNAL_SOURCE_ADSHIELD(2),
    ENUM_SIGNAL_SOURCE_GASS(3),
    ENUM_SIGNAL_SOURCE_CALLER_PROVIDED(4);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8378b;

    xh0(int i) {
        this.f8378b = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + xh0.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f8378b + " name=" + name() + '>';
    }
}
