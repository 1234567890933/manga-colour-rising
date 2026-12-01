package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class x12 extends y12 {
    public x12(byte[] bArr, int i) {
        super(bArr, i);
    }

    @Override // c.d.b.a.e.a.y12
    public final int[] b(int[] iArr, int i) {
        int length = iArr.length;
        if (length != 3) {
            throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(length * 32)));
        }
        int[] iArr2 = new int[16];
        y12.f(iArr2, this.f8470a);
        iArr2[12] = i;
        System.arraycopy(iArr, 0, iArr2, 13, 3);
        return iArr2;
    }

    @Override // c.d.b.a.e.a.y12
    public final int c() {
        return 12;
    }
}
