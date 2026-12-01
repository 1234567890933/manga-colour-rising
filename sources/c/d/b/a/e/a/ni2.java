package c.d.b.a.e.a;

import java.io.EOFException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class ni2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public mi2 f6280e;
    public mi2 f;
    public nd2 g;
    public long h;
    public yh2 j;
    public final mj2 k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final li2 f6276a = new li2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ki2 f6277b = new ki2();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dk2 f6278c = new dk2(32);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicInteger f6279d = new AtomicInteger();
    public int i = 65536;

    public ni2(mj2 mj2Var) {
        this.k = mj2Var;
        mi2 mi2Var = new mi2(0L);
        this.f6280e = mi2Var;
        this.f = mi2Var;
    }

    public final void a(nd2 nd2Var) {
        boolean z;
        if (nd2Var == null) {
            nd2Var = null;
        }
        li2 li2Var = this.f6276a;
        synchronized (li2Var) {
            z = true;
            try {
                if (nd2Var == null) {
                    li2Var.p = true;
                } else {
                    li2Var.p = false;
                    if (!hk2.a(nd2Var, li2Var.q)) {
                        li2Var.q = nd2Var;
                    }
                }
                z = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        yh2 yh2Var = this.j;
        if (yh2Var == null || !z) {
            return;
        }
        yh2Var.n.post(yh2Var.l);
    }

    public final void b(dk2 dk2Var, int i) {
        if (!l()) {
            dk2Var.f(dk2Var.f4129b + i);
            return;
        }
        while (i > 0) {
            int iO = o(i);
            dk2Var.h(this.f.f6068d.f4793a, this.i, iO);
            this.i += iO;
            this.h += (long) iO;
            i -= iO;
        }
        m();
    }

    public final void c(long j, int i, int i2, qf2 qf2Var) {
        if (!l()) {
            li2 li2Var = this.f6276a;
            synchronized (li2Var) {
                li2Var.n = Math.max(li2Var.n, j);
            }
        } else {
            try {
                this.f6276a.b(j, i, this.h - ((long) i2), i2, qf2Var);
            } finally {
                m();
            }
        }
    }

    public final int d(if2 if2Var, int i, boolean z) throws InterruptedException, EOFException {
        if (!l()) {
            int iMin = Math.min(if2Var.f, i);
            if2Var.e(iMin);
            if (iMin == 0) {
                iMin = if2Var.f(if2.g, 0, Math.min(i, 4096), 0, true);
            }
            if2Var.g(iMin);
            if (iMin != -1) {
                return iMin;
            }
            throw new EOFException();
        }
        try {
            int iO = o(i);
            byte[] bArr = this.f.f6068d.f4793a;
            int i2 = this.i;
            int i3 = if2Var.f;
            int iF = 0;
            if (i3 != 0) {
                int iMin2 = Math.min(i3, iO);
                System.arraycopy(if2Var.f5176d, 0, bArr, i2, iMin2);
                if2Var.e(iMin2);
                iF = iMin2;
            }
            if (iF == 0) {
                iF = if2Var.f(bArr, i2, iO, 0, true);
            }
            if2Var.g(iF);
            if (iF == -1) {
                throw new EOFException();
            }
            this.i += iF;
            this.h += (long) iF;
            m();
            return iF;
        } catch (Throwable th) {
            m();
            throw th;
        }
    }

    public final void e(boolean z) {
        int andSet = this.f6279d.getAndSet(true != z ? 2 : 0);
        n();
        li2 li2Var = this.f6276a;
        li2Var.m = Long.MIN_VALUE;
        li2Var.n = Long.MIN_VALUE;
        if (andSet == 2) {
            this.g = null;
        }
    }

    public final void f() {
        if (this.f6279d.getAndSet(2) == 0) {
            n();
        }
    }

    public final nd2 g() {
        nd2 nd2Var;
        li2 li2Var = this.f6276a;
        synchronized (li2Var) {
            nd2Var = li2Var.p ? null : li2Var.q;
        }
        return nd2Var;
    }

    public final long h() {
        long jMax;
        li2 li2Var = this.f6276a;
        synchronized (li2Var) {
            jMax = Math.max(li2Var.m, li2Var.n);
        }
        return jMax;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005b A[DONT_GENERATE] */
    public final boolean i(long j, boolean z) {
        long j2;
        li2 li2Var = this.f6276a;
        synchronized (li2Var) {
            if (li2Var.a()) {
                long[] jArr = li2Var.f;
                int i = li2Var.k;
                if (j >= jArr[i] && (j <= li2Var.n || z)) {
                    int i2 = 0;
                    int i3 = -1;
                    while (i != li2Var.l && li2Var.f[i] <= j) {
                        if (1 == (li2Var.f5865e[i] & 1)) {
                            i3 = i2;
                        }
                        i = (i + 1) % li2Var.f5861a;
                        i2++;
                    }
                    if (i3 == -1) {
                        j2 = -1;
                    } else {
                        int i4 = (li2Var.k + i3) % li2Var.f5861a;
                        li2Var.k = i4;
                        li2Var.j += i3;
                        li2Var.i -= i3;
                        j2 = li2Var.f5863c[i4];
                    }
                } else {
                    j2 = -1;
                }
            } else {
                j2 = -1;
            }
        }
        if (j2 == -1) {
            return false;
        }
        k(j2);
        return true;
    }

    public final void j(long j, byte[] bArr, int i) {
        k(j);
        int i2 = 0;
        while (i2 < i) {
            int i3 = (int) (j - this.f6280e.f6065a);
            int iMin = Math.min(i - i2, 65536 - i3);
            gj2 gj2Var = this.f6280e.f6068d;
            System.arraycopy(gj2Var.f4793a, i3, bArr, i2, iMin);
            j += (long) iMin;
            i2 += iMin;
            if (j == this.f6280e.f6066b) {
                this.k.b(gj2Var);
                mi2 mi2Var = this.f6280e;
                mi2Var.f6068d = null;
                this.f6280e = mi2Var.f6069e;
            }
        }
    }

    public final void k(long j) {
        while (true) {
            mi2 mi2Var = this.f6280e;
            if (j < mi2Var.f6066b) {
                return;
            }
            this.k.b(mi2Var.f6068d);
            mi2 mi2Var2 = this.f6280e;
            mi2Var2.f6068d = null;
            this.f6280e = mi2Var2.f6069e;
        }
    }

    public final boolean l() {
        return this.f6279d.compareAndSet(0, 1);
    }

    public final void m() {
        if (this.f6279d.compareAndSet(1, 0)) {
            return;
        }
        n();
    }

    public final void n() {
        li2 li2Var = this.f6276a;
        li2Var.j = 0;
        li2Var.k = 0;
        li2Var.l = 0;
        li2Var.i = 0;
        li2Var.o = true;
        mi2 mi2Var = this.f6280e;
        if (mi2Var.f6067c) {
            mi2 mi2Var2 = this.f;
            int i = (((int) (mi2Var2.f6065a - mi2Var.f6065a)) / 65536) + (mi2Var2.f6067c ? 1 : 0);
            gj2[] gj2VarArr = new gj2[i];
            for (int i2 = 0; i2 < i; i2++) {
                gj2VarArr[i2] = mi2Var.f6068d;
                mi2Var.f6068d = null;
                mi2Var = mi2Var.f6069e;
            }
            this.k.c(gj2VarArr);
        }
        mi2 mi2Var3 = new mi2(0L);
        this.f6280e = mi2Var3;
        this.f = mi2Var3;
        this.h = 0L;
        this.i = 65536;
        this.k.d();
    }

    public final int o(int i) {
        gj2 gj2Var;
        if (this.i == 65536) {
            this.i = 0;
            mi2 mi2Var = this.f;
            if (mi2Var.f6067c) {
                this.f = mi2Var.f6069e;
            }
            mi2 mi2Var2 = this.f;
            mj2 mj2Var = this.k;
            synchronized (mj2Var) {
                mj2Var.f6075c++;
                int i2 = mj2Var.f6076d;
                if (i2 > 0) {
                    gj2[] gj2VarArr = mj2Var.f6077e;
                    int i3 = i2 - 1;
                    mj2Var.f6076d = i3;
                    gj2Var = gj2VarArr[i3];
                    gj2VarArr[i3] = null;
                } else {
                    gj2Var = new gj2(new byte[65536]);
                }
            }
            mi2 mi2Var3 = new mi2(this.f.f6066b);
            mi2Var2.f6068d = gj2Var;
            mi2Var2.f6069e = mi2Var3;
            mi2Var2.f6067c = true;
        }
        return Math.min(i, 65536 - this.i);
    }
}
