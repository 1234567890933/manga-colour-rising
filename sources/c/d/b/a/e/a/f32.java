package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class f32 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f4472a = new byte[256];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4474c;

    public f32(byte[] bArr) {
        for (int i = 0; i < 256; i++) {
            this.f4472a[i] = (byte) i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            byte[] bArr2 = this.f4472a;
            byte b2 = bArr2[i3];
            i2 = (i2 + b2 + bArr[i3 % bArr.length]) & 255;
            bArr2[i3] = bArr2[i2];
            bArr2[i2] = b2;
        }
        this.f4473b = 0;
        this.f4474c = 0;
    }
}
