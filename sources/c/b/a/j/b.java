package c.b.a.j;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class b implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InputStream f2296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Charset f2297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f2298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2299e;
    public int f;

    public class a extends ByteArrayOutputStream {
        public a(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i = ((ByteArrayOutputStream) this).count;
            if (i > 0 && ((ByteArrayOutputStream) this).buf[i - 1] == 13) {
                i--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i, b.this.f2297c.name());
            } catch (UnsupportedEncodingException e2) {
                throw new AssertionError(e2);
            }
        }
    }

    public b(InputStream inputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(c.f2301a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f2296b = inputStream;
        this.f2297c = charset;
        this.f2298d = new byte[8192];
    }

    public final void a() throws IOException {
        InputStream inputStream = this.f2296b;
        byte[] bArr = this.f2298d;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            throw new EOFException();
        }
        this.f2299e = 0;
        this.f = i;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002b  */
    public String c() {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.f2296b) {
            if (this.f2298d == null) {
                throw new IOException("LineReader is closed");
            }
            if (this.f2299e >= this.f) {
                a();
            }
            for (int i3 = this.f2299e; i3 != this.f; i3++) {
                byte[] bArr2 = this.f2298d;
                if (bArr2[i3] == 10) {
                    if (i3 != this.f2299e) {
                        i2 = i3 - 1;
                        if (bArr2[i2] != 13) {
                            i2 = i3;
                        }
                    } else {
                        i2 = i3;
                    }
                    byte[] bArr3 = this.f2298d;
                    int i4 = this.f2299e;
                    String str = new String(bArr3, i4, i2 - i4, this.f2297c.name());
                    this.f2299e = i3 + 1;
                    return str;
                }
            }
            a aVar = new a((this.f - this.f2299e) + 80);
            loop1: while (true) {
                byte[] bArr4 = this.f2298d;
                int i5 = this.f2299e;
                aVar.write(bArr4, i5, this.f - i5);
                this.f = -1;
                a();
                i = this.f2299e;
                while (i != this.f) {
                    bArr = this.f2298d;
                    if (bArr[i] == 10) {
                        break loop1;
                    }
                    i++;
                }
            }
            int i6 = this.f2299e;
            if (i != i6) {
                aVar.write(bArr, i6, i - i6);
            }
            this.f2299e = i + 1;
            return aVar.toString();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f2296b) {
            if (this.f2298d != null) {
                this.f2298d = null;
                this.f2296b.close();
            }
        }
    }
}
