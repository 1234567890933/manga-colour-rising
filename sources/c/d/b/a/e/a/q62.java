package c.d.b.a.e.a;

import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class q62 extends x32 {
    public static final int[] j = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6822e;
    public final x32 f;
    public final x32 g;
    public final int h;
    public final int i;

    public q62(x32 x32Var, x32 x32Var2) {
        this.f = x32Var;
        this.g = x32Var2;
        int iM = x32Var.m();
        this.h = iM;
        this.f6822e = x32Var2.m() + iM;
        this.i = Math.max(x32Var.r(), x32Var2.r()) + 1;
    }

    public static x32 I(x32 x32Var, x32 x32Var2) {
        int iM = x32Var.m();
        int iM2 = x32Var2.m();
        byte[] bArr = new byte[iM + iM2];
        x32Var.G(bArr, 0, 0, iM);
        x32Var2.G(bArr, 0, iM, iM2);
        return new u32(bArr);
    }

    public static int J(int i) {
        int[] iArr = j;
        if (i >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i];
    }

    @Override // c.d.b.a.e.a.x32
    /* JADX INFO: renamed from: A */
    public final p32 iterator() {
        return new m62(this);
    }

    @Override // c.d.b.a.e.a.x32
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x32)) {
            return false;
        }
        x32 x32Var = (x32) obj;
        if (this.f6822e != x32Var.m()) {
            return false;
        }
        if (this.f6822e == 0) {
            return true;
        }
        int i = this.f8302b;
        int i2 = x32Var.f8302b;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        o62 o62Var = new o62(this, null);
        t32 t32VarA = o62Var.next();
        o62 o62Var2 = new o62(x32Var, null);
        t32 t32VarA2 = o62Var2.next();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int iM = t32VarA.m() - i3;
            int iM2 = t32VarA2.m() - i4;
            int iMin = Math.min(iM, iM2);
            if (!(i3 == 0 ? t32VarA.I(t32VarA2, i4, iMin) : t32VarA2.I(t32VarA, i3, iMin))) {
                return false;
            }
            i5 += iMin;
            int i6 = this.f6822e;
            if (i5 >= i6) {
                if (i5 == i6) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == iM) {
                t32VarA = o62Var.next();
                i3 = 0;
            } else {
                i3 += iMin;
            }
            if (iMin == iM2) {
                t32VarA = t32VarA;
                t32VarA2 = o62Var2.next();
                i4 = 0;
            } else {
                t32VarA = t32VarA;
                i4 += iMin;
            }
        }
    }

    @Override // c.d.b.a.e.a.x32, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
        return new m62(this);
    }

    @Override // c.d.b.a.e.a.x32
    public final byte j(int i) {
        x32.d(i, this.f6822e);
        return k(i);
    }

    @Override // c.d.b.a.e.a.x32
    public final byte k(int i) {
        int i2 = this.h;
        return i < i2 ? this.f.k(i) : this.g.k(i - i2);
    }

    @Override // c.d.b.a.e.a.x32
    public final int m() {
        return this.f6822e;
    }

    @Override // c.d.b.a.e.a.x32
    public final void p(byte[] bArr, int i, int i2, int i3) {
        int i4 = this.h;
        if (i + i3 <= i4) {
            this.f.p(bArr, i, i2, i3);
        } else {
            if (i >= i4) {
                this.g.p(bArr, i - i4, i2, i3);
                return;
            }
            int i5 = i4 - i;
            this.f.p(bArr, i, i2, i5);
            this.g.p(bArr, 0, i2 + i5, i3 - i5);
        }
    }

    @Override // c.d.b.a.e.a.x32
    public final int r() {
        return this.i;
    }

    @Override // c.d.b.a.e.a.x32
    public final boolean s() {
        return this.f6822e >= J(this.i);
    }

    @Override // c.d.b.a.e.a.x32
    public final x32 t(int i, int i2) {
        int iG = x32.g(i, i2, this.f6822e);
        if (iG == 0) {
            return x32.f8300c;
        }
        if (iG == this.f6822e) {
            return this;
        }
        int i3 = this.h;
        if (i2 <= i3) {
            return this.f.t(i, i2);
        }
        if (i >= i3) {
            return this.g.t(i - i3, i2 - i3);
        }
        x32 x32Var = this.f;
        return new q62(x32Var.t(i, x32Var.m()), this.g.t(0, i2 - this.h));
    }

    @Override // c.d.b.a.e.a.x32
    public final void u(n32 n32Var) {
        this.f.u(n32Var);
        this.g.u(n32Var);
    }

    @Override // c.d.b.a.e.a.x32
    public final String v(Charset charset) {
        return new String(H(), charset);
    }

    @Override // c.d.b.a.e.a.x32
    public final boolean w() {
        int iX = this.f.x(0, 0, this.h);
        x32 x32Var = this.g;
        return x32Var.x(iX, 0, x32Var.m()) == 0;
    }

    @Override // c.d.b.a.e.a.x32
    public final int x(int i, int i2, int i3) {
        int i4 = this.h;
        if (i2 + i3 <= i4) {
            return this.f.x(i, i2, i3);
        }
        if (i2 >= i4) {
            return this.g.x(i, i2 - i4, i3);
        }
        int i5 = i4 - i2;
        return this.g.x(this.f.x(i, i2, i5), 0, i3 - i5);
    }

    @Override // c.d.b.a.e.a.x32
    public final int y(int i, int i2, int i3) {
        int i4 = this.h;
        if (i2 + i3 <= i4) {
            return this.f.y(i, i2, i3);
        }
        if (i2 >= i4) {
            return this.g.y(i, i2 - i4, i3);
        }
        int i5 = i4 - i2;
        return this.g.y(this.f.y(i, i2, i5), 0, i3 - i5);
    }

    @Override // c.d.b.a.e.a.x32
    public final a42 z() {
        return new z32(new p62(this));
    }
}
