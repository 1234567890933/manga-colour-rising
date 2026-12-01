package c.d.b.a.e.a;

import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class yf2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f8551d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f8552a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8554c;

    public static int a(int i) {
        int i2 = 0;
        while (i2 < 8) {
            long j = f8551d[i2] & ((long) i);
            i2++;
            if (j != 0) {
                return i2;
            }
        }
        return -1;
    }

    public static long b(byte[] bArr, int i, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~f8551d[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (((long) bArr[i2]) & 255);
        }
        return j;
    }

    public final long c(if2 if2Var, boolean z, boolean z2, int i) throws InterruptedException, EOFException {
        if (this.f8553b == 0) {
            if (!if2Var.a(this.f8552a, 0, 1, z)) {
                return -1L;
            }
            int iA = a(this.f8552a[0] & 255);
            this.f8554c = iA;
            if (iA == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f8553b = 1;
        }
        int i2 = this.f8554c;
        if (i2 > i) {
            this.f8553b = 0;
            return -2L;
        }
        if (i2 != 1) {
            if2Var.a(this.f8552a, 1, i2 - 1, false);
        }
        this.f8553b = 0;
        return b(this.f8552a, this.f8554c, z2);
    }
}
