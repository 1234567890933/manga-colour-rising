package c.d.b.a.e.a;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class nk2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f6296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6297b;

    public nk2(List<byte[]> list, int i) {
        this.f6296a = list;
        this.f6297b = i;
    }

    public static nk2 a(dk2 dk2Var) throws qd2 {
        try {
            dk2Var.g(21);
            int i = dk2Var.i() & 3;
            int i2 = dk2Var.i();
            int i3 = dk2Var.f4129b;
            int i4 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                dk2Var.g(1);
                int iJ = dk2Var.j();
                for (int i6 = 0; i6 < iJ; i6++) {
                    int iJ2 = dk2Var.j();
                    i4 += iJ2 + 4;
                    dk2Var.g(iJ2);
                }
            }
            dk2Var.f(i3);
            byte[] bArr = new byte[i4];
            int i7 = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                dk2Var.g(1);
                int iJ3 = dk2Var.j();
                for (int i9 = 0; i9 < iJ3; i9++) {
                    int iJ4 = dk2Var.j();
                    System.arraycopy(ak2.f3511a, 0, bArr, i7, 4);
                    int i10 = i7 + 4;
                    System.arraycopy(dk2Var.f4128a, dk2Var.f4129b, bArr, i10, iJ4);
                    i7 = i10 + iJ4;
                    dk2Var.g(iJ4);
                }
            }
            return new nk2(i4 == 0 ? null : Collections.singletonList(bArr), i + 1);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw new qd2("Error parsing HEVC config", e2);
        }
    }
}
