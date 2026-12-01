package c.d.b.a.e.a;

import android.os.Bundle;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class bm {
    public final String g;
    public final c.d.b.a.a.v.b.v0 h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3746a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3747b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("lock")
    public int f3748c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3749d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f3750e = 0;
    public final Object f = new Object();

    @GuardedBy("lock")
    public int i = 0;

    @GuardedBy("lock")
    public int j = 0;

    public bm(String str, c.d.b.a.a.v.b.v0 v0Var) {
        this.g = str;
        this.h = v0Var;
    }

    public final void a(ds2 ds2Var, long j) {
        synchronized (this.f) {
            try {
                long jL = this.h.l();
                long jA = c.d.b.a.a.v.u.B.j.a();
                if (this.f3747b == -1) {
                    if (jA - jL > ((Long) ct2.j.f.a(w2.z0)).longValue()) {
                        this.f3749d = -1;
                    } else {
                        this.f3749d = this.h.r();
                    }
                    this.f3747b = j;
                }
                this.f3746a = j;
                Bundle bundle = ds2Var.f4174d;
                if (bundle != null && bundle.getInt("gw", 2) == 1) {
                    return;
                }
                this.f3748c++;
                int i = this.f3749d + 1;
                this.f3749d = i;
                if (i == 0) {
                    this.f3750e = 0L;
                    this.h.p0(jA);
                } else {
                    this.f3750e = jA - this.h.q();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
