package c.d.b.a.e.a;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class re2 implements ae2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f7083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7084e;
    public int[] f;
    public ByteBuffer g;
    public ByteBuffer h;
    public boolean i;

    public re2() {
        ByteBuffer byteBuffer = ae2.f3467a;
        this.g = byteBuffer;
        this.h = byteBuffer;
        this.f7081b = -1;
        this.f7082c = -1;
    }

    @Override // c.d.b.a.e.a.ae2
    public final boolean a() {
        return this.f7084e;
    }

    @Override // c.d.b.a.e.a.ae2
    public final int b() {
        int[] iArr = this.f;
        return iArr == null ? this.f7081b : iArr.length;
    }

    @Override // c.d.b.a.e.a.ae2
    public final boolean c(int i, int i2, int i3) throws zd2 {
        boolean z = !Arrays.equals(this.f7083d, this.f);
        int[] iArr = this.f7083d;
        this.f = iArr;
        if (iArr == null) {
            this.f7084e = false;
            return z;
        }
        if (i3 != 2) {
            throw new zd2(i, i2, i3);
        }
        if (!z && this.f7082c == i && this.f7081b == i2) {
            return false;
        }
        this.f7082c = i;
        this.f7081b = i2;
        this.f7084e = i2 != iArr.length;
        int i4 = 0;
        while (true) {
            int[] iArr2 = this.f;
            if (i4 >= iArr2.length) {
                return true;
            }
            int i5 = iArr2[i4];
            if (i5 >= i2) {
                throw new zd2(i, i2, 2);
            }
            this.f7084e = (i5 != i4) | this.f7084e;
            i4++;
        }
    }

    @Override // c.d.b.a.e.a.ae2
    public final void d() {
        this.i = true;
    }

    @Override // c.d.b.a.e.a.ae2
    public final int e() {
        return 2;
    }

    @Override // c.d.b.a.e.a.ae2
    public final boolean f() {
        return this.i && this.h == ae2.f3467a;
    }

    @Override // c.d.b.a.e.a.ae2
    public final ByteBuffer g() {
        ByteBuffer byteBuffer = this.h;
        this.h = ae2.f3467a;
        return byteBuffer;
    }

    @Override // c.d.b.a.e.a.ae2
    public final void h() {
        i();
        this.g = ae2.f3467a;
        this.f7081b = -1;
        this.f7082c = -1;
        this.f = null;
        this.f7084e = false;
    }

    @Override // c.d.b.a.e.a.ae2
    public final void i() {
        this.h = ae2.f3467a;
        this.i = false;
    }

    @Override // c.d.b.a.e.a.ae2
    public final void j(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = this.f7081b;
        int length = ((iLimit - iPosition) / (i + i)) * this.f.length;
        int i2 = length + length;
        if (this.g.capacity() < i2) {
            this.g = ByteBuffer.allocateDirect(i2).order(ByteOrder.nativeOrder());
        } else {
            this.g.clear();
        }
        while (iPosition < iLimit) {
            for (int i3 : this.f) {
                this.g.putShort(byteBuffer.getShort(i3 + i3 + iPosition));
            }
            int i4 = this.f7081b;
            iPosition += i4 + i4;
        }
        byteBuffer.position(iLimit);
        this.g.flip();
        this.h = this.g;
    }
}
