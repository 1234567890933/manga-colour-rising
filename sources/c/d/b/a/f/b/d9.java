package c.d.b.a.f.b;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class d9 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f9363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z8 f9365d;

    public d9(z8 z8Var, long j, long j2) {
        this.f9365d = z8Var;
        this.f9363b = j;
        this.f9364c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9365d.f9869b.n().v(new Runnable(this) { // from class: c.d.b.a.f.b.c9

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final d9 f9344b;

            {
                this.f9344b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                d9 d9Var = this.f9344b;
                z8 z8Var = d9Var.f9365d;
                long j = d9Var.f9363b;
                long j2 = d9Var.f9364c;
                z8Var.f9869b.b();
                z8Var.f9869b.l().m.a("Application going to the background");
                boolean z = true;
                if (z8Var.f9869b.f9757a.g.j(r.v0)) {
                    z8Var.f9869b.g().w.a(true);
                }
                Bundle bundle = new Bundle();
                if (!z8Var.f9869b.f9757a.g.y().booleanValue()) {
                    z8Var.f9869b.f9852e.f9414c.c();
                    if (z8Var.f9869b.f9757a.g.j(r.m0)) {
                        f9 f9Var = z8Var.f9869b.f9852e;
                        long j3 = j2 - f9Var.f9413b;
                        f9Var.f9413b = j2;
                        bundle.putLong("_et", j3);
                        j7.A(z8Var.f9869b.q().w(true), bundle, true);
                    } else {
                        z = false;
                    }
                    z8Var.f9869b.w(false, z, j2);
                }
                z8Var.f9869b.i().E("auto", "_ab", j, bundle);
            }
        });
    }
}
