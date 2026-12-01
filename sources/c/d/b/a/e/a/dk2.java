package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class dk2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f4128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4130c;

    public dk2() {
    }

    public dk2(int i) {
        this.f4128a = new byte[i];
        this.f4130c = i;
    }

    public dk2(byte[] bArr) {
        this.f4128a = bArr;
        this.f4130c = bArr.length;
    }

    public final void a(int i) {
        b(e() < i ? new byte[i] : this.f4128a, i);
    }

    public final void b(byte[] bArr, int i) {
        this.f4128a = bArr;
        this.f4130c = i;
        this.f4129b = 0;
    }

    public final int c() {
        return this.f4130c - this.f4129b;
    }

    public final void d(int i) {
        boolean z = false;
        if (i >= 0 && i <= this.f4128a.length) {
            z = true;
        }
        wh1.Y(z);
        this.f4130c = i;
    }

    public final int e() {
        byte[] bArr = this.f4128a;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public final void f(int i) {
        boolean z = false;
        if (i >= 0 && i <= this.f4130c) {
            z = true;
        }
        wh1.Y(z);
        this.f4129b = i;
    }

    public final void g(int i) {
        f(this.f4129b + i);
    }

    public final void h(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f4128a, this.f4129b, bArr, i, i2);
        this.f4129b += i2;
    }

    public final int i() {
        byte[] bArr = this.f4128a;
        int i = this.f4129b;
        this.f4129b = i + 1;
        return bArr[i] & 255;
    }

    public final int j() {
        byte[] bArr = this.f4128a;
        int i = this.f4129b;
        int i2 = i + 1;
        this.f4129b = i2;
        byte b2 = bArr[i];
        this.f4129b = i2 + 1;
        return (bArr[i2] & 255) | ((b2 & 255) << 8);
    }

    public final long k() {
        byte[] bArr = this.f4128a;
        int i = this.f4129b;
        int i2 = i + 1;
        this.f4129b = i2;
        byte b2 = bArr[i];
        int i3 = i2 + 1;
        this.f4129b = i3;
        byte b3 = bArr[i2];
        int i4 = i3 + 1;
        this.f4129b = i4;
        byte b4 = bArr[i3];
        this.f4129b = i4 + 1;
        return ((((long) b3) & 255) << 16) | ((((long) b2) & 255) << 24) | ((((long) b4) & 255) << 8) | (((long) bArr[i4]) & 255);
    }

    public final int l() {
        byte[] bArr = this.f4128a;
        int i = this.f4129b;
        int i2 = i + 1;
        this.f4129b = i2;
        byte b2 = bArr[i];
        int i3 = i2 + 1;
        this.f4129b = i3;
        byte b3 = bArr[i2];
        int i4 = i3 + 1;
        this.f4129b = i4;
        byte b4 = bArr[i3];
        this.f4129b = i4 + 1;
        return (bArr[i4] & 255) | ((b2 & 255) << 24) | ((b3 & 255) << 16) | ((b4 & 255) << 8);
    }

    public final long m() {
        byte[] bArr = this.f4128a;
        int i = this.f4129b;
        int i2 = i + 1;
        this.f4129b = i2;
        byte b2 = bArr[i];
        int i3 = i2 + 1;
        this.f4129b = i3;
        byte b3 = bArr[i2];
        int i4 = i3 + 1;
        this.f4129b = i4;
        byte b4 = bArr[i3];
        int i5 = i4 + 1;
        this.f4129b = i5;
        byte b5 = bArr[i4];
        int i6 = i5 + 1;
        this.f4129b = i6;
        byte b6 = bArr[i5];
        int i7 = i6 + 1;
        this.f4129b = i7;
        byte b7 = bArr[i6];
        int i8 = i7 + 1;
        this.f4129b = i8;
        byte b8 = bArr[i7];
        this.f4129b = i8 + 1;
        return ((((long) b3) & 255) << 48) | ((((long) b2) & 255) << 56) | ((((long) b4) & 255) << 40) | ((((long) b5) & 255) << 32) | ((((long) b6) & 255) << 24) | ((((long) b7) & 255) << 16) | ((((long) b8) & 255) << 8) | (((long) bArr[i8]) & 255);
    }

    public final int n() {
        int iL = l();
        if (iL >= 0) {
            return iL;
        }
        throw new IllegalStateException(c.a.a.a.a.o(29, "Top bit not zero: ", iL));
    }

    public final long o() {
        long jM = m();
        if (jM >= 0) {
            return jM;
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("Top bit not zero: ");
        sb.append(jM);
        throw new IllegalStateException(sb.toString());
    }

    public final String p(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = this.f4129b;
        int i3 = (i2 + i) - 1;
        String str = new String(this.f4128a, i2, (i3 >= this.f4130c || this.f4128a[i3] != 0) ? i : i - 1);
        this.f4129b += i;
        return str;
    }
}
