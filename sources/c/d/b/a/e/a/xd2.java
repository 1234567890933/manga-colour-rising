package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class xd2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xd2 f8348a = new ud2();

    public abstract int a();

    public abstract wd2 b(int i, wd2 wd2Var, boolean z, long j);

    public abstract int c();

    public abstract vd2 d(int i, vd2 vd2Var, boolean z);

    public abstract int e(Object obj);

    public final boolean f() {
        return a() == 0;
    }

    public final wd2 g(int i, wd2 wd2Var) {
        return b(i, wd2Var, false, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    public final int h(int i, vd2 vd2Var, wd2 wd2Var, int i2) {
        d(i, vd2Var, false);
        g(0, wd2Var);
        int i3 = 1;
        if (i != 0) {
            return i + 1;
        }
        if (i2 != 0) {
            if (i2 == 1) {
                i3 = 0;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException();
                }
                if (a() - 1 == 0) {
                    i3 = 0;
                }
            }
        } else if (a() - 1 == 0) {
            i3 = -1;
        }
        if (i3 == -1) {
            return -1;
        }
        g(i3, wd2Var);
        return 0;
    }
}
