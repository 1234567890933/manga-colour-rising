package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class bk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.b.a.b.k.b f3735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.a.v.b.v0 f3736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yk f3737c;

    public bk(c.d.b.a.b.k.b bVar, c.d.b.a.a.v.b.v0 v0Var, yk ykVar) {
        this.f3735a = bVar;
        this.f3736b = v0Var;
        this.f3737c = ykVar;
    }

    public final void a(int i, long j) {
        o2<Boolean> o2Var = w2.h0;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            return;
        }
        if (j - this.f3736b.d0() < 0) {
            b.v.c.w0("Receiving npa decision in the past, ignoring.");
            return;
        }
        if (((Boolean) ct2Var.f.a(w2.i0)).booleanValue()) {
            this.f3736b.R(i);
        } else {
            this.f3736b.R(-1);
        }
        this.f3736b.o0(j);
        b();
    }

    public final void b() {
        if (((Boolean) ct2.j.f.a(w2.i0)).booleanValue()) {
            synchronized (this.f3737c.l) {
            }
        }
    }
}
