package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class y3 extends z3 {
    public final int f;
    public final int g;

    public y3(byte[] bArr, int i, int i2) {
        super(bArr);
        t3.s(i, i + i2, bArr.length);
        this.f = i;
        this.g = i2;
    }

    @Override // c.d.b.a.e.d.z3, c.d.b.a.e.d.t3
    public final byte d(int i) {
        int i2 = this.g;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.f9258e[this.f + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(c.a.a.a.a.o(22, "Index < 0: ", i));
        }
        throw new ArrayIndexOutOfBoundsException(c.a.a.a.a.p(40, "Index > length: ", i, ", ", i2));
    }

    @Override // c.d.b.a.e.d.z3, c.d.b.a.e.d.t3
    public final int g() {
        return this.g;
    }

    @Override // c.d.b.a.e.d.z3, c.d.b.a.e.d.t3
    public final byte r(int i) {
        return this.f9258e[this.f + i];
    }

    @Override // c.d.b.a.e.d.z3
    public final int u() {
        return this.f;
    }
}
