package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class lo1 implements a52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a52 f5899a = new lo1();

    @Override // c.d.b.a.e.a.a52
    public final boolean b(int i) {
        mo1 mo1Var;
        if (i != 0) {
            mo1Var = i != 1 ? null : mo1.BLOCKED_IMPRESSION;
        } else {
            mo1Var = mo1.EVENT_TYPE_UNKNOWN;
        }
        return mo1Var != null;
    }
}
