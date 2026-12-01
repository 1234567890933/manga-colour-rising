package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class fi2 implements ci2, bi2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ci2[] f4565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IdentityHashMap<xh2, Integer> f4566c = new IdentityHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bi2 f4567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4568e;
    public ri2 f;
    public ci2[] g;
    public oi2 h;

    public fi2(ci2... ci2VarArr) {
        this.f4565b = ci2VarArr;
    }

    @Override // c.d.b.a.e.a.ci2, c.d.b.a.e.a.oi2
    public final boolean a(long j) {
        return this.h.a(j);
    }

    @Override // c.d.b.a.e.a.bi2
    public final void b(ci2 ci2Var) {
        int i = this.f4568e - 1;
        this.f4568e = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (ci2 ci2Var2 : this.f4565b) {
            i2 += ci2Var2.g().f7103a;
        }
        qi2[] qi2VarArr = new qi2[i2];
        int i3 = 0;
        for (ci2 ci2Var3 : this.f4565b) {
            ri2 ri2VarG = ci2Var3.g();
            int i4 = ri2VarG.f7103a;
            int i5 = 0;
            while (i5 < i4) {
                qi2VarArr[i3] = ri2VarG.f7104b[i5];
                i5++;
                i3++;
            }
        }
        this.f = new ri2(qi2VarArr);
        this.f4567d.b(this);
    }

    @Override // c.d.b.a.e.a.ci2
    public final void c(bi2 bi2Var, long j) {
        this.f4567d = bi2Var;
        ci2[] ci2VarArr = this.f4565b;
        this.f4568e = ci2VarArr.length;
        for (ci2 ci2Var : ci2VarArr) {
            ci2Var.c(this, j);
        }
    }

    @Override // c.d.b.a.e.a.ci2
    public final void d() {
        for (ci2 ci2Var : this.f4565b) {
            ci2Var.d();
        }
    }

    @Override // c.d.b.a.e.a.bi2
    public final /* bridge */ /* synthetic */ void e(oi2 oi2Var) {
        if (this.f == null) {
            return;
        }
        this.f4567d.e(this);
    }

    @Override // c.d.b.a.e.a.ci2
    public final long f(long j) {
        long jF = this.g[0].f(j);
        int i = 1;
        while (true) {
            ci2[] ci2VarArr = this.g;
            if (i >= ci2VarArr.length) {
                return jF;
            }
            if (ci2VarArr[i].f(jF) != jF) {
                throw new IllegalStateException("Children seeked to different positions");
            }
            i++;
        }
    }

    @Override // c.d.b.a.e.a.ci2
    public final ri2 g() {
        return this.f;
    }

    @Override // c.d.b.a.e.a.ci2
    public final long h() {
        long jMin = Long.MAX_VALUE;
        for (ci2 ci2Var : this.g) {
            long jH = ci2Var.h();
            if (jH != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jH);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // c.d.b.a.e.a.ci2
    public final long i() {
        long jI = this.f4565b[0].i();
        int i = 1;
        while (true) {
            ci2[] ci2VarArr = this.f4565b;
            if (i >= ci2VarArr.length) {
                if (jI != -9223372036854775807L) {
                    for (ci2 ci2Var : this.g) {
                        if (ci2Var != this.f4565b[0] && ci2Var.f(jI) != jI) {
                            throw new IllegalStateException("Children seeked to different positions");
                        }
                    }
                }
                return jI;
            }
            if (ci2VarArr[i].i() != -9223372036854775807L) {
                throw new IllegalStateException("Child reported discontinuity");
            }
            i++;
        }
    }

    @Override // c.d.b.a.e.a.ci2
    public final long j(ui2[] ui2VarArr, boolean[] zArr, xh2[] xh2VarArr, boolean[] zArr2, long j) {
        int length;
        xh2[] xh2VarArr2 = xh2VarArr;
        int length2 = ui2VarArr.length;
        int[] iArr = new int[length2];
        int[] iArr2 = new int[length2];
        int i = 0;
        while (true) {
            length = ui2VarArr.length;
            if (i >= length) {
                break;
            }
            xh2 xh2Var = xh2VarArr2[i];
            iArr[i] = xh2Var == null ? -1 : this.f4566c.get(xh2Var).intValue();
            iArr2[i] = -1;
            ui2 ui2Var = ui2VarArr[i];
            if (ui2Var != null) {
                qi2 qi2Var = ui2Var.f7705a;
                int i2 = 0;
                while (true) {
                    ci2[] ci2VarArr = this.f4565b;
                    if (i2 >= ci2VarArr.length) {
                        break;
                    }
                    if (ci2VarArr[i2].g().a(qi2Var) != -1) {
                        iArr2[i] = i2;
                        break;
                    }
                    i2++;
                }
            }
            i++;
        }
        this.f4566c.clear();
        xh2[] xh2VarArr3 = new xh2[length];
        xh2[] xh2VarArr4 = new xh2[length];
        ui2[] ui2VarArr2 = new ui2[length];
        ArrayList arrayList = new ArrayList(this.f4565b.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.f4565b.length) {
            for (int i4 = 0; i4 < ui2VarArr.length; i4++) {
                ui2 ui2Var2 = null;
                xh2VarArr4[i4] = iArr[i4] == i3 ? xh2VarArr2[i4] : null;
                if (iArr2[i4] == i3) {
                    ui2Var2 = ui2VarArr[i4];
                }
                ui2VarArr2[i4] = ui2Var2;
            }
            int i5 = i3;
            ui2[] ui2VarArr3 = ui2VarArr2;
            ArrayList arrayList2 = arrayList;
            long j3 = this.f4565b[i3].j(ui2VarArr2, zArr, xh2VarArr4, zArr2, j2);
            if (i5 == 0) {
                j2 = j3;
            } else if (j3 != j2) {
                throw new IllegalStateException("Children enabled at different positions");
            }
            boolean z = false;
            for (int i6 = 0; i6 < ui2VarArr.length; i6++) {
                if (iArr2[i6] == i5) {
                    wh1.h1(xh2VarArr4[i6] != null);
                    xh2 xh2Var2 = xh2VarArr4[i6];
                    xh2VarArr3[i6] = xh2Var2;
                    this.f4566c.put(xh2Var2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i6] == i5) {
                    wh1.h1(xh2VarArr4[i6] == null);
                }
            }
            if (z) {
                arrayList2.add(this.f4565b[i5]);
            }
            i3 = i5 + 1;
            arrayList = arrayList2;
            ui2VarArr2 = ui2VarArr3;
            xh2VarArr2 = xh2VarArr;
        }
        xh2[] xh2VarArr5 = xh2VarArr2;
        ArrayList arrayList3 = arrayList;
        System.arraycopy(xh2VarArr3, 0, xh2VarArr5, 0, length);
        ci2[] ci2VarArr2 = new ci2[arrayList3.size()];
        this.g = ci2VarArr2;
        arrayList3.toArray(ci2VarArr2);
        this.h = new qh2(this.g);
        return j2;
    }

    @Override // c.d.b.a.e.a.ci2
    public final void k(long j) {
        for (ci2 ci2Var : this.g) {
            ci2Var.k(j);
        }
    }

    @Override // c.d.b.a.e.a.ci2, c.d.b.a.e.a.oi2
    public final long zza() {
        return this.h.zza();
    }
}
