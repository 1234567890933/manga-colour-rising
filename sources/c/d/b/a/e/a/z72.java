package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class z72 implements a52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a52 f8704a = new z72();

    @Override // c.d.b.a.e.a.a52
    public final boolean b(int i) {
        a82 a82Var;
        if (i == 0) {
            a82Var = a82.SAFE;
        } else if (i == 1) {
            a82Var = a82.DANGEROUS;
        } else if (i == 2) {
            a82Var = a82.UNKNOWN;
        } else if (i != 3) {
            a82Var = i != 4 ? null : a82.DANGEROUS_HOST;
        } else {
            a82Var = a82.POTENTIALLY_UNWANTED;
        }
        return a82Var != null;
    }
}
