package c.b.a.l.t;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class g extends FilterInputStream {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f2360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f2361e;
    public static final int f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f2362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2363c;

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f2360d = bArr;
        int length = bArr.length;
        f2361e = length;
        f = length + 2;
    }

    public g(InputStream inputStream, int i) {
        super(inputStream);
        if (i < -1 || i > 8) {
            throw new IllegalArgumentException(c.a.a.a.a.r("Cannot add invalid orientation: ", i));
        }
        this.f2362b = (byte) i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i;
        int i2;
        int i3 = this.f2363c;
        if (i3 < 2 || i3 > (i2 = f)) {
            i = super.read();
        } else {
            i = i3 == i2 ? this.f2362b : f2360d[i3 - 2] & 255;
        }
        if (i != -1) {
            this.f2363c++;
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4 = this.f2363c;
        int i5 = f;
        if (i4 > i5) {
            i3 = super.read(bArr, i, i2);
        } else if (i4 == i5) {
            bArr[i] = this.f2362b;
            i3 = 1;
        } else if (i4 < 2) {
            i3 = super.read(bArr, i, 2 - i4);
        } else {
            int iMin = Math.min(i5 - i4, i2);
            System.arraycopy(f2360d, this.f2363c - 2, bArr, i, iMin);
            i3 = iMin;
        }
        if (i3 > 0) {
            this.f2363c += i3;
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long jSkip = super.skip(j);
        if (jSkip > 0) {
            this.f2363c = (int) (((long) this.f2363c) + jSkip);
        }
        return jSkip;
    }
}
