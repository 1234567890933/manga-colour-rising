package c.d.b.a.e.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class we2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8139e;
    public final short[] f;
    public int g;
    public short[] h;
    public int i;
    public short[] j;
    public int k;
    public short[] l;
    public int q;
    public int r;
    public int s;
    public int t;
    public int v;
    public int w;
    public int x;
    public int m = 0;
    public int n = 0;
    public int u = 0;
    public float o = 1.0f;
    public float p = 1.0f;

    public we2(int i, int i2) {
        this.f8135a = i;
        this.f8136b = i2;
        this.f8137c = i / 400;
        int i3 = i / 65;
        this.f8138d = i3;
        int i4 = i3 + i3;
        this.f8139e = i4;
        this.f = new short[i4];
        this.g = i4;
        int i5 = i2 * i4;
        this.h = new short[i5];
        this.i = i4;
        this.j = new short[i5];
        this.k = i4;
        this.l = new short[i5];
    }

    public static void g(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr3[i8] * i10) + ((i - i10) * sArr2[i9])) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }

    public final void a(int i) {
        int i2 = this.r;
        int i3 = this.i;
        if (i2 + i > i3) {
            int i4 = (i3 / 2) + i + i3;
            this.i = i4;
            this.j = Arrays.copyOf(this.j, i4 * this.f8136b);
        }
    }

    public final void b(int i) {
        int i2 = this.q;
        int i3 = this.g;
        if (i2 + i > i3) {
            int i4 = (i3 / 2) + i + i3;
            this.g = i4;
            this.h = Arrays.copyOf(this.h, i4 * this.f8136b);
        }
    }

    public final void c(short[] sArr, int i, int i2) {
        a(i2);
        int i3 = this.f8136b;
        System.arraycopy(sArr, i * i3, this.j, this.r * i3, i3 * i2);
        this.r += i2;
    }

    public final void d(short[] sArr, int i, int i2) {
        int i3 = this.f8139e / i2;
        int i4 = this.f8136b;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.f[i7] = (short) (i8 / i5);
        }
    }

    public final int e(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.f8136b;
        int i5 = 1;
        int i6 = 255;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int i9 = 0;
            for (int i10 = 0; i10 < i2; i10++) {
                short s = sArr[i4 + i10];
                short s2 = sArr[i4 + i2 + i10];
                i9 += s >= s2 ? s - s2 : s2 - s;
            }
            int i11 = i9 * i7;
            int i12 = i5 * i2;
            if (i11 < i12) {
                i5 = i9;
            }
            if (i11 < i12) {
                i7 = i2;
            }
            int i13 = i9 * i6;
            int i14 = i8 * i2;
            if (i13 > i14) {
                i8 = i9;
            }
            if (i13 > i14) {
                i6 = i2;
            }
            i2++;
        }
        this.w = i5 / i7;
        this.x = i8 / i6;
        return i7;
    }

    public final void f() {
        int iE;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = this.r;
        float f = this.o / this.p;
        double d2 = f;
        int i9 = 1;
        if (d2 > 1.00001d || d2 < 0.99999d) {
            int i10 = this.q;
            if (i10 >= this.f8139e) {
                int i11 = 0;
                while (true) {
                    int i12 = this.t;
                    if (i12 > 0) {
                        int iMin = Math.min(this.f8139e, i12);
                        c(this.h, i11, iMin);
                        this.t -= iMin;
                        i11 += iMin;
                    } else {
                        short[] sArr = this.h;
                        int i13 = this.f8135a;
                        int i14 = i13 > 4000 ? i13 / 4000 : i9;
                        if (this.f8136b == i9 && i14 == i9) {
                            iE = e(sArr, i11, this.f8137c, this.f8138d);
                        } else {
                            d(sArr, i11, i14);
                            int iE2 = e(this.f, 0, this.f8137c / i14, this.f8138d / i14);
                            if (i14 != i9) {
                                int i15 = iE2 * i14;
                                int i16 = i14 * 4;
                                int i17 = i15 - i16;
                                int i18 = i15 + i16;
                                int i19 = this.f8137c;
                                if (i17 < i19) {
                                    i17 = i19;
                                }
                                int i20 = this.f8138d;
                                if (i18 > i20) {
                                    i18 = i20;
                                }
                                if (this.f8136b == i9) {
                                    iE = e(sArr, i11, i17, i18);
                                } else {
                                    d(sArr, i11, i9);
                                    iE = e(this.f, 0, i17, i18);
                                }
                            } else {
                                iE = iE2;
                            }
                        }
                        int i21 = this.w;
                        int i22 = (i21 == 0 || (i3 = this.u) == 0 || this.x > i21 * 3 || i21 + i21 <= this.v * 3) ? iE : i3;
                        this.v = i21;
                        this.u = iE;
                        if (d2 > 1.0d) {
                            short[] sArr2 = this.h;
                            if (f >= 2.0f) {
                                i2 = (int) (i22 / ((-1.0f) + f));
                            } else {
                                this.t = (int) (((2.0f - f) * i22) / ((-1.0f) + f));
                                i2 = i22;
                            }
                            a(i2);
                            int i23 = i2;
                            g(i2, this.f8136b, this.j, this.r, sArr2, i11, sArr2, i11 + i22);
                            this.r += i23;
                            i11 = i22 + i23 + i11;
                        } else {
                            int i24 = i22;
                            short[] sArr3 = this.h;
                            if (f < 0.5f) {
                                i = (int) ((i24 * f) / (1.0f - f));
                            } else {
                                this.t = (int) ((((f + f) - 1.0f) * i24) / (1.0f - f));
                                i = i24;
                            }
                            int i25 = i24 + i;
                            a(i25);
                            int i26 = this.f8136b;
                            System.arraycopy(sArr3, i11 * i26, this.j, this.r * i26, i26 * i24);
                            g(i, this.f8136b, this.j, this.r + i24, sArr3, i24 + i11, sArr3, i11);
                            this.r += i25;
                            i11 += i;
                        }
                    }
                    if (this.f8139e + i11 > i10) {
                        break;
                    } else {
                        i9 = 1;
                    }
                }
                int i27 = this.q - i11;
                short[] sArr4 = this.h;
                int i28 = this.f8136b;
                System.arraycopy(sArr4, i11 * i28, sArr4, 0, i28 * i27);
                this.q = i27;
            }
        } else {
            c(this.h, 0, this.q);
            this.q = 0;
        }
        float f2 = this.p;
        if (f2 == 1.0f || this.r == i8) {
            return;
        }
        int i29 = this.f8135a;
        int i30 = (int) (i29 / f2);
        while (true) {
            if (i30 <= 16384 && i29 <= 16384) {
                break;
            }
            i30 /= 2;
            i29 /= 2;
        }
        int i31 = this.r - i8;
        int i32 = this.s;
        int i33 = this.k;
        if (i32 + i31 > i33) {
            int i34 = (i33 / 2) + i31 + i33;
            this.k = i34;
            this.l = Arrays.copyOf(this.l, i34 * this.f8136b);
        }
        short[] sArr5 = this.j;
        int i35 = this.f8136b;
        System.arraycopy(sArr5, i8 * i35, this.l, this.s * i35, i35 * i31);
        this.r = i8;
        this.s += i31;
        int i36 = 0;
        while (true) {
            i4 = this.s;
            i5 = i4 - 1;
            if (i36 >= i5) {
                break;
            }
            while (true) {
                i6 = this.m + 1;
                i7 = this.n;
                if (i6 * i30 <= i7 * i29) {
                    break;
                }
                a(1);
                int i37 = 0;
                while (true) {
                    int i38 = this.f8136b;
                    if (i37 < i38) {
                        short[] sArr6 = this.j;
                        int i39 = this.r;
                        short[] sArr7 = this.l;
                        int i40 = (i36 * i38) + i37;
                        short s = sArr7[i40];
                        short s2 = sArr7[i40 + i38];
                        int i41 = this.n;
                        int i42 = this.m;
                        int i43 = (i42 + 1) * i30;
                        int i44 = i43 - (i41 * i29);
                        int i45 = i43 - (i42 * i30);
                        sArr6[(i39 * i38) + i37] = (short) ((((i45 - i44) * s2) + (s * i44)) / i45);
                        i37++;
                    }
                }
                this.n++;
                this.r++;
            }
            this.m = i6;
            if (i6 == i29) {
                this.m = 0;
                wh1.h1(i7 == i30);
                this.n = 0;
            }
            i36++;
        }
        if (i5 != 0) {
            short[] sArr8 = this.l;
            int i46 = this.f8136b;
            System.arraycopy(sArr8, i5 * i46, sArr8, 0, (i4 - i5) * i46);
            this.s -= i5;
        }
    }
}
