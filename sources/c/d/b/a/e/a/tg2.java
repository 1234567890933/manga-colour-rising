package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class tg2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f7485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f7486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f7488e;
    public final int[] f;

    public tg2(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2) {
        int length = jArr2.length;
        wh1.Y(iArr.length == length);
        int length2 = jArr.length;
        wh1.Y(length2 == length);
        wh1.Y(iArr2.length == length);
        this.f7485b = jArr;
        this.f7486c = iArr;
        this.f7487d = i;
        this.f7488e = jArr2;
        this.f = iArr2;
        this.f7484a = length2;
    }

    public final int a(long j) {
        for (int iC = hk2.c(this.f7488e, j, true, false); iC >= 0; iC--) {
            if ((this.f[iC] & 1) != 0) {
                return iC;
            }
        }
        return -1;
    }

    public final int b(long j) {
        for (int iD = hk2.d(this.f7488e, j, true, false); iD < this.f7488e.length; iD++) {
            if ((this.f[iD] & 1) != 0) {
                return iD;
            }
        }
        return -1;
    }
}
