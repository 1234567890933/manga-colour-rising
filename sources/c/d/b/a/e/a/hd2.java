package c.d.b.a.e.a;

import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class hd2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ci2 f4966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xh2[] f4969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean[] f4970e;
    public final long f;
    public int g;
    public long h;
    public boolean i;
    public boolean j;
    public boolean k;
    public hd2 l;
    public ej2 m;
    public final sd2[] n;
    public final ad2[] o;
    public final aj2 p;
    public final ei2 q;
    public ej2 r;
    public final np s;

    public hd2(sd2[] sd2VarArr, ad2[] ad2VarArr, long j, aj2 aj2Var, np npVar, ei2 ei2Var, Object obj, int i, int i2, boolean z, long j2) {
        this.n = sd2VarArr;
        this.o = ad2VarArr;
        this.f = j;
        this.p = aj2Var;
        this.s = npVar;
        this.q = ei2Var;
        Objects.requireNonNull(obj);
        this.f4967b = obj;
        this.f4968c = i;
        this.g = i2;
        this.i = z;
        this.h = j2;
        this.f4969d = new xh2[2];
        this.f4970e = new boolean[2];
        this.f4966a = ei2Var.c(i2, npVar.f6313a);
    }

    public final boolean a() {
        return this.j && (!this.k || this.f4966a.h() == Long.MIN_VALUE);
    }

    public final boolean b() {
        ad2[] ad2VarArr;
        ad2[] ad2VarArr2;
        aj2 aj2Var;
        ri2 ri2Var;
        int[] iArr;
        int[] iArr2;
        ri2 ri2Var2;
        ArrayList arrayList;
        int[] iArr3;
        boolean z;
        int[] iArr4;
        aj2 aj2Var2 = this.p;
        ad2[] ad2VarArr3 = this.o;
        ri2 ri2VarG = this.f4966a.g();
        Objects.requireNonNull(aj2Var2);
        char c2 = 3;
        int[] iArr5 = new int[3];
        qi2[][] qi2VarArr = new qi2[3][];
        int[][][] iArr6 = new int[3][][];
        for (int i = 0; i < 3; i++) {
            int i2 = ri2VarG.f7103a;
            qi2VarArr[i] = new qi2[i2];
            iArr6[i] = new int[i2][];
        }
        int i3 = 2;
        int[] iArr7 = new int[2];
        for (int i4 = 0; i4 < 2; i4++) {
            Objects.requireNonNull(ad2VarArr3[i4]);
            iArr7[i4] = 4;
        }
        int i5 = 0;
        while (i5 < ri2VarG.f7103a) {
            qi2 qi2Var = ri2VarG.f7104b[i5];
            int i6 = i3;
            int i7 = 0;
            int i8 = 0;
            while (true) {
                if (i7 >= i3) {
                    i7 = i6;
                    break;
                }
                ad2 ad2Var = ad2VarArr3[i7];
                int i9 = i8;
                int i10 = 0;
                while (i10 < qi2Var.f6884a) {
                    nd2 nd2Var = qi2Var.f6885b[i10];
                    wg2 wg2Var = (wg2) ad2Var;
                    Objects.requireNonNull(wg2Var);
                    int i11 = i6;
                    try {
                        int iA = wg2Var.A(wg2Var.i, nd2Var) & 3;
                        if (iA <= i9) {
                            i6 = i11;
                        } else {
                            if (iA == 3) {
                                break;
                            }
                            i9 = iA;
                            i6 = i7;
                        }
                        i10++;
                        c2 = 3;
                    } catch (ah2 e2) {
                        throw new cd2(e2);
                    }
                }
                i7++;
                i8 = i9;
                i3 = 2;
            }
            if (i7 == 2) {
                iArr4 = new int[qi2Var.f6884a];
            } else {
                ad2 ad2Var2 = ad2VarArr3[i7];
                int[] iArr8 = new int[qi2Var.f6884a];
                int i12 = 0;
                while (i12 < qi2Var.f6884a) {
                    nd2 nd2Var2 = qi2Var.f6885b[i12];
                    wg2 wg2Var2 = (wg2) ad2Var2;
                    Objects.requireNonNull(wg2Var2);
                    ad2 ad2Var3 = ad2Var2;
                    try {
                        iArr8[i12] = wg2Var2.A(wg2Var2.i, nd2Var2);
                        i12++;
                        ad2Var2 = ad2Var3;
                    } catch (ah2 e3) {
                        throw new cd2(e3);
                    }
                }
                iArr4 = iArr8;
            }
            int i13 = iArr5[i7];
            qi2VarArr[i7][i13] = qi2Var;
            iArr6[i7][i13] = iArr4;
            iArr5[i7] = i13 + 1;
            i5++;
            c2 = 3;
            i3 = 2;
        }
        int i14 = i3;
        ri2[] ri2VarArr = new ri2[i14];
        int[] iArr9 = new int[i14];
        int i15 = 0;
        while (i15 < i14) {
            int i16 = iArr5[i15];
            ri2VarArr[i15] = new ri2((qi2[]) Arrays.copyOf(qi2VarArr[i15], i16));
            iArr6[i15] = (int[][]) Arrays.copyOf(iArr6[i15], i16);
            iArr9[i15] = ad2VarArr3[i15].f3457a;
            i15++;
            i14 = 2;
        }
        ri2 ri2Var3 = new ri2((qi2[]) Arrays.copyOf(qi2VarArr[i14], iArr5[i14]));
        ui2[] ui2VarArr = new ui2[i14];
        vi2 vi2Var = ((wi2) aj2Var2).f8164d.get();
        int i17 = 0;
        boolean z2 = false;
        while (i17 < i14) {
            if (ad2VarArr3[i17].f3457a == i14) {
                if (z2) {
                    aj2Var = aj2Var2;
                    ri2Var = ri2VarG;
                    iArr = iArr9;
                    iArr2 = iArr7;
                    ri2Var2 = ri2Var3;
                } else {
                    ad2 ad2Var4 = ad2VarArr3[i17];
                    ri2 ri2Var4 = ri2VarArr[i17];
                    int[][] iArr10 = iArr6[i17];
                    Objects.requireNonNull(vi2Var);
                    ri2Var = ri2VarG;
                    qi2 qi2Var2 = null;
                    int i18 = 0;
                    int i19 = 0;
                    int i20 = -1;
                    int i21 = -1;
                    int i22 = 0;
                    while (i18 < ri2Var4.f7103a) {
                        qi2 qi2Var3 = ri2Var4.f7104b[i18];
                        ri2 ri2Var5 = ri2Var4;
                        ri2 ri2Var6 = ri2Var3;
                        ArrayList arrayList2 = new ArrayList(qi2Var3.f6884a);
                        int[] iArr11 = iArr7;
                        for (int i23 = 0; i23 < qi2Var3.f6884a; i23++) {
                            arrayList2.add(Integer.valueOf(i23));
                        }
                        int[] iArr12 = iArr10[i18];
                        int[] iArr13 = iArr9;
                        int i24 = 0;
                        int i25 = i20;
                        qi2 qi2Var4 = qi2Var2;
                        int iH = i25;
                        int i26 = i21;
                        int[][] iArr14 = iArr10;
                        int i27 = i26;
                        int i28 = i22;
                        int i29 = i19;
                        int i30 = i28;
                        while (i24 < qi2Var3.f6884a) {
                            aj2 aj2Var3 = aj2Var2;
                            if (wi2.a(iArr12[i24], true)) {
                                nd2 nd2Var3 = qi2Var3.f6885b[i24];
                                if (arrayList2.contains(Integer.valueOf(i24))) {
                                    int i31 = nd2Var3.k;
                                    z = true;
                                } else {
                                    z = false;
                                }
                                arrayList = arrayList2;
                                int i32 = true != z ? 1 : 2;
                                iArr3 = iArr12;
                                boolean zA = wi2.a(iArr12[i24], false);
                                if (zA) {
                                    i32 += 1000;
                                }
                                boolean z3 = i32 > i30;
                                if (i32 == i30) {
                                    int iB = nd2Var3.h() != iH ? wi2.b(nd2Var3.h(), iH) : wi2.b(nd2Var3.f6248c, i27);
                                    z3 = !(zA && z) ? iB >= 0 : iB <= 0;
                                }
                                if (z3) {
                                    i27 = nd2Var3.f6248c;
                                    iH = nd2Var3.h();
                                    i30 = i32;
                                    i29 = i24;
                                    qi2Var4 = qi2Var3;
                                }
                            } else {
                                qi2Var3 = qi2Var3;
                                arrayList = arrayList2;
                                iArr3 = iArr12;
                            }
                            i24++;
                            aj2Var2 = aj2Var3;
                            qi2Var3 = qi2Var3;
                            arrayList2 = arrayList;
                            iArr12 = iArr3;
                        }
                        i18++;
                        ri2Var4 = ri2Var5;
                        ri2Var3 = ri2Var6;
                        iArr7 = iArr11;
                        iArr9 = iArr13;
                        qi2 qi2Var5 = qi2Var4;
                        i20 = iH;
                        qi2Var2 = qi2Var5;
                        i21 = i27;
                        iArr10 = iArr14;
                        int i33 = i29;
                        i22 = i30;
                        i19 = i33;
                    }
                    aj2Var = aj2Var2;
                    iArr = iArr9;
                    iArr2 = iArr7;
                    ri2Var2 = ri2Var3;
                    xi2 xi2Var = qi2Var2 == null ? null : new xi2(qi2Var2, i19, 0);
                    ui2VarArr[i17] = xi2Var;
                    z2 = xi2Var != null;
                }
                int i34 = ri2VarArr[i17].f7103a;
            } else {
                aj2Var = aj2Var2;
                ri2Var = ri2VarG;
                iArr = iArr9;
                iArr2 = iArr7;
                ri2Var2 = ri2Var3;
            }
            i17++;
            i14 = 2;
            ri2VarG = ri2Var;
            ri2Var3 = ri2Var2;
            iArr7 = iArr2;
            iArr9 = iArr;
            aj2Var2 = aj2Var;
        }
        aj2 aj2Var4 = aj2Var2;
        ri2 ri2Var7 = ri2VarG;
        int[] iArr15 = iArr9;
        int[] iArr16 = iArr7;
        ri2 ri2Var8 = ri2Var3;
        int i35 = i14;
        boolean z4 = false;
        int i36 = 0;
        while (i36 < i35) {
            if (ad2VarArr3[i36].f3457a == 1 && !z4) {
                ri2 ri2Var9 = ri2VarArr[i36];
                int[][] iArr17 = iArr6[i36];
                Objects.requireNonNull(vi2Var);
                int i37 = 0;
                int i38 = -1;
                int i39 = -1;
                for (int i40 = 0; i40 < ri2Var9.f7103a; i40++) {
                    qi2 qi2Var6 = ri2Var9.f7104b[i40];
                    int[] iArr18 = iArr17[i40];
                    int i41 = 0;
                    while (i41 < qi2Var6.f6884a) {
                        int[][] iArr19 = iArr17;
                        if (wi2.a(iArr18[i41], true)) {
                            nd2 nd2Var4 = qi2Var6.f6885b[i41];
                            ad2VarArr2 = ad2VarArr3;
                            int i42 = iArr18[i41];
                            int i43 = 1 != (nd2Var4.y & 1) ? 1 : 2;
                            if (wi2.a(i42, false)) {
                                i43 += 1000;
                            }
                            if (i43 > i37) {
                                i37 = i43;
                                i38 = i40;
                                i39 = i41;
                            }
                        } else {
                            ad2VarArr2 = ad2VarArr3;
                        }
                        i41++;
                        iArr17 = iArr19;
                        ad2VarArr3 = ad2VarArr2;
                    }
                }
                ad2VarArr = ad2VarArr3;
                xi2 xi2Var2 = i38 == -1 ? null : new xi2(ri2Var9.f7104b[i38], i39, 0);
                ui2VarArr[i36] = xi2Var2;
                z4 = xi2Var2 != null;
            } else {
                ad2VarArr = ad2VarArr3;
            }
            i36++;
            ad2VarArr3 = ad2VarArr;
            i35 = 2;
        }
        int i44 = 0;
        while (i44 < i35) {
            aj2 aj2Var5 = aj2Var4;
            if (aj2Var5.f3506c.get(i44)) {
                ui2VarArr[i44] = null;
            } else {
                ri2 ri2Var10 = ri2VarArr[i44];
                Map<ri2, zi2> map = aj2Var5.f3505b.get(i44);
                if ((map == null ? null : map.get(ri2Var10)) != null) {
                    throw null;
                }
            }
            i44++;
            aj2Var4 = aj2Var5;
            i35 = 2;
        }
        yi2 yi2Var = new yi2(iArr15, ri2VarArr, iArr16, iArr6, ri2Var8);
        td2[] td2VarArr = new td2[2];
        int i45 = 0;
        for (int i46 = 2; i45 < i46; i46 = 2) {
            td2VarArr[i45] = ui2VarArr[i45] != null ? td2.f7466a : null;
            i45++;
        }
        ej2 ej2Var = new ej2(ri2Var7, new cj2(ui2VarArr), yi2Var, td2VarArr);
        ej2 ej2Var2 = this.r;
        if (ej2Var2 != null) {
            for (int i47 = 0; i47 < 2; i47++) {
                if (ej2Var.a(ej2Var2, i47)) {
                }
            }
            return false;
        }
        this.m = ej2Var;
        return true;
    }

    public final long c(long j) {
        return d(j, false, new boolean[2]);
    }

    public final long d(long j, boolean z, boolean[] zArr) {
        cj2 cj2Var = this.m.f4343b;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= 2) {
                break;
            }
            boolean[] zArr2 = this.f4970e;
            if (z || !this.m.a(this.r, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        long j2 = this.f4966a.j((ui2[]) cj2Var.f3907b.clone(), this.f4970e, this.f4969d, zArr, j);
        this.r = this.m;
        this.k = false;
        int i2 = 0;
        while (true) {
            xh2[] xh2VarArr = this.f4969d;
            if (i2 >= 2) {
                break;
            }
            if (xh2VarArr[i2] != null) {
                wh1.h1(cj2Var.f3907b[i2] != null);
                this.k = true;
            } else {
                wh1.h1(cj2Var.f3907b[i2] == null);
            }
            i2++;
        }
        np npVar = this.s;
        sd2[] sd2VarArr = this.n;
        ri2 ri2Var = this.m.f4342a;
        npVar.f = 0;
        for (int i3 = 0; i3 < 2; i3++) {
            if (cj2Var.f3907b[i3] != null) {
                int i4 = npVar.f;
                int iZza = sd2VarArr[i3].zza();
                int i5 = hk2.f5025a;
                npVar.f = i4 + (iZza != 1 ? 13107200 : 3538944);
            }
        }
        npVar.f6313a.a(npVar.f);
        return j2;
    }

    public final void e() {
        try {
            this.q.b(this.f4966a);
        } catch (RuntimeException e2) {
            Log.e("ExoPlayerImplInternal", "Period release failed.", e2);
        }
    }
}
