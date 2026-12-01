package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class a9 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f9297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y8 f9298c;

    public a9(y8 y8Var, long j) {
        this.f9298c = y8Var;
        this.f9297b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y8 y8Var = this.f9298c;
        long j = this.f9297b;
        y8Var.b();
        y8Var.x();
        y8Var.l().n.b("Activity paused, time", Long.valueOf(j));
        z8 z8Var = y8Var.f;
        d9 d9Var = new d9(z8Var, z8Var.f9869b.f9757a.n.a(), j);
        z8Var.f9868a = d9Var;
        z8Var.f9869b.f9850c.postDelayed(d9Var, 2000L);
        if (y8Var.f9757a.g.y().booleanValue()) {
            y8Var.f9852e.f9414c.c();
        }
        h9 h9Var = y8Var.f9851d;
        if (h9Var.f9463a.f9757a.g.j(r.v0)) {
            return;
        }
        h9Var.f9463a.g().w.a(true);
    }
}
