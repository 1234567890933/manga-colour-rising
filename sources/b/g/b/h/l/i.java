package b.g.b.h.l;

/* JADX INFO: loaded from: classes.dex */
public class i extends o {
    public i(b.g.b.h.d dVar) {
        super(dVar);
        dVar.f1235d.f();
        dVar.f1236e.f();
        this.f = ((b.g.b.h.f) dVar).p0;
    }

    @Override // b.g.b.h.l.o, b.g.b.h.l.d
    public void a(d dVar) {
        f fVar = this.h;
        if (fVar.f1257c && !fVar.j) {
            this.h.c((int) ((fVar.l.get(0).g * ((b.g.b.h.f) this.f1274b).l0) + 0.5f));
        }
    }

    @Override // b.g.b.h.l.o
    public void d() {
        o oVar;
        b.g.b.h.d dVar = this.f1274b;
        b.g.b.h.f fVar = (b.g.b.h.f) dVar;
        int i = fVar.m0;
        int i2 = fVar.n0;
        if (fVar.p0 == 1) {
            f fVar2 = this.h;
            if (i != -1) {
                fVar2.l.add(dVar.P.f1235d.h);
                this.f1274b.P.f1235d.h.k.add(this.h);
                this.h.f = i;
            } else if (i2 != -1) {
                fVar2.l.add(dVar.P.f1235d.i);
                this.f1274b.P.f1235d.i.k.add(this.h);
                this.h.f = -i2;
            } else {
                fVar2.f1256b = true;
                fVar2.l.add(dVar.P.f1235d.i);
                this.f1274b.P.f1235d.i.k.add(this.h);
            }
            m(this.f1274b.f1235d.h);
            oVar = this.f1274b.f1235d;
        } else {
            f fVar3 = this.h;
            if (i != -1) {
                fVar3.l.add(dVar.P.f1236e.h);
                this.f1274b.P.f1236e.h.k.add(this.h);
                this.h.f = i;
            } else if (i2 != -1) {
                fVar3.l.add(dVar.P.f1236e.i);
                this.f1274b.P.f1236e.i.k.add(this.h);
                this.h.f = -i2;
            } else {
                fVar3.f1256b = true;
                fVar3.l.add(dVar.P.f1236e.i);
                this.f1274b.P.f1236e.i.k.add(this.h);
            }
            m(this.f1274b.f1236e.h);
            oVar = this.f1274b.f1236e;
        }
        m(oVar.i);
    }

    @Override // b.g.b.h.l.o
    public void e() {
        b.g.b.h.d dVar = this.f1274b;
        if (((b.g.b.h.f) dVar).p0 == 1) {
            dVar.U = this.h.g;
        } else {
            dVar.V = this.h.g;
        }
    }

    @Override // b.g.b.h.l.o
    public void f() {
        this.h.b();
    }

    @Override // b.g.b.h.l.o
    public boolean k() {
        return false;
    }

    public final void m(f fVar) {
        this.h.k.add(fVar);
        fVar.l.add(this.h);
    }
}
