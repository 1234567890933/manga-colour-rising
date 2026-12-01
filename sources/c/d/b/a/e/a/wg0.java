package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class wg0 implements a52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a52 f8153a = new wg0();

    @Override // c.d.b.a.e.a.a52
    public final boolean b(int i) {
        xh0 xh0Var;
        if (i == 0) {
            xh0Var = xh0.ENUM_SIGNAL_SOURCE_UNKNOWN;
        } else if (i == 1) {
            xh0Var = xh0.ENUM_SIGNAL_SOURCE_DISABLE;
        } else if (i == 2) {
            xh0Var = xh0.ENUM_SIGNAL_SOURCE_ADSHIELD;
        } else if (i != 3) {
            xh0Var = i != 4 ? null : xh0.ENUM_SIGNAL_SOURCE_CALLER_PROVIDED;
        } else {
            xh0Var = xh0.ENUM_SIGNAL_SOURCE_GASS;
        }
        return xh0Var != null;
    }
}
