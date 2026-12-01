package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class r32 extends u32 {
    public final int f;
    public final int g;

    public r32(byte[] bArr, int i, int i2) {
        super(bArr);
        x32.g(i, i + i2, bArr.length);
        this.f = i;
        this.g = i2;
    }

    @Override // c.d.b.a.e.a.u32
    public final int J() {
        return this.f;
    }

    @Override // c.d.b.a.e.a.u32, c.d.b.a.e.a.x32
    public final byte j(int i) {
        x32.d(i, this.g);
        return this.f7618e[this.f + i];
    }

    @Override // c.d.b.a.e.a.u32, c.d.b.a.e.a.x32
    public final byte k(int i) {
        return this.f7618e[this.f + i];
    }

    @Override // c.d.b.a.e.a.u32, c.d.b.a.e.a.x32
    public final int m() {
        return this.g;
    }

    @Override // c.d.b.a.e.a.u32, c.d.b.a.e.a.x32
    public final void p(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.f7618e, this.f + i, bArr, i2, i3);
    }
}
