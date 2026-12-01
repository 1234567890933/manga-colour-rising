package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class z61 implements a52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a52 f8694a = new z61();

    @Override // c.d.b.a.e.a.a52
    public final boolean b(int i) {
        a81 a81Var;
        if (i == 0) {
            a81Var = a81.UNKNOWN_ENCRYPTION_METHOD;
        } else if (i == 1) {
            a81Var = a81.BITSLICER;
        } else if (i == 2) {
            a81Var = a81.TINK_HYBRID;
        } else if (i == 3) {
            a81Var = a81.UNENCRYPTED;
        } else if (i != 4) {
            a81Var = i != 5 ? null : a81.DG_XTEA;
        } else {
            a81Var = a81.DG;
        }
        return a81Var != null;
    }
}
