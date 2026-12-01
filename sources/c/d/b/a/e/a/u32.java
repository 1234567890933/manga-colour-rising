package c.d.b.a.e.a;

import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class u32 extends t32 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f7618e;

    public u32(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.f7618e = bArr;
    }

    @Override // c.d.b.a.e.a.t32
    public final boolean I(x32 x32Var, int i, int i2) {
        if (i2 > x32Var.m()) {
            int iM = m();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(iM);
            throw new IllegalArgumentException(sb.toString());
        }
        int i3 = i + i2;
        if (i3 > x32Var.m()) {
            int iM2 = x32Var.m();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            sb2.append(", ");
            sb2.append(iM2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!(x32Var instanceof u32)) {
            return x32Var.t(i, i3).equals(t(0, i2));
        }
        u32 u32Var = (u32) x32Var;
        byte[] bArr = this.f7618e;
        byte[] bArr2 = u32Var.f7618e;
        int iJ = J() + i2;
        int iJ2 = J();
        int iJ3 = u32Var.J() + i;
        while (iJ2 < iJ) {
            if (bArr[iJ2] != bArr2[iJ3]) {
                return false;
            }
            iJ2++;
            iJ3++;
        }
        return true;
    }

    public int J() {
        return 0;
    }

    @Override // c.d.b.a.e.a.x32
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x32) || m() != ((x32) obj).m()) {
            return false;
        }
        if (m() == 0) {
            return true;
        }
        if (!(obj instanceof u32)) {
            return obj.equals(this);
        }
        u32 u32Var = (u32) obj;
        int i = this.f8302b;
        int i2 = u32Var.f8302b;
        if (i == 0 || i2 == 0 || i == i2) {
            return I(u32Var, 0, m());
        }
        return false;
    }

    @Override // c.d.b.a.e.a.x32
    public byte j(int i) {
        return this.f7618e[i];
    }

    @Override // c.d.b.a.e.a.x32
    public byte k(int i) {
        return this.f7618e[i];
    }

    @Override // c.d.b.a.e.a.x32
    public int m() {
        return this.f7618e.length;
    }

    @Override // c.d.b.a.e.a.x32
    public void p(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.f7618e, i, bArr, i2, i3);
    }

    @Override // c.d.b.a.e.a.x32
    public final x32 t(int i, int i2) {
        int iG = x32.g(i, i2, m());
        return iG == 0 ? x32.f8300c : new r32(this.f7618e, J() + i, iG);
    }

    @Override // c.d.b.a.e.a.x32
    public final void u(n32 n32Var) throws e42 {
        ((d42) n32Var).x(this.f7618e, J(), m());
    }

    @Override // c.d.b.a.e.a.x32
    public final String v(Charset charset) {
        return new String(this.f7618e, J(), m(), charset);
    }

    @Override // c.d.b.a.e.a.x32
    public final boolean w() {
        int iJ = J();
        return v72.a(this.f7618e, iJ, m() + iJ);
    }

    @Override // c.d.b.a.e.a.x32
    public final int x(int i, int i2, int i3) {
        int iJ = J() + i2;
        return v72.f7866a.a(i, this.f7618e, iJ, i3 + iJ);
    }

    @Override // c.d.b.a.e.a.x32
    public final int y(int i, int i2, int i3) {
        byte[] bArr = this.f7618e;
        int iJ = J() + i2;
        Charset charset = h52.f4926a;
        for (int i4 = iJ; i4 < iJ + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    @Override // c.d.b.a.e.a.x32
    public final a42 z() {
        byte[] bArr = this.f7618e;
        int iJ = J();
        int iM = m();
        y32 y32Var = new y32(bArr, iJ, iM);
        try {
            y32Var.z(iM);
            return y32Var;
        } catch (j52 e2) {
            throw new IllegalArgumentException(e2);
        }
    }
}
