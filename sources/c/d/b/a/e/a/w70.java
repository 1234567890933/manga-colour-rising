package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class w70 implements a52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a52 f8094a = new w70();

    @Override // c.d.b.a.e.a.a52
    public final boolean b(int i) {
        w80 w80Var;
        if (i == 0) {
            w80Var = w80.UNKNOWN;
        } else if (i != 1) {
            w80Var = i != 2 ? null : w80.DISABLED;
        } else {
            w80Var = w80.ENABLED;
        }
        return w80Var != null;
    }
}
