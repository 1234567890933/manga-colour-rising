package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ck2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f3912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3915d;

    public ck2(byte[] bArr, int i) {
        this.f3912a = bArr;
        this.f3915d = i;
    }

    public final int a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = i >> 3;
        boolean z = false;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            int i9 = this.f3914c;
            if (i9 != 0) {
                byte[] bArr = this.f3912a;
                int i10 = this.f3913b;
                i5 = ((bArr[i10 + 1] & 255) >>> (8 - i9)) | ((bArr[i10] & 255) << i9);
            } else {
                i5 = this.f3912a[this.f3913b];
            }
            i -= 8;
            i7 |= (255 & i5) << i;
            this.f3913b++;
        }
        if (i > 0) {
            int i11 = this.f3914c + i;
            byte b2 = (byte) (255 >> (8 - i));
            byte[] bArr2 = this.f3912a;
            int i12 = this.f3913b;
            if (i11 > 8) {
                int i13 = i12 + 1;
                i4 = (b2 & (((255 & bArr2[i13]) >> (16 - i11)) | ((bArr2[i12] & 255) << (i11 - 8)))) | i7;
                this.f3913b = i13;
            } else {
                i4 = (b2 & ((255 & bArr2[i12]) >> (8 - i11))) | i7;
                if (i11 == 8) {
                    this.f3913b = i12 + 1;
                }
            }
            i7 = i4;
            this.f3914c = i11 % 8;
        }
        int i14 = this.f3913b;
        if (i14 >= 0 && (i2 = this.f3914c) >= 0 && (i14 < (i3 = this.f3915d) || (i14 == i3 && i2 == 0))) {
            z = true;
        }
        wh1.h1(z);
        return i7;
    }
}
