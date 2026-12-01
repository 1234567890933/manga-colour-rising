package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class fo1 implements a52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a52 f4610a = new fo1();

    @Override // c.d.b.a.e.a.a52
    public final boolean b(int i) {
        go1 go1Var;
        if (i != 1) {
            go1Var = i != 2 ? null : go1.BLOCKED_REASON_BACKGROUND;
        } else {
            go1Var = go1.BLOCKED_REASON_UNKNOWN;
        }
        return go1Var != null;
    }
}
