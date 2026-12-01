package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class wc1 implements a52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a52 f8125a = new wc1();

    @Override // c.d.b.a.e.a.a52
    public final boolean b(int i) {
        vd1 vd1Var;
        if (i == 0) {
            vd1Var = vd1.UNKNOWN_PROTO;
        } else if (i == 1) {
            vd1Var = vd1.AFMA_SIGNALS;
        } else if (i != 2) {
            vd1Var = i != 3 ? null : vd1.PARTNER_SIGNALS;
        } else {
            vd1Var = vd1.UNITY_SIGNALS;
        }
        return vd1Var != null;
    }
}
