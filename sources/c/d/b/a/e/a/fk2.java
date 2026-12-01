package c.d.b.a.e.a;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class fk2 implements zj2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public rd2 f4583d = rd2.f7075c;

    @Override // c.d.b.a.e.a.zj2
    public final long B() {
        long j = this.f4581b;
        if (!this.f4580a) {
            return j;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f4582c;
        rd2 rd2Var = this.f4583d;
        return rd2Var.f7076a == 1.0f ? j + bd2.b(jElapsedRealtime) : j + (jElapsedRealtime * ((long) rd2Var.f7077b));
    }

    public final void a(long j) {
        this.f4581b = j;
        if (this.f4580a) {
            this.f4582c = SystemClock.elapsedRealtime();
        }
    }

    public final void b(zj2 zj2Var) {
        a(zj2Var.B());
        this.f4583d = zj2Var.q();
    }

    @Override // c.d.b.a.e.a.zj2
    public final rd2 p(rd2 rd2Var) {
        if (this.f4580a) {
            a(B());
        }
        this.f4583d = rd2Var;
        return rd2Var;
    }

    @Override // c.d.b.a.e.a.zj2
    public final rd2 q() {
        throw null;
    }
}
