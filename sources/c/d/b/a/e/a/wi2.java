package c.d.b.a.e.a;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class wi2 extends aj2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference<vi2> f8164d = new AtomicReference<>(new vi2());

    public wi2(bj2 bj2Var) {
    }

    public static boolean a(int i, boolean z) {
        int i2 = i & 3;
        return i2 == 3 || (z && i2 == 2);
    }

    public static int b(int i, int i2) {
        if (i == -1) {
            return i2 != -1 ? -1 : 0;
        }
        if (i2 == -1) {
            return 1;
        }
        return i - i2;
    }
}
