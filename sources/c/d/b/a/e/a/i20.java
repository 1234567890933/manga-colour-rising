package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class i20 implements e60, tr2, j70, k50, r40 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.b.k.b f5111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vl f5112c;

    public i20(c.d.b.a.b.k.b bVar, vl vlVar) {
        this.f5111b = bVar;
        this.f5112c = vlVar;
    }

    @Override // c.d.b.a.e.a.j70
    public final void R(hg1 hg1Var) {
        vl vlVar = this.f5112c;
        long jC = this.f5111b.c();
        synchronized (vlVar.f7963d) {
            vlVar.k = jC;
            if (jC != -1) {
                vlVar.f7961b.b(vlVar);
            }
        }
    }

    public final void a(ds2 ds2Var) {
        vl vlVar = this.f5112c;
        synchronized (vlVar.f7963d) {
            long jC = vlVar.f7960a.c();
            vlVar.j = jC;
            em emVar = vlVar.f7961b;
            synchronized (emVar.f4358a) {
                emVar.f4361d.a(ds2Var, jC);
            }
        }
    }

    @Override // c.d.b.a.e.a.r40
    public final void b() {
    }

    @Override // c.d.b.a.e.a.r40
    public final void c() {
    }

    @Override // c.d.b.a.e.a.r40
    public final void e() {
        vl vlVar = this.f5112c;
        synchronized (vlVar.f7963d) {
            if (vlVar.k != -1 && !vlVar.f7962c.isEmpty()) {
                ul last = vlVar.f7962c.getLast();
                if (last.f7727b == -1) {
                    last.f7727b = last.f7728c.f7960a.c();
                    vlVar.f7961b.b(vlVar);
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.r40
    public final void f() {
    }

    @Override // c.d.b.a.e.a.r40
    public final void g() {
    }

    @Override // c.d.b.a.e.a.k50
    public final void i() {
        vl vlVar = this.f5112c;
        synchronized (vlVar.f7963d) {
            if (vlVar.k != -1 && vlVar.g == -1) {
                vlVar.g = vlVar.f7960a.c();
                vlVar.f7961b.b(vlVar);
            }
            em emVar = vlVar.f7961b;
            synchronized (emVar.f4358a) {
                bm bmVar = emVar.f4361d;
                synchronized (bmVar.f) {
                    bmVar.j++;
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.e60
    public final void m() {
        vl vlVar = this.f5112c;
        synchronized (vlVar.f7963d) {
            if (vlVar.k != -1) {
                vlVar.h = vlVar.f7960a.c();
            }
        }
    }

    @Override // c.d.b.a.e.a.r40
    public final void y(mi miVar, String str, String str2) {
    }

    @Override // c.d.b.a.e.a.tr2
    public final void z() {
        vl vlVar = this.f5112c;
        synchronized (vlVar.f7963d) {
            if (vlVar.k != -1) {
                ul ulVar = new ul(vlVar);
                ulVar.f7726a = vlVar.f7960a.c();
                vlVar.f7962c.add(ulVar);
                vlVar.i++;
                em emVar = vlVar.f7961b;
                synchronized (emVar.f4358a) {
                    bm bmVar = emVar.f4361d;
                    synchronized (bmVar.f) {
                        bmVar.i++;
                    }
                }
                vlVar.f7961b.b(vlVar);
            }
        }
    }

    @Override // c.d.b.a.e.a.j70
    public final void z0(xh xhVar) {
    }
}
