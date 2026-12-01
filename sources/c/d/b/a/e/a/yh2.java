package c.d.b.a.e.a;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.util.Objects;

/* JADX WARN: Unexpected interfaces in signature: [c.d.b.a.e.a.yh2, c.d.b.a.e.a.yh2, c.d.b.a.e.a.yh2] */
/* JADX INFO: loaded from: classes.dex */
public final class yh2 implements ci2 {
    public boolean A;
    public long C;
    public int E;
    public boolean F;
    public boolean G;
    public final mj2 H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f8560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final jj2 f8561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f8563e;
    public final zh2 f;
    public final di2 g;
    public final long h;
    public final wh2 j;
    public bi2 p;
    public pf2 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public ri2 w;
    public long x;
    public boolean[] y;
    public boolean[] z;
    public final uj2 i = new uj2();
    public final xj2 k = new xj2();
    public final Runnable l = new rh2(this);
    public final Runnable m = new sh2(this);
    public final Handler n = new Handler();
    public long D = -9223372036854775807L;
    public final SparseArray<ni2> o = new SparseArray<>();
    public long B = -1;

    public yh2(Uri uri, jj2 jj2Var, jf2[] jf2VarArr, int i, Handler handler, zh2 zh2Var, di2 di2Var, mj2 mj2Var, int i2) {
        this.f8560b = uri;
        this.f8561c = jj2Var;
        this.f8562d = i;
        this.f8563e = handler;
        this.f = zh2Var;
        this.g = di2Var;
        this.H = mj2Var;
        this.h = i2;
        this.j = new wh2(jf2VarArr, this);
    }

    @Override // c.d.b.a.e.a.ci2, c.d.b.a.e.a.oi2
    public final boolean a(long j) {
        if (this.F) {
            return false;
        }
        if (this.s && this.v == 0) {
            return false;
        }
        boolean zA = this.k.a();
        if (this.i.a()) {
            return zA;
        }
        e();
        return true;
    }

    public final void b(vh2 vh2Var) {
        if (this.B == -1) {
            this.B = vh2Var.i;
        }
    }

    @Override // c.d.b.a.e.a.ci2
    public final void c(bi2 bi2Var, long j) {
        this.p = bi2Var;
        this.k.a();
        e();
    }

    @Override // c.d.b.a.e.a.ci2
    public final void d() {
        this.i.b(Integer.MIN_VALUE);
    }

    public final void e() {
        pf2 pf2Var;
        vh2 vh2Var = new vh2(this, this.f8560b, this.f8561c, this.j, this.k);
        if (this.s) {
            wh1.h1(n());
            long j = this.x;
            if (j != -9223372036854775807L && this.D >= j) {
                this.F = true;
                this.D = -9223372036854775807L;
                return;
            }
            long jF = this.q.f(this.D);
            long j2 = this.D;
            vh2Var.f7944e.f6040a = jF;
            vh2Var.h = j2;
            vh2Var.g = true;
            this.D = -9223372036854775807L;
        }
        this.E = l();
        int i = this.f8562d;
        int i2 = 6;
        if (i != -1) {
            i2 = i;
        } else if (!this.s || this.B != -1 || ((pf2Var = this.q) != null && pf2Var.a() != -9223372036854775807L)) {
            i2 = 3;
        }
        uj2 uj2Var = this.i;
        Objects.requireNonNull(uj2Var);
        Looper looperMyLooper = Looper.myLooper();
        wh1.h1(looperMyLooper != null);
        new sj2(uj2Var, looperMyLooper, vh2Var, this, i2, SystemClock.elapsedRealtime()).a(0L);
    }

