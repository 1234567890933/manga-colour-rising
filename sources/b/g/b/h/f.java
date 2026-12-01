package b.g.b.h;

/* JADX INFO: loaded from: classes.dex */
public class f extends d {
    public float l0 = -1.0f;
    public int m0 = -1;
    public int n0 = -1;
    public c o0 = this.E;
    public int p0 = 0;
    public boolean q0;

    public f() {
        this.M.clear();
        this.M.add(this.o0);
        int length = this.L.length;
        for (int i = 0; i < length; i++) {
            this.L[i] = this.o0;
        }
    }

    @Override // b.g.b.h.d
    public boolean A() {
        return this.q0;
    }

    @Override // b.g.b.h.d
    public void O(b.g.b.d dVar, boolean z) {
        if (this.P == null) {
            return;
        }
        int iO = dVar.o(this.o0);
        if (this.p0 == 1) {
            this.U = iO;
            this.V = 0;
            H(this.P.l());
            M(0);
            return;
        }
        this.U = 0;
        this.V = iO;
        M(this.P.r());
        H(0);
    }

    public void P(int i) {
        c cVar = this.o0;
        cVar.f1224b = i;
        cVar.f1225c = true;
        this.q0 = true;
    }

    public void Q(int i) {
        if (this.p0 == i) {
            return;
        }
        this.p0 = i;
        this.M.clear();
        this.o0 = this.p0 == 1 ? this.D : this.E;
        this.M.add(this.o0);
        int length = this.L.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.L[i2] = this.o0;
        }
    }

    @Override // b.g.b.h.d
    public void d(b.g.b.d dVar, boolean z) {
        b.g.b.g gVarL;
        b.g.b.g gVarL2;
        b.g.b.g gVarL3;
        d.a aVar = d.a.WRAP_CONTENT;
        e eVar = (e) this.P;
        if (eVar == null) {
            return;
        }
        Object objI = eVar.i(c.a.LEFT);
        Object objI2 = eVar.i(c.a.RIGHT);
        d dVar2 = this.P;
        boolean z2 = dVar2 != null && dVar2.O[0] == aVar;
        if (this.p0 == 0) {
            objI = eVar.i(c.a.TOP);
            objI2 = eVar.i(c.a.BOTTOM);
            d dVar3 = this.P;
            z2 = dVar3 != null && dVar3.O[1] == aVar;
        }
        if (this.q0) {
            c cVar = this.o0;
            if (cVar.f1225c) {
                b.g.b.g gVarL4 = dVar.l(cVar);
                dVar.e(gVarL4, this.o0.c());
                if (this.m0 != -1) {
                    if (z2) {
                        gVarL3 = dVar.l(objI2);
                        dVar.f(gVarL3, gVarL4, 0, 5);
                    }
                } else if (this.n0 != -1 && z2) {
                    gVarL3 = dVar.l(objI2);
                    dVar.f(gVarL4, dVar.l(objI), 0, 5);
                    dVar.f(gVarL3, gVarL4, 0, 5);
                }
                this.q0 = false;
                return;
            }
        }
        if (this.m0 != -1) {
            gVarL = dVar.l(this.o0);
            dVar.d(gVarL, dVar.l(objI), this.m0, 8);
            if (!z2) {
                return;
            } else {
                gVarL2 = dVar.l(objI2);
            }
        } else {
            if (this.n0 == -1) {
                if (this.l0 != -1.0f) {
                    b.g.b.g gVarL5 = dVar.l(this.o0);
                    b.g.b.g gVarL6 = dVar.l(objI2);
                    float f = this.l0;
                    b.g.b.b bVarM = dVar.m();
                    bVarM.f1194d.g(gVarL5, -1.0f);
                    bVarM.f1194d.g(gVarL6, f);
                    dVar.c(bVarM);
                    return;
                }
                return;
            }
            gVarL = dVar.l(this.o0);
            gVarL2 = dVar.l(objI2);
            dVar.d(gVarL, gVarL2, -this.n0, 8);
            if (!z2) {
                return;
            } else {
                dVar.f(gVarL, dVar.l(objI), 0, 5);
            }
        }
        dVar.f(gVarL2, gVarL, 0, 5);
    }

    @Override // b.g.b.h.d
    public boolean e() {
        return true;
    }

    @Override // b.g.b.h.d
    public c i(c.a aVar) {
        switch (aVar) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return null;
            case LEFT:
            case RIGHT:
                if (this.p0 == 1) {
                    return this.o0;
                }
                break;
            case TOP:
            case BOTTOM:
                if (this.p0 == 0) {
                    return this.o0;
                }
                break;
        }
        throw new AssertionError(aVar.name());
    }

    @Override // b.g.b.h.d
    public boolean z() {
        return this.q0;
    }
}
