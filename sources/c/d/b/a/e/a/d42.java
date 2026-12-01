package c.d.b.a.e.a;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class d42 extends f42 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f4035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4036e;
    public int f;

    public d42(byte[] bArr, int i, int i2) {
        super(null);
        int length = bArr.length;
        if (((length - i2) | i2) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i2)));
        }
        this.f4035d = bArr;
        this.f = 0;
        this.f4036e = i2;
    }

    @Override // c.d.b.a.e.a.f42
    public final void d(int i, int i2) throws e42 {
        o((i << 3) | i2);
    }

    @Override // c.d.b.a.e.a.f42
    public final void e(int i, int i2) throws e42 {
        o(i << 3);
        if (i2 >= 0) {
            o(i2);
        } else {
            q(i2);
        }
    }

    @Override // c.d.b.a.e.a.f42
    public final void f(int i, int i2) throws e42 {
        o(i << 3);
        o(i2);
    }

    @Override // c.d.b.a.e.a.f42
    public final void g(int i, int i2) throws e42 {
        o((i << 3) | 5);
        p(i2);
    }

    @Override // c.d.b.a.e.a.f42
    public final void h(int i, long j) throws e42 {
        o(i << 3);
        q(j);
    }

    @Override // c.d.b.a.e.a.f42
    public final void i(int i, long j) throws e42 {
        o((i << 3) | 1);
        r(j);
    }

    @Override // c.d.b.a.e.a.f42
    public final void j(int i, boolean z) throws e42 {
        o(i << 3);
        m(z ? (byte) 1 : (byte) 0);
    }

    @Override // c.d.b.a.e.a.f42
    public final void k(int i, String str) throws e42 {
        int iC;
        o((i << 3) | 2);
        int i2 = this.f;
        try {
            int iU = f42.u(str.length() * 3);
            int iU2 = f42.u(str.length());
            if (iU2 == iU) {
                int i3 = i2 + iU2;
                this.f = i3;
                iC = v72.f7866a.c(str, this.f4035d, i3, this.f4036e - i3);
                this.f = i2;
                o((iC - i2) - iU2);
            } else {
                o(v72.b(str));
                byte[] bArr = this.f4035d;
                int i4 = this.f;
                iC = v72.f7866a.c(str, bArr, i4, this.f4036e - i4);
            }
            this.f = iC;
        } catch (t72 e2) {
            this.f = i2;
            f42.f4485b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
            byte[] bytes = str.getBytes(h52.f4926a);
            try {
                int length = bytes.length;
                o(length);
                y(bytes, 0, length);
            } catch (e42 e3) {
                throw e3;
            } catch (IndexOutOfBoundsException e4) {
                throw new e42(e4);
            }
        } catch (IndexOutOfBoundsException e5) {
            throw new e42(e5);
        }
    }

    @Override // c.d.b.a.e.a.f42
    public final void l(int i, x32 x32Var) throws e42 {
        o((i << 3) | 2);
        o(x32Var.m());
        x32Var.u(this);
    }

    @Override // c.d.b.a.e.a.f42
    public final void m(byte b2) throws e42 {
        try {
            byte[] bArr = this.f4035d;
            int i = this.f;
            this.f = i + 1;
            bArr[i] = b2;
        } catch (IndexOutOfBoundsException e2) {
            throw new e42(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.f4036e), 1), e2);
        }
    }

    @Override // c.d.b.a.e.a.f42
    public final void n(int i) throws e42 {
        if (i >= 0) {
            o(i);
        } else {
            q(i);
        }
    }

    @Override // c.d.b.a.e.a.f42
    public final void o(int i) throws e42 {
        if (f42.f4486c && !j32.a()) {
            int i2 = this.f4036e;
            int i3 = this.f;
            if (i2 - i3 >= 5) {
                if ((i & (-128)) == 0) {
                    byte[] bArr = this.f4035d;
                    this.f = i3 + 1;
                    q72.s(bArr, i3, (byte) i);
                    return;
                }
                byte[] bArr2 = this.f4035d;
                this.f = i3 + 1;
                q72.s(bArr2, i3, (byte) (i | 128));
                int i4 = i >>> 7;
                if ((i4 & (-128)) == 0) {
                    byte[] bArr3 = this.f4035d;
                    int i5 = this.f;
                    this.f = i5 + 1;
                    q72.s(bArr3, i5, (byte) i4);
                    return;
                }
                byte[] bArr4 = this.f4035d;
                int i6 = this.f;
                this.f = i6 + 1;
                q72.s(bArr4, i6, (byte) (i4 | 128));
                int i7 = i4 >>> 7;
                if ((i7 & (-128)) == 0) {
                    byte[] bArr5 = this.f4035d;
                    int i8 = this.f;
                    this.f = i8 + 1;
                    q72.s(bArr5, i8, (byte) i7);
                    return;
                }
                byte[] bArr6 = this.f4035d;
                int i9 = this.f;
                this.f = i9 + 1;
                q72.s(bArr6, i9, (byte) (i7 | 128));
                int i10 = i7 >>> 7;
                if ((i10 & (-128)) == 0) {
                    byte[] bArr7 = this.f4035d;
                    int i11 = this.f;
                    this.f = i11 + 1;
                    q72.s(bArr7, i11, (byte) i10);
                    return;
                }
                byte[] bArr8 = this.f4035d;
                int i12 = this.f;
                this.f = i12 + 1;
                q72.s(bArr8, i12, (byte) (i10 | 128));
                byte[] bArr9 = this.f4035d;
                int i13 = this.f;
                this.f = i13 + 1;
                q72.s(bArr9, i13, (byte) (i10 >>> 7));
                return;
            }
        }
        while ((i & (-128)) != 0) {
            try {
                byte[] bArr10 = this.f4035d;
                int i14 = this.f;
                this.f = i14 + 1;
                bArr10[i14] = (byte) ((i & 127) | 128);
                i >>>= 7;
            } catch (IndexOutOfBoundsException e2) {
                throw new e42(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.f4036e), 1), e2);
            }
        }
        byte[] bArr11 = this.f4035d;
        int i15 = this.f;
        this.f = i15 + 1;
        bArr11[i15] = (byte) i;
    }

    @Override // c.d.b.a.e.a.f42
    public final void p(int i) throws e42 {
        try {
            byte[] bArr = this.f4035d;
            int i2 = this.f;
            int i3 = i2 + 1;
            this.f = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i3 + 1;
            this.f = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i4 + 1;
            this.f = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.f = i5 + 1;
            bArr[i5] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new e42(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.f4036e), 1), e2);
        }
    }

    @Override // c.d.b.a.e.a.f42
    public final void q(long j) throws e42 {
        if (f42.f4486c && this.f4036e - this.f >= 10) {
            while ((j & (-128)) != 0) {
                byte[] bArr = this.f4035d;
                int i = this.f;
                this.f = i + 1;
                q72.s(bArr, i, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            byte[] bArr2 = this.f4035d;
            int i2 = this.f;
            this.f = i2 + 1;
            q72.s(bArr2, i2, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            try {
                byte[] bArr3 = this.f4035d;
                int i3 = this.f;
                this.f = i3 + 1;
                bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                j >>>= 7;
            } catch (IndexOutOfBoundsException e2) {
                throw new e42(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.f4036e), 1), e2);
            }
        }
        byte[] bArr4 = this.f4035d;
        int i4 = this.f;
        this.f = i4 + 1;
        bArr4[i4] = (byte) j;
    }

    @Override // c.d.b.a.e.a.f42
    public final void r(long j) throws e42 {
        try {
            byte[] bArr = this.f4035d;
            int i = this.f;
            int i2 = i + 1;
            this.f = i2;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i2 + 1;
            this.f = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i3 + 1;
            this.f = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i5 = i4 + 1;
            this.f = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
            int i6 = i5 + 1;
            this.f = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i6 + 1;
            this.f = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i7 + 1;
            this.f = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.f = i8 + 1;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new e42(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.f4036e), 1), e2);
        }
    }

    public final void x(byte[] bArr, int i, int i2) throws e42 {
        try {
            System.arraycopy(bArr, i, this.f4035d, this.f, i2);
            this.f += i2;
        } catch (IndexOutOfBoundsException e2) {
            throw new e42(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.f4036e), Integer.valueOf(i2)), e2);
        }
    }

    public final void y(byte[] bArr, int i, int i2) throws e42 {
        x(bArr, 0, i2);
    }

    public final int z() {
        return this.f4036e - this.f;
    }
}
