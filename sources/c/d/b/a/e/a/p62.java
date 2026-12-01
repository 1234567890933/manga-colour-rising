package c.d.b.a.e.a;

import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class p62 extends InputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o62 f6613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t32 f6614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6616e;
    public int f;
    public int g;
    public final /* synthetic */ q62 h;

    public p62(q62 q62Var) {
        this.h = q62Var;
        c();
    }

    public final int a(byte[] bArr, int i, int i2) {
        int i3 = i2;
        while (i3 > 0) {
            d();
            if (this.f6614c == null) {
                break;
            }
            int iMin = Math.min(this.f6615d - this.f6616e, i3);
            if (bArr != null) {
                this.f6614c.G(bArr, this.f6616e, i, iMin);
                i += iMin;
            }
            this.f6616e += iMin;
            i3 -= iMin;
        }
        return i2 - i3;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.h.f6822e - (this.f + this.f6616e);
    }

    public final void c() {
        o62 o62Var = new o62(this.h, null);
        this.f6613b = o62Var;
        t32 next = o62Var.next();
        this.f6614c = next;
        this.f6615d = next.m();
        this.f6616e = 0;
        this.f = 0;
    }

    public final void d() {
        if (this.f6614c != null) {
            int i = this.f6616e;
            int i2 = this.f6615d;
            if (i == i2) {
                this.f += i2;
                int iM = 0;
                this.f6616e = 0;
                if (this.f6613b.hasNext()) {
                    t32 next = this.f6613b.next();
                    this.f6614c = next;
                    iM = next.m();
                } else {
                    this.f6614c = null;
                }
                this.f6615d = iM;
            }
        }
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.g = this.f + this.f6616e;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        d();
        t32 t32Var = this.f6614c;
        if (t32Var == null) {
            return -1;
        }
        int i = this.f6616e;
        this.f6616e = i + 1;
        return t32Var.j(i) & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        Objects.requireNonNull(bArr);
        if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        }
        int iA = a(bArr, i, i2);
        if (iA != 0) {
            return iA;
        }
        if (i2 <= 0) {
            if (this.h.f6822e - (this.f + this.f6616e) != 0) {
                return 0;
            }
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        c();
        a(null, 0, this.g);
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        if (j < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (j > 2147483647L) {
            j = 2147483647L;
        }
        return a(null, 0, (int) j);
    }
}
