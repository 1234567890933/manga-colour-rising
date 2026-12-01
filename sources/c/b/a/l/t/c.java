package c.b.a.l.t;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OutputStream f2353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f2354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c.b.a.l.u.c0.b f2355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2356e;

    public c(OutputStream outputStream, c.b.a.l.u.c0.b bVar) {
        this.f2353b = outputStream;
        this.f2355d = bVar;
        this.f2354c = (byte[]) bVar.e(65536, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f2353b.close();
            byte[] bArr = this.f2354c;
            if (bArr != null) {
                this.f2355d.d(bArr);
                this.f2354c = null;
            }
        } catch (Throwable th) {
            this.f2353b.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        int i = this.f2356e;
        if (i > 0) {
            this.f2353b.write(this.f2354c, 0, i);
            this.f2356e = 0;
        }
        this.f2353b.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.f2354c;
        int i2 = this.f2356e;
        int i3 = i2 + 1;
        this.f2356e = i3;
        bArr[i2] = (byte) i;
        if (i3 != bArr.length || i3 <= 0) {
            return;
        }
        this.f2353b.write(bArr, 0, i3);
        this.f2356e = 0;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.f2356e;
            if (i6 == 0 && i4 >= this.f2354c.length) {
                this.f2353b.write(bArr, i5, i4);
                return;
            }
            int iMin = Math.min(i4, this.f2354c.length - i6);
            System.arraycopy(bArr, i5, this.f2354c, this.f2356e, iMin);
            int i7 = this.f2356e + iMin;
            this.f2356e = i7;
            i3 += iMin;
            byte[] bArr2 = this.f2354c;
            if (i7 == bArr2.length && i7 > 0) {
                this.f2353b.write(bArr2, 0, i7);
                this.f2356e = 0;
            }
        } while (i3 < i2);
    }
}