    @Override // c.d.b.a.e.a.ci2
    public final long f(long j) {
        if (true != this.q.zza()) {
            j = 0;
        }
        this.C = j;
        int size = this.o.size();
        boolean zN = true ^ n();
        int i = 0;
        while (zN) {
            if (i >= size) {
                this.u = false;
                return j;
            }
            if (this.y[i]) {
                zN = this.o.valueAt(i).i(j, false);
            }
            i++;
        }
        this.D = j;
        this.F = false;
        if (this.i.a()) {
            this.i.f7715b.b(false);
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                this.o.valueAt(i2).e(this.y[i2]);
            }
        }
        this.u = false;
        return j;
    }

    @Override // c.d.b.a.e.a.ci2
    public final ri2 g() {
        return this.w;
    }

    @Override // c.d.b.a.e.a.ci2
    public final long h() {
        long jM;
        if (this.F) {
            return Long.MIN_VALUE;
        }
        if (n()) {
            return this.D;
        }
        if (this.A) {
            int size = this.o.size();
            jM = Long.MAX_VALUE;
            for (int i = 0; i < size; i++) {
                if (this.z[i]) {
                    jM = Math.min(jM, this.o.valueAt(i).h());
                }
            }
        } else {
            jM = m();
        }
        return jM == Long.MIN_VALUE ? this.C : jM;
    }

    @Override // c.d.b.a.e.a.ci2
    public final long i() {
        if (!this.u) {
            return -9223372036854775807L;
        }
        this.u = false;
        return this.C;
    }

    @Override // c.d.b.a.e.a.ci2
    public final long j(ui2[] ui2VarArr, boolean[] zArr, xh2[] xh2VarArr, boolean[] zArr2, long j) {
        ui2 ui2Var;
        wh1.h1(this.s);
        for (int i = 0; i < ui2VarArr.length; i++) {
            xh2 xh2Var = xh2VarArr[i];
            if (xh2Var != null && (ui2VarArr[i] == null || !zArr[i])) {
                int i2 = xh2Var.f8383a;
                wh1.h1(this.y[i2]);
                this.v--;
                this.y[i2] = false;
                this.o.valueAt(i2).f();
                xh2VarArr[i] = null;
            }
        }
        boolean z = false;
        for (int i3 = 0; i3 < ui2VarArr.length; i3++) {
            if (xh2VarArr[i3] == null && (ui2Var = ui2VarArr[i3]) != null) {
                wh1.h1(ui2Var.f7707c.length == 1);
                wh1.h1(ui2Var.f7707c[0] == 0);
                int iA = this.w.a(ui2Var.f7705a);
                wh1.h1(!this.y[iA]);
                this.v++;
                this.y[iA] = true;
                xh2VarArr[i3] = new xh2(this, iA);
                zArr2[i3] = true;
                z = true;
            }
        }
        if (!this.t) {
            int size = this.o.size();
            for (int i4 = 0; i4 < size; i4++) {
                if (!this.y[i4]) {
                    this.o.valueAt(i4).f();
                }
            }
        }
        if (this.v == 0) {
            this.u = false;
            if (this.i.a()) {
                this.i.f7715b.b(false);
            }
        } else if (!this.t ? j != 0 : z) {
            j = f(j);
            for (int i5 = 0; i5 < xh2VarArr.length; i5++) {
                if (xh2VarArr[i5] != null) {
                    zArr2[i5] = true;
                }
            }
        }
        this.t = true;
        return j;
    }

    @Override // c.d.b.a.e.a.ci2
    public final void k(long j) {
    }

    public final int l() {
        int size = this.o.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            li2 li2Var = this.o.valueAt(i2).f6276a;
            i += li2Var.j + li2Var.i;
        }
        return i;
    }

    public final long m() {
        int size = this.o.size();
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            jMax = Math.max(jMax, this.o.valueAt(i).h());
        }
        return jMax;
    }

    public final boolean n() {
        return this.D != -9223372036854775807L;
    }

    public final ni2 o(int i, int i2) {
        ni2 ni2Var = this.o.get(i);
        if (ni2Var != null) {
            return ni2Var;
        }
        ni2 ni2Var2 = new ni2(this.H);
        ni2Var2.j = this;
        this.o.put(i, ni2Var2);
        return ni2Var2;
    }

    public final void p() {
        this.r = true;
        this.n.post(this.l);
    }

    public final void q(pf2 pf2Var) {
        this.q = pf2Var;
        this.n.post(this.l);
    }

    public final /* bridge */ void r(vh2 vh2Var, boolean z) {
        b(vh2Var);
        if (z || this.v <= 0) {
            return;
        }
        int size = this.o.size();
        for (int i = 0; i < size; i++) {
            this.o.valueAt(i).e(this.y[i]);
        }
        this.p.e(this);
    }

    @Override // c.d.b.a.e.a.ci2, c.d.b.a.e.a.oi2
    public final long zza() {
        if (this.v == 0) {
            return Long.MIN_VALUE;
        }
        return h();
    }
}
