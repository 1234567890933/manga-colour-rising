package b.g.b.h.l;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class j extends o {
    public j(b.g.b.h.d dVar) {
        super(dVar);
    }

    @Override // b.g.b.h.l.o, b.g.b.h.l.d
    public void a(d dVar) {
        b.g.b.h.a aVar = (b.g.b.h.a) this.f1274b;
        int i = aVar.n0;
        int i2 = 0;
        Iterator<f> it = this.h.l.iterator();
        int i3 = -1;
        while (it.hasNext()) {
            int i4 = it.next().g;
            if (i3 == -1 || i4 < i3) {
                i3 = i4;
            }
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i == 0 || i == 2) {
            this.h.c(i3 + aVar.p0);
        } else {
            this.h.c(i2 + aVar.p0);
        }
    }

    @Override // b.g.b.h.l.o
    public void d() {
        o oVar;
        b.g.b.h.d dVar = this.f1274b;
        if (dVar instanceof b.g.b.h.a) {
            f fVar = this.h;
            fVar.f1256b = true;
            b.g.b.h.a aVar = (b.g.b.h.a) dVar;
            int i = aVar.n0;
            boolean z = aVar.o0;
            int i2 = 0;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        fVar.f1259e = f.a.TOP;
                        while (i2 < aVar.m0) {
                            b.g.b.h.d dVar2 = aVar.l0[i2];
                            if (z || dVar2.c0 != 8) {
                                f fVar2 = dVar2.f1236e.h;
                                fVar2.k.add(this.h);
                                this.h.l.add(fVar2);
                            }
                            i2++;
                        }
                    } else {
                        if (i != 3) {
                            return;
                        }
                        fVar.f1259e = f.a.BOTTOM;
                        while (i2 < aVar.m0) {
                            b.g.b.h.d dVar3 = aVar.l0[i2];
                            if (z || dVar3.c0 != 8) {
                                f fVar3 = dVar3.f1236e.i;
                                fVar3.k.add(this.h);
                                this.h.l.add(fVar3);
                            }
                            i2++;
                        }
                    }
                    m(this.f1274b.f1236e.h);
                    oVar = this.f1274b.f1236e;
                } else {
                    fVar.f1259e = f.a.RIGHT;
                    while (i2 < aVar.m0) {
                        b.g.b.h.d dVar4 = aVar.l0[i2];
                        if (z || dVar4.c0 != 8) {
                            f fVar4 = dVar4.f1235d.i;
                            fVar4.k.add(this.h);
                            this.h.l.add(fVar4);
                        }
                        i2++;
                    }
                }
                m(oVar.i);
            }
            fVar.f1259e = f.a.LEFT;
            while (i2 < aVar.m0) {
                b.g.b.h.d dVar5 = aVar.l0[i2];
                if (z || dVar5.c0 != 8) {
                    f fVar5 = dVar5.f1235d.h;
                    fVar5.k.add(this.h);
                    this.h.l.add(fVar5);
                }
                i2++;
            }
            m(this.f1274b.f1235d.h);
            oVar = this.f1274b.f1235d;
            m(oVar.i);
        }
    }

    @Override // b.g.b.h.l.o
    public void e() {
        b.g.b.h.d dVar = this.f1274b;
        if (dVar instanceof b.g.b.h.a) {
            int i = ((b.g.b.h.a) dVar).n0;
            if (i == 0 || i == 1) {
                dVar.U = this.h.g;
            } else {
                dVar.V = this.h.g;
            }
        }
    }

    @Override // b.g.b.h.l.o
    public void f() {
        this.f1275c = null;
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
