package d.a.a.j.b;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d.a.a.a f10846e = d.a.a.a.UINT8;

    public c() {
    }

    public c(int[] iArr) {
        super(iArr);
    }

    @Override // d.a.a.j.b.a
    public d.a.a.a e() {
        return f10846e;
    }

    @Override // d.a.a.j.b.a
    public int[] f() {
        this.f10841a.rewind();
        byte[] bArr = new byte[this.f10843c];
        this.f10841a.get(bArr);
        int[] iArr = new int[this.f10843c];
        for (int i = 0; i < this.f10843c; i++) {
            iArr[i] = bArr[i] & 255;
        }
        return iArr;
    }

    @Override // d.a.a.j.b.a
    public int g() {
        return f10846e.d();
    }

    @Override // d.a.a.j.b.a
    public void i(float[] fArr, int[] iArr) {
        c.d.b.b.a.c(fArr, "The array to be loaded cannot be null.");
        int i = 0;
        c.d.b.b.a.b(fArr.length == a.b(iArr), "The size of the array to be loaded does not match the specified shape.");
        c();
        j(iArr);
        this.f10841a.rewind();
        byte[] bArr = new byte[fArr.length];
        int length = fArr.length;
        int i2 = 0;
        while (i < length) {
            bArr[i2] = (byte) Math.max(Math.min(fArr[i], 255.0d), 0.0d);
            i++;
            i2++;
        }
        this.f10841a.put(bArr);
    }
}
