package b.i.d;

import android.graphics.Path;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char f1411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f1412b;

    public c(char c2, float[] fArr) {
        this.f1411a = c2;
        this.f1412b = fArr;
    }

    public c(c cVar) {
        this.f1411a = cVar.f1411a;
        float[] fArr = cVar.f1412b;
        this.f1412b = b.i.b.e.l(fArr, 0, fArr.length);
    }

    public static void a(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2) {
        double d2;
        double d3;
        double radians = Math.toRadians(f7);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d4 = f;
        double d5 = f2;
        double d6 = (d5 * dSin) + (d4 * dCos);
        double d7 = d4;
        double d8 = f5;
        double d9 = d6 / d8;
        double d10 = f6;
        double d11 = ((d5 * dCos) + (((double) (-f)) * dSin)) / d10;
        double d12 = d5;
        double d13 = f4;
        double d14 = ((d13 * dSin) + (((double) f3) * dCos)) / d8;
        double d15 = ((d13 * dCos) + (((double) (-f3)) * dSin)) / d10;
        double d16 = d9 - d14;
        double d17 = d11 - d15;
        double d18 = (d9 + d14) / 2.0d;
        double d19 = (d11 + d15) / 2.0d;
        double d20 = (d17 * d17) + (d16 * d16);
        if (d20 == 0.0d) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double d21 = (1.0d / d20) - 0.25d;
        if (d21 < 0.0d) {
            Log.w("PathParser", "Points are too far apart " + d20);
            float fSqrt = (float) (Math.sqrt(d20) / 1.99999d);
            a(path, f, f2, f3, f4, f5 * fSqrt, f6 * fSqrt, f7, z, z2);
            return;
        }
        double dSqrt = Math.sqrt(d21);
        double d22 = d16 * dSqrt;
        double d23 = dSqrt * d17;
        if (z == z2) {
            d2 = d18 - d23;
            d3 = d19 + d22;
        } else {
            d2 = d18 + d23;
            d3 = d19 - d22;
        }
        double dAtan2 = Math.atan2(d11 - d3, d9 - d2);
        double dAtan3 = Math.atan2(d15 - d3, d14 - d2) - dAtan2;
        if (z2 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d24 = d2 * d8;
        double d25 = d3 * d10;
        double d26 = (d24 * dCos) - (d25 * dSin);
        double d27 = (d25 * dCos) + (d24 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(radians);
        double dSin2 = Math.sin(radians);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d28 = -d8;
        double d29 = d28 * dCos2;
        double d30 = d10 * dSin2;
        double d31 = (d29 * dSin3) - (d30 * dCos3);
        double d32 = d28 * dSin2;
        double d33 = d10 * dCos2;
        double d34 = (dCos3 * d33) + (dSin3 * d32);
        double d35 = d33;
        double d36 = dAtan3 / ((double) iCeil);
        int i = 0;
        while (i < iCeil) {
            double d37 = dAtan2 + d36;
            double dSin4 = Math.sin(d37);
            double dCos4 = Math.cos(d37);
            double d38 = d36;
            double d39 = (((d8 * dCos2) * dCos4) + d26) - (d30 * dSin4);
            double d40 = d35;
            double d41 = d26;
            double d42 = (d40 * dSin4) + (d8 * dSin2 * dCos4) + d27;
            double d43 = (d29 * dSin4) - (d30 * dCos4);
            double d44 = (dCos4 * d40) + (dSin4 * d32);
            double d45 = d37 - dAtan2;
            double dTan = Math.tan(d45 / 2.0d);
            double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d45)) / 3.0d;
            path.rLineTo(0.0f, 0.0f);
            path.cubicTo((float) ((d31 * dSqrt2) + d7), (float) ((d34 * dSqrt2) + d12), (float) (d39 - (dSqrt2 * d43)), (float) (d42 - (dSqrt2 * d44)), (float) d39, (float) d42);
            i++;
            dAtan2 = d37;
            d32 = d32;
            dCos2 = dCos2;
            iCeil = iCeil;
            d34 = d44;
            d8 = d8;
            d31 = d43;
            d7 = d39;
            d12 = d42;
            d26 = d41;
            d36 = d38;
            d35 = d40;
        }
    }

    public static void b(c[] cVarArr, Path path) {
        int i;
        int i2;
        float[] fArr;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        int i3 = 6;
        float[] fArr2 = new float[6];
        char c2 = 'm';
        int i4 = 0;
        char c3 = 'm';
        int i5 = 0;
        while (i5 < cVarArr.length) {
            char c4 = cVarArr[i5].f1411a;
            float[] fArr3 = cVarArr[i5].f1412b;
            float f19 = fArr2[i4];
            float f20 = fArr2[1];
            float f21 = fArr2[2];
            float f22 = fArr2[3];
            float f23 = fArr2[4];
            float f24 = fArr2[5];
            switch (c4) {
                case 'A':
                case 'a':
                    i = 7;
                    break;
                case 'C':
                case 'c':
                    i = i3;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f23, f24);
                    f19 = f23;
                    f21 = f19;
                    f20 = f24;
                    f22 = f20;
                default:
                    i = 2;
                    break;
            }
            float f25 = f23;
            float f26 = f24;
            float f27 = f19;
            float f28 = f20;
            int i6 = i4;
            while (i6 < fArr3.length) {
                if (c4 != 'A') {
                    if (c4 != 'C') {
                        if (c4 == 'H') {
                            i2 = i6;
                            fArr = fArr3;
                            c4 = c4;
                            i5 = i5;
                            int i7 = i2 + 0;
                            path.lineTo(fArr[i7], f28);
                            f27 = fArr[i7];
                        } else if (c4 == 'Q') {
                            i2 = i6;
                            fArr = fArr3;
                            int i8 = i2 + 0;
                            int i9 = i2 + 1;
                            int i10 = i2 + 2;
                            int i11 = i2 + 3;
                            path.quadTo(fArr[i8], fArr[i9], fArr[i10], fArr[i11]);
                            f = fArr[i8];
                            f2 = fArr[i9];
                            f27 = fArr[i10];
                            f28 = fArr[i11];
                        } else if (c4 == 'V') {
                            i2 = i6;
                            fArr = fArr3;
                            c4 = c4;
                            i5 = i5;
                            int i12 = i2 + 0;
                            path.lineTo(f27, fArr[i12]);
                            f28 = fArr[i12];
                        } else if (c4 != 'a') {
                            if (c4 != 'c') {
                                if (c4 == 'h') {
                                    i2 = i6;
                                    int i13 = i2 + 0;
                                    path.rLineTo(fArr3[i13], 0.0f);
                                    f27 += fArr3[i13];
                                } else if (c4 != 'q') {
                                    if (c4 == 'v') {
                                        i2 = i6;
                                        int i14 = i2 + 0;
                                        path.rLineTo(0.0f, fArr3[i14]);
                                        f10 = fArr3[i14];
                                    } else if (c4 == 'L') {
                                        i2 = i6;
                                        int i15 = i2 + 0;
                                        int i16 = i2 + 1;
                                        path.lineTo(fArr3[i15], fArr3[i16]);
                                        f27 = fArr3[i15];
                                        f28 = fArr3[i16];
                                    } else if (c4 == 'M') {
                                        i2 = i6;
                                        int i17 = i2 + 0;
                                        float f29 = fArr3[i17];
                                        int i18 = i2 + 1;
                                        float f30 = fArr3[i18];
                                        if (i2 > 0) {
                                            path.lineTo(fArr3[i17], fArr3[i18]);
                                            f27 = f29;
                                            f28 = f30;
                                        } else {
                                            path.moveTo(fArr3[i17], fArr3[i18]);
                                            f25 = f29;
                                            f26 = f30;
                                            f27 = f25;
                                            f28 = f26;
                                        }
                                    } else if (c4 == 'S') {
                                        i2 = i6;
                                        float f31 = f28;
                                        float f32 = f27;
                                        if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                                            f11 = (f31 * 2.0f) - f22;
                                            f12 = (f32 * 2.0f) - f21;
                                        } else {
                                            f12 = f32;
                                            f11 = f31;
                                        }
                                        int i19 = i2 + 0;
                                        int i20 = i2 + 1;
                                        int i21 = i2 + 2;
                                        int i22 = i2 + 3;
                                        path.cubicTo(f12, f11, fArr3[i19], fArr3[i20], fArr3[i21], fArr3[i22]);
                                        float f33 = fArr3[i19];
                                        float f34 = fArr3[i20];
                                        f9 = fArr3[i21];
                                        f8 = fArr3[i22];
                                        f21 = f33;
                                        f22 = f34;
                                        f27 = f9;
                                        f28 = f8;
                                    } else if (c4 == 'T') {
                                        i2 = i6;
                                        float f35 = f28;
                                        float f36 = f27;
                                        if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                                            f13 = (f36 * 2.0f) - f21;
                                            f14 = (f35 * 2.0f) - f22;
                                        } else {
                                            f13 = f36;
                                            f14 = f35;
                                        }
                                        int i23 = i2 + 0;
                                        int i24 = i2 + 1;
                                        path.quadTo(f13, f14, fArr3[i23], fArr3[i24]);
                                        f22 = f14;
                                        f21 = f13;
                                        fArr = fArr3;
                                        c4 = c4;
                                        i5 = i5;
                                        f27 = fArr3[i23];
                                        f28 = fArr3[i24];
                                    } else if (c4 == 'l') {
                                        i2 = i6;
                                        int i25 = i2 + 0;
                                        int i26 = i2 + 1;
                                        path.rLineTo(fArr3[i25], fArr3[i26]);
                                        f27 += fArr3[i25];
                                        f10 = fArr3[i26];
                                    } else if (c4 == c2) {
                                        i2 = i6;
                                        int i27 = i2 + 0;
                                        f27 += fArr3[i27];
                                        int i28 = i2 + 1;
                                        f28 += fArr3[i28];
                                        if (i2 > 0) {
                                            path.rLineTo(fArr3[i27], fArr3[i28]);
                                        } else {
                                            path.rMoveTo(fArr3[i27], fArr3[i28]);
                                            f26 = f28;
                                            f25 = f27;
                                            f27 = f25;
                                            f28 = f26;
                                        }
                                    } else if (c4 != 's') {
                                        if (c4 == 't') {
                                            if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                                                f17 = f27 - f21;
                                                f18 = f28 - f22;
                                            } else {
                                                f18 = 0.0f;
                                                f17 = 0.0f;
                                            }
                                            int i29 = i6 + 0;
                                            int i30 = i6 + 1;
                                            path.rQuadTo(f17, f18, fArr3[i29], fArr3[i30]);
                                            float f37 = f17 + f27;
                                            float f38 = f18 + f28;
                                            f27 += fArr3[i29];
                                            f28 += fArr3[i30];
                                            f22 = f38;
                                            f21 = f37;
                                        }
                                        i2 = i6;
                                    } else {
                                        if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                                            f15 = f28 - f22;
                                            f16 = f27 - f21;
                                        } else {
                                            f16 = 0.0f;
                                            f15 = 0.0f;
                                        }
                                        int i31 = i6 + 0;
                                        int i32 = i6 + 1;
                                        int i33 = i6 + 2;
                                        int i34 = i6 + 3;
                                        i2 = i6;
                                        f3 = f28;
                                        float f39 = f27;
                                        path.rCubicTo(f16, f15, fArr3[i31], fArr3[i32], fArr3[i33], fArr3[i34]);
                                        f4 = fArr3[i31] + f39;
                                        f5 = fArr3[i32] + f3;
                                        f6 = f39 + fArr3[i33];
                                        f7 = fArr3[i34];
                                    }
                                    f28 += f10;
                                } else {
                                    i2 = i6;
                                    f3 = f28;
                                    float f40 = f27;
                                    int i35 = i2 + 0;
                                    int i36 = i2 + 1;
                                    int i37 = i2 + 2;
                                    int i38 = i2 + 3;
                                    path.rQuadTo(fArr3[i35], fArr3[i36], fArr3[i37], fArr3[i38]);
                                    f4 = fArr3[i35] + f40;
                                    f5 = fArr3[i36] + f3;
                                    float f41 = f40 + fArr3[i37];
                                    float f42 = fArr3[i38];
                                    f6 = f41;
                                    f7 = f42;
                                }
                                fArr = fArr3;
                                c4 = c4;
                                i5 = i5;
                            } else {
                                i2 = i6;
                                f3 = f28;
                                float f43 = f27;
                                int i39 = i2 + 2;
                                int i40 = i2 + 3;
                                int i41 = i2 + 4;
                                int i42 = i2 + 5;
                                path.rCubicTo(fArr3[i2 + 0], fArr3[i2 + 1], fArr3[i39], fArr3[i40], fArr3[i41], fArr3[i42]);
                                f4 = fArr3[i39] + f43;
                                f5 = fArr3[i40] + f3;
                                f6 = f43 + fArr3[i41];
                                f7 = fArr3[i42];
                            }
                            f8 = f3 + f7;
                            f21 = f4;
                            f22 = f5;
                            f9 = f6;
                            f27 = f9;
                            f28 = f8;
                            fArr = fArr3;
                            c4 = c4;
                            i5 = i5;
                        } else {
                            i2 = i6;
                            float f44 = f28;
                            float f45 = f27;
                            int i43 = i2 + 5;
                            int i44 = i2 + 6;
                            fArr = fArr3;
                            a(path, f45, f44, fArr3[i43] + f45, fArr3[i44] + f44, fArr3[i2 + 0], fArr3[i2 + 1], fArr3[i2 + 2], fArr3[i2 + 3] != 0.0f, fArr3[i2 + 4] != 0.0f);
                            f27 = f45 + fArr[i43];
                            f28 = f44 + fArr[i44];
                        }
                        i6 = i2 + i;
                        c3 = c4;
                        c4 = c3;
                        fArr3 = fArr;
                        i5 = i5;
                        c2 = 'm';
                        i4 = 0;
                    } else {
                        i2 = i6;
                        fArr = fArr3;
                        int i45 = i2 + 2;
                        int i46 = i2 + 3;
                        int i47 = i2 + 4;
                        int i48 = i2 + 5;
                        path.cubicTo(fArr[i2 + 0], fArr[i2 + 1], fArr[i45], fArr[i46], fArr[i47], fArr[i48]);
                        float f46 = fArr[i47];
                        float f47 = fArr[i48];
                        f = fArr[i45];
                        f27 = f46;
                        f28 = f47;
                        f2 = fArr[i46];
                    }
                    f21 = f;
                    f22 = f2;
                    i6 = i2 + i;
                    c3 = c4;
                    c4 = c3;
                    fArr3 = fArr;
                    i5 = i5;
                    c2 = 'm';
                    i4 = 0;
                } else {
                    i2 = i6;
                    fArr = fArr3;
                    int i49 = i2 + 5;
                    int i50 = i2 + 6;
                    a(path, f27, f28, fArr[i49], fArr[i50], fArr[i2 + 0], fArr[i2 + 1], fArr[i2 + 2], fArr[i2 + 3] != 0.0f, fArr[i2 + 4] != 0.0f);
                    f27 = fArr[i49];
                    f28 = fArr[i50];
                }
                f22 = f28;
                f21 = f27;
                i6 = i2 + i;
                c3 = c4;
                c4 = c3;
                fArr3 = fArr;
                i5 = i5;
                c2 = 'm';
                i4 = 0;
            }
            int i51 = i5;
            fArr2[i4] = f27;
            fArr2[1] = f28;
            fArr2[2] = f21;
            fArr2[3] = f22;
            fArr2[4] = f25;
            fArr2[5] = f26;
            i5 = i51 + 1;
            i3 = 6;
            c2 = 'm';
            c3 = cVarArr[i51].f1411a;
        }
    }
}
