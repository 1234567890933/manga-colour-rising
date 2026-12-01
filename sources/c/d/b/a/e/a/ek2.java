package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ek2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f4350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4353d = 0;

    public ek2(byte[] bArr, int i, int i2) {
        this.f4350a = bArr;
        this.f4352c = i;
        this.f4351b = i2;
        g();
    }

    public final void a(int i) {
        int i2 = this.f4352c;
        int i3 = (i >> 3) + i2;
        this.f4352c = i3;
        int i4 = this.f4353d + (i & 7);
        this.f4353d = i4;
        if (i4 > 7) {
            this.f4352c = i3 + 1;
            this.f4353d = i4 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.f4352c) {
                g();
                return;
            } else if (f(i2)) {
                this.f4352c++;
                i2 += 2;
            }
        }
    }

    public final boolean b() {
        return c(1) == 1;
    }

    public final int c(int i) {
        int i2;
        int i3;
        int i4 = i >> 3;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            int i7 = f(this.f4352c + 1) ? this.f4352c + 2 : this.f4352c + 1;
            int i8 = this.f4353d;
            if (i8 != 0) {
                byte[] bArr = this.f4350a;
                i3 = ((bArr[i7] & 255) >>> (8 - i8)) | ((bArr[this.f4352c] & 255) << i8);
            } else {
                i3 = this.f4350a[this.f4352c];
            }
            i -= 8;
            i5 |= (255 & i3) << i;
            this.f4352c = i7;
        }
        if (i > 0) {
            int i9 = this.f4353d + i;
            byte b2 = (byte) (255 >> (8 - i));
            int i10 = f(this.f4352c + 1) ? this.f4352c + 2 : this.f4352c + 1;
            byte[] bArr2 = this.f4350a;
            int i11 = this.f4352c;
            if (i9 > 8) {
                i2 = (b2 & (((255 & bArr2[i10]) >> (16 - i9)) | ((bArr2[i11] & 255) << (i9 - 8)))) | i5;
            } else {
                i2 = (b2 & ((255 & bArr2[i11]) >> (8 - i9))) | i5;
                if (i9 == 8) {
                }
                i5 = i2;
                this.f4353d = i9 % 8;
            }
            this.f4352c = i10;
            i5 = i2;
            this.f4353d = i9 % 8;
        }
        g();
        return i5;
    }

    public final int d() {
        int iE = e();
        return ((iE + 1) / 2) * (iE % 2 == 0 ? -1 : 1);
    }

    public final int e() {
        int i = 0;
        while (!b()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? c(i) : 0);
    }

    public final boolean f(int i) {
        if (i < 2 || i >= this.f4351b) {
            return false;
        }
        byte[] bArr = this.f4350a;
        return bArr[i] == 3 && bArr[i + (-2)] == 0 && bArr[i + (-1)] == 0;
    }

    public final void g() {
        int i;
        int i2;
        int i3 = this.f4352c;
        boolean z = true;
        if (i3 < 0 || (i = this.f4353d) < 0 || i >= 8 || (i3 >= (i2 = this.f4351b) && (i3 != i2 || i != 0))) {
            z = false;
        }
        wh1.h1(z);
    }
}
