package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class wj2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f8170a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f8171b = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f8172c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static int a(ck2 ck2Var) {
        int iA = ck2Var.a(5);
        return iA == 31 ? ck2Var.a(6) + 32 : iA;
    }

    public static int b(ck2 ck2Var) {
        int iA = ck2Var.a(4);
        if (iA == 15) {
            return ck2Var.a(24);
        }
        wh1.Y(iA < 13);
        return f8171b[iA];
    }
}
