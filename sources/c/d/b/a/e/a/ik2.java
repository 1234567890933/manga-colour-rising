package c.d.b.a.e.a;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ik2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f5215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5217c;

    public ik2(List list, int i, float f) {
        this.f5215a = list;
        this.f5216b = i;
        this.f5217c = f;
    }

    public static ik2 a(dk2 dk2Var) throws qd2 {
        try {
            dk2Var.g(4);
            int i = (dk2Var.i() & 3) + 1;
            if (i == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int i2 = dk2Var.i() & 31;
            for (int i3 = 0; i3 < i2; i3++) {
                arrayList.add(b(dk2Var));
            }
            int i4 = dk2Var.i();
            for (int i5 = 0; i5 < i4; i5++) {
                arrayList.add(b(dk2Var));
            }
            float f = 1.0f;
            if (i2 > 0) {
                ek2 ek2Var = new ek2((byte[]) arrayList.get(0), i, ((byte[]) arrayList.get(0)).length);
                ek2Var.a(8);
                int iC = ek2Var.c(8);
                ek2Var.a(16);
                ek2Var.e();
                if (iC == 100 || iC == 110 || iC == 122 || iC == 244 || iC == 44 || iC == 83 || iC == 86 || iC == 118 || iC == 128 || iC == 138) {
                    int iE = ek2Var.e();
                    if (iE == 3) {
                        ek2Var.b();
                        iE = 3;
                    }
                    ek2Var.e();
                    ek2Var.e();
                    ek2Var.a(1);
                    if (ek2Var.b()) {
                        int i6 = iE != 3 ? 8 : 12;
                        int i7 = 0;
                        while (i7 < i6) {
                            if (ek2Var.b()) {
                                int i8 = i7 < 6 ? 16 : 64;
                                int iD = 8;
                                int i9 = 8;
                                for (int i10 = 0; i10 < i8; i10++) {
                                    if (iD != 0) {
                                        iD = ((ek2Var.d() + i9) + 256) % 256;
                                    }
                                    if (iD != 0) {
                                        i9 = iD;
                                    }
                                }
                            }
                            i7++;
                        }
                    }
                }
                ek2Var.e();
                int iE2 = ek2Var.e();
                if (iE2 == 0) {
                    ek2Var.e();
                } else if (iE2 == 1) {
                    ek2Var.b();
                    ek2Var.d();
                    ek2Var.d();
                    long jE = ek2Var.e();
                    for (int i11 = 0; i11 < jE; i11++) {
                        ek2Var.e();
                    }
                }
                ek2Var.e();
                ek2Var.a(1);
                ek2Var.e();
                ek2Var.e();
                if (!ek2Var.b()) {
                    ek2Var.a(1);
                }
                ek2Var.a(1);
                if (ek2Var.b()) {
                    ek2Var.e();
                    ek2Var.e();
                    ek2Var.e();
                    ek2Var.e();
                }
                if (ek2Var.b() && ek2Var.b()) {
                    int iC2 = ek2Var.c(8);
                    if (iC2 == 255) {
                        int iC3 = ek2Var.c(16);
                        int iC4 = ek2Var.c(16);
                        if (iC3 != 0 && iC4 != 0) {
                            f = iC3 / iC4;
                        }
                    } else if (iC2 < 17) {
                        f = ak2.f3512b[iC2];
                    } else {
                        StringBuilder sb = new StringBuilder(46);
                        sb.append("Unexpected aspect_ratio_idc value: ");
                        sb.append(iC2);
                        Log.w("NalUnitUtil", sb.toString());
                    }
                }
            }
            return new ik2(arrayList, i, f);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw new qd2("Error parsing AVC config", e2);
        }
    }

    public static byte[] b(dk2 dk2Var) {
        int iJ = dk2Var.j();
        int i = dk2Var.f4129b;
        dk2Var.g(iJ);
        byte[] bArr = dk2Var.f4128a;
        byte[] bArr2 = new byte[iJ + 4];
        System.arraycopy(wj2.f8170a, 0, bArr2, 0, 4);
        System.arraycopy(bArr, i, bArr2, 4, iJ);
        return bArr2;
    }
}
