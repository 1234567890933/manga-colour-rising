package c.d.b.a.e.a;

import java.io.EOFException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class if2 {
    public static final byte[] g = new byte[4096];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jj2 f5173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f5176d = new byte[65536];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5177e;
    public int f;

    public if2(jj2 jj2Var, long j, long j2) {
        this.f5173a = jj2Var;
        this.f5175c = j;
        this.f5174b = j2;
    }

    public final boolean a(byte[] bArr, int i, int i2, boolean z) throws InterruptedException, EOFException {
        int iMin;
        int i3 = this.f;
        if (i3 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i3, i2);
            System.arraycopy(this.f5176d, 0, bArr, i, iMin);
            e(iMin);
        }
        int iF = iMin;
        while (iF < i2 && iF != -1) {
            iF = f(bArr, i, i2, iF, z);
        }
        g(iF);
        return iF != -1;
    }

    public final boolean b(int i, boolean z) throws InterruptedException, EOFException {
        int iMin = Math.min(this.f, i);
        e(iMin);
        int iF = iMin;
        while (iF < i && iF != -1) {
            iF = f(g, -iF, Math.min(i, iF + 4096), iF, false);
        }
        g(iF);
        return iF != -1;
    }

    public final boolean c(byte[] bArr, int i, int i2) {
        if (!d(i2, false)) {
            return false;
        }
        System.arraycopy(this.f5176d, this.f5177e - i2, bArr, i, i2);
        return true;
    }

    public final boolean d(int i, boolean z) throws InterruptedException, EOFException {
        int i2 = this.f5177e + i;
        int length = this.f5176d.length;
        if (i2 > length) {
            int i3 = hk2.f5025a;
            this.f5176d = Arrays.copyOf(this.f5176d, Math.max(65536 + i2, Math.min(length + length, i2 + 524288)));
        }
        int iMin = Math.min(this.f - this.f5177e, i);
        while (iMin < i) {
            iMin = f(this.f5176d, this.f5177e, i, iMin, false);
            if (iMin == -1) {
                return false;
            }
        }
        int i4 = this.f5177e + i;
        this.f5177e = i4;
        this.f = Math.max(this.f, i4);
        return true;
    }

    public final void e(int i) {
        int i2 = this.f - i;
        this.f = i2;
        this.f5177e = 0;
        byte[] bArr = this.f5176d;
        byte[] bArr2 = i2 < bArr.length + (-524288) ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.f5176d = bArr2;
    }

    public final int f(byte[] bArr, int i, int i2, int i3, boolean z) throws InterruptedException, EOFException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        int iD = this.f5173a.d(bArr, i + i3, i2 - i3);
        if (iD != -1) {
            return i3 + iD;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    public final void g(int i) {
        if (i != -1) {
            this.f5175c += (long) i;
        }
    }
}
