package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class x8 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f9831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y8 f9832c;

    public x8(y8 y8Var, long j) {
        this.f9832c = y8Var;
        this.f9831b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y8 y8Var = this.f9832c;
        long j = this.f9831b;
        y8Var.b();
        y8Var.x();
        y8Var.l().n.b("Activity resumed, time", Long.valueOf(j));
        if (y8Var.f9757a.g.j(r.v0)) {
            if (y8Var.f9757a.g.y().booleanValue() || y8Var.g().w.b()) {
                f9 f9Var = y8Var.f9852e;
                f9Var.f9415d.b();
                f9Var.f9414c.c();
                f9Var.f9412a = j;
                f9Var.f9413b = j;
            }
            y8Var.f.a();
        } else {
            y8Var.f.a();
            if (y8Var.f9757a.g.y().booleanValue()) {
                f9 f9Var2 = y8Var.f9852e;
                f9Var2.f9415d.b();
                f9Var2.f9414c.c();
                f9Var2.f9412a = j;
                f9Var2.f9413b = j;
            }
        }
        h9 h9Var = y8Var.f9851d;
        h9Var.f9463a.b();
        if (h9Var.f9463a.f9757a.d()) {
            if (!h9Var.f9463a.f9757a.g.j(r.v0)) {
                h9Var.f9463a.g().w.a(false);
            }
            h9Var.b(h9Var.f9463a.f9757a.n.a(), false);
        }
    }
}
