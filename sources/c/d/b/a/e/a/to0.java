package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public enum to0 implements z42 {
    DEBUGGER_STATE_UNSPECIFIED(0),
    DEBUGGER_STATE_NOT_INSTALLED(1),
    DEBUGGER_STATE_INSTALLED(2),
    DEBUGGER_STATE_ACTIVE(3),
    DEBUGGER_STATE_ENVVAR(4),
    DEBUGGER_STATE_MACHPORT(5),
    DEBUGGER_STATE_ENVVAR_MACHPORT(6);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7547b;

    to0(int i) {
        this.f7547b = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + to0.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f7547b + " name=" + name() + '>';
    }
}
