package c.d.b.a.e.a;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class zh extends FilterInputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f8755c;

    public zh(InputStream inputStream, long j) {
        super(inputStream);
        this.f8754b = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i = super.read();
        if (i != -1) {
            this.f8755c++;
        }
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = super.read(bArr, i, i2);
        if (i3 != -1) {
            this.f8755c += (long) i3;
        }
        return i3;
    }
}
