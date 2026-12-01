package c.d.b.a.e.a;

import android.net.Uri;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class ai2 implements ei2, di2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f3499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ij2 f3500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kf2 f3501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3502e;
    public final Handler f;
    public final zh2 g;
    public final vd2 h = new vd2();
    public final int i;
    public di2 j;
    public xd2 k;
    public boolean l;

    public ai2(Uri uri, ij2 ij2Var, kf2 kf2Var, int i, Handler handler, zh2 zh2Var, int i2) {
        this.f3499b = uri;
        this.f3500c = ij2Var;
        this.f3501d = kf2Var;
        this.f3502e = i;
        this.f = handler;
        this.g = zh2Var;
        this.i = i2;
    }

    @Override // c.d.b.a.e.a.ei2
    public final void a() {
    }

    @Override // c.d.b.a.e.a.ei2
    public final void b(ci2 ci2Var) {
        yh2 yh2Var = (yh2) ci2Var;
        wh2 wh2Var = yh2Var.j;
        uj2 uj2Var = yh2Var.i;
        th2 th2Var = new th2(yh2Var, wh2Var);
        sj2<? extends vh2> sj2Var = uj2Var.f7715b;
        if (sj2Var != null) {
            sj2Var.b(true);
        }
        uj2Var.f7714a.execute(th2Var);
        uj2Var.f7714a.shutdown();
        yh2Var.n.removeCallbacksAndMessages(null);
        yh2Var.G = true;
    }

    @Override // c.d.b.a.e.a.ei2
    public final ci2 c(int i, mj2 mj2Var) {
        wh1.Y(i == 0);
        return new yh2(this.f3499b, this.f3500c.zza(), this.f3501d.zza(), this.f3502e, this.f, this.g, this, mj2Var, this.i);
    }

    @Override // c.d.b.a.e.a.ei2
    public final void d(gd2 gd2Var, boolean z, di2 di2Var) {
        this.j = di2Var;
        pi2 pi2Var = new pi2(-9223372036854775807L);
        this.k = pi2Var;
        di2Var.f(pi2Var, null);
    }

    @Override // c.d.b.a.e.a.ei2
    public final void e() {
        this.j = null;
    }

    @Override // c.d.b.a.e.a.di2
    public final void f(xd2 xd2Var, Object obj) {
        vd2 vd2Var = this.h;
        xd2Var.d(0, vd2Var, false);
        boolean z = vd2Var.f7906c != -9223372036854775807L;
        if (!this.l || z) {
            this.k = xd2Var;
            this.l = z;
            this.j.f(xd2Var, null);
        }
    }
}
