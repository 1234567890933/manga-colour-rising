package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class gp2 implements a52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a52 f4843a = new gp2();

    @Override // c.d.b.a.e.a.a52
    public final boolean b(int i) {
        hp2 hp2Var;
        if (i == 0) {
            hp2Var = hp2.PLATFORM_UNSPECIFIED;
        } else if (i != 1) {
            hp2Var = i != 2 ? null : hp2.ANDROID;
        } else {
            hp2Var = hp2.IOS;
        }
        return hp2Var != null;
    }
}
