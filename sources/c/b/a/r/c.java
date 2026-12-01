package c.b.a.r;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c extends FilterInputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2878c;

    public c(InputStream inputStream, long j) {
        super(inputStream);
        this.f2877b = j;
    }

    public final int a(int i) throws IOException {
        if (i >= 0) {
            this.f2878c += i;
        } else if (this.f2877b - ((long) this.f2878c) > 0) {
            StringBuilder sbJ = c.a.a.a.a.j("Failed to read all expected data, expected: ");
            sbJ.append(this.f2877b);
            sbJ.append(", but read: ");
            sbJ.append(this.f2878c);
            throw new IOException(sbJ.toString());
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f2877b - ((long) this.f2878c), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int i;
        i = super.read();
        a(i >= 0 ? 1 : -1);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        i3 = super.read(bArr, i, i2);
        a(i3);
        return i3;
    }
}
