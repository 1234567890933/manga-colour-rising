package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class aa1 implements a52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a52 f3441a = new aa1();

    @Override // c.d.b.a.e.a.a52
    public final boolean b(int i) {
        za1 za1Var;
        if (i == 0) {
            za1Var = za1.ENUM_FALSE;
        } else if (i == 1) {
            za1Var = za1.ENUM_TRUE;
        } else if (i != 2) {
            za1Var = i != 1000 ? null : za1.ENUM_UNKNOWN;
        } else {
            za1Var = za1.ENUM_FAILURE;
        }
        return za1Var != null;
    }
}
