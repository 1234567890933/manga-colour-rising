package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class mb extends kn<ha> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6013c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6014d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6015e = 0;

    public mb(c.d.b.a.a.v.b.t<ha> tVar) {
    }

    public final hb d() {
        hb hbVar = new hb(this);
        synchronized (this.f6013c) {
            a(new ib(hbVar), new jb(hbVar));
            b.v.c.j(this.f6015e >= 0);
            this.f6015e++;
        }
        return hbVar;
    }

    public final void e() {
        synchronized (this.f6013c) {
            b.v.c.j(this.f6015e > 0);
            b.v.c.w0("Releasing 1 reference for JS Engine");
            this.f6015e--;
            g();
        }
    }

    public final void f() {
        synchronized (this.f6013c) {
            b.v.c.j(this.f6015e >= 0);
            b.v.c.w0("Releasing root reference. JS Engine will be destroyed once other references are released.");
            this.f6014d = true;
            g();
        }
    }

    public final void g() {
        synchronized (this.f6013c) {
            b.v.c.j(this.f6015e >= 0);
            if (this.f6014d && this.f6015e == 0) {
                b.v.c.w0("No reference is left (including root). Cleaning up engine.");
                a(new lb(this), new gn());
            } else {
                b.v.c.w0("There are still references to the engine. Not destroying.");
            }
        }
    }
}
