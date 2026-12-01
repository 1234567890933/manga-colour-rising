package c.d.b.a.e.d;

import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class z3 extends t3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f9258e;

    public z3(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.f9258e = bArr;
    }

    @Override // c.d.b.a.e.d.t3
    public byte d(int i) {
        return this.f9258e[i];
    }

    @Override // c.d.b.a.e.d.t3
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t3) || g() != ((t3) obj).g()) {
            return false;
        }
        if (g() == 0) {
            return true;
        }
        if (!(obj instanceof z3)) {
            return obj.equals(this);
        }
        z3 z3Var = (z3) obj;
        int i = this.f9178b;
        int i2 = z3Var.f9178b;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int iG = g();
        if (iG > z3Var.g()) {
            int iG2 = g();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(iG);
            sb.append(iG2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (iG > z3Var.g()) {
            throw new IllegalArgumentException(c.a.a.a.a.p(59, "Ran off end of other: 0, ", iG, ", ", z3Var.g()));
        }
        byte[] bArr = this.f9258e;
        byte[] bArr2 = z3Var.f9258e;
        int iU = u() + iG;
        int iU2 = u();
        int iU3 = z3Var.u();
        while (iU2 < iU) {
            if (bArr[iU2] != bArr2[iU3]) {
                return false;
            }
            iU2++;
            iU3++;
        }
        return true;
    }

    @Override // c.d.b.a.e.d.t3
    public int g() {
        return this.f9258e.length;
    }

    @Override // c.d.b.a.e.d.t3
    public final int j(int i, int i2, int i3) {
        byte[] bArr = this.f9258e;
        int iU = u();
        Charset charset = w4.f9221a;
        for (int i4 = iU; i4 < iU + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    @Override // c.d.b.a.e.d.t3
    public final t3 k(int i, int i2) {
        int iS = t3.s(0, i2, g());
        return iS == 0 ? t3.f9176c : new y3(this.f9258e, u(), iS);
    }

    @Override // c.d.b.a.e.d.t3
    public final String o(Charset charset) {
        return new String(this.f9258e, u(), g(), charset);
    }

    @Override // c.d.b.a.e.d.t3
    public final void p(u3 u3Var) throws e4.a {
        ((e4.b) u3Var).Z(this.f9258e, u(), g());
    }

    @Override // c.d.b.a.e.d.t3
    public byte r(int i) {
        return this.f9258e[i];
    }

    @Override // c.d.b.a.e.d.t3
    public final boolean t() {
        int iU = u();
        return m7.b(this.f9258e, iU, g() + iU);
    }

    public int u() {
        return 0;
    }
}
