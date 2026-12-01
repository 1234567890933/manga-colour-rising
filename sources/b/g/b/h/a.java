package b.g.b.h;

/* JADX INFO: loaded from: classes.dex */
public class a extends h {
    public int n0 = 0;
    public boolean o0 = true;
    public int p0 = 0;
    public boolean q0 = false;

    @Override // b.g.b.h.d
    public boolean A() {
        return this.q0;
    }

    public boolean Q() {
        int i;
        c cVarI;
        c cVarI2;
        c cVarI3;
        int i2;
        int i3;
        c.a aVar = c.a.BOTTOM;
        c.a aVar2 = c.a.TOP;
        c.a aVar3 = c.a.RIGHT;
        c.a aVar4 = c.a.LEFT;
        int i4 = 0;
        boolean z = true;
        while (true) {
            i = this.m0;
            if (i4 >= i) {
                break;
            }
            d dVar = this.l0[i4];
            if ((this.o0 || dVar.e()) && ((((i2 = this.n0) == 0 || i2 == 1) && !dVar.z()) || (((i3 = this.n0) == 2 || i3 == 3) && !dVar.A()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.m0; i5++) {
            d dVar2 = this.l0[i5];
            if (this.o0 || dVar2.e()) {
                if (!z2) {
                    int i6 = this.n0;
                    if (i6 == 0) {
                        cVarI3 = dVar2.i(aVar4);
                    } else if (i6 == 1) {
                        cVarI3 = dVar2.i(aVar3);
                    } else if (i6 == 2) {
                        cVarI3 = dVar2.i(aVar2);
                    } else {
                        if (i6 == 3) {
                            cVarI3 = dVar2.i(aVar);
                        }
                        z2 = true;
                    }
                    iMax = cVarI3.c();
                    z2 = true;
                }
                int i7 = this.n0;
                if (i7 == 0) {
                    cVarI2 = dVar2.i(aVar4);
                } else {
                    if (i7 == 1) {
                        cVarI = dVar2.i(aVar3);
                    } else if (i7 == 2) {
                        cVarI2 = dVar2.i(aVar2);
                    } else if (i7 == 3) {
                        cVarI = dVar2.i(aVar);
                    }
                    iMax = Math.max(iMax, cVarI.c());
                }
                iMax = Math.min(iMax, cVarI2.c());
            }
        }
        int i8 = iMax + this.p0;
        int i9 = this.n0;
        if (i9 == 0 || i9 == 1) {
            F(i8, i8);
        } else {
            G(i8, i8);
        }
        this.q0 = true;
        return true;
    }

    public int R() {
        int i = this.n0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // b.g.b.h.d
    public void d(b.g.b.d dVar, boolean z) {
        c[] cVarArr;
        boolean z2;
        b.g.b.g gVar;
        c cVar;
        int i;
        int i2;
        int i3;
        b.g.b.g gVar2;
        int i4;
        d.a aVar = d.a.MATCH_CONSTRAINT;
        c[] cVarArr2 = this.L;
        cVarArr2[0] = this.D;
        cVarArr2[2] = this.E;
        cVarArr2[1] = this.F;
        cVarArr2[3] = this.G;
        int i5 = 0;
        while (true) {
            cVarArr = this.L;
            if (i5 >= cVarArr.length) {
                break;
            }
            cVarArr[i5].i = dVar.l(cVarArr[i5]);
            i5++;
        }
        int i6 = this.n0;
        if (i6 < 0 || i6 >= 4) {
            return;
        }
        c cVar2 = cVarArr[i6];
        if (!this.q0) {
            Q();
        }
        if (this.q0) {
            this.q0 = false;
            int i7 = this.n0;
            if (i7 == 0 || i7 == 1) {
                dVar.e(this.D.i, this.U);
                gVar2 = this.F.i;
                i4 = this.U;
            } else {
                if (i7 != 2 && i7 != 3) {
                    return;
                }
                dVar.e(this.E.i, this.V);
                gVar2 = this.G.i;
                i4 = this.V;
            }
            dVar.e(gVar2, i4);
            return;
        }
        int i8 = 0;
        while (true) {
            if (i8 >= this.m0) {
                z2 = false;
                break;
            }
            d dVar2 = this.l0[i8];
            if ((this.o0 || dVar2.e()) && ((((i2 = this.n0) == 0 || i2 == 1) && dVar2.m() == aVar && dVar2.D.f != null && dVar2.F.f != null) || (((i3 = this.n0) == 2 || i3 == 3) && dVar2.q() == aVar && dVar2.E.f != null && dVar2.G.f != null))) {
                z2 = true;
                break;
            }
            i8++;
        }
        boolean z3 = this.D.e() || this.F.e();
        boolean z4 = this.E.e() || this.G.e();
        int i9 = !z2 && (((i = this.n0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4)))) ? 5 : 4;
        for (int i10 = 0; i10 < this.m0; i10++) {
            d dVar3 = this.l0[i10];
            if (this.o0 || dVar3.e()) {
                b.g.b.g gVarL = dVar.l(dVar3.L[this.n0]);
                c[] cVarArr3 = dVar3.L;
                int i11 = this.n0;
                cVarArr3[i11].i = gVarL;
                int i12 = (cVarArr3[i11].f == null || cVarArr3[i11].f.f1226d != this) ? 0 : cVarArr3[i11].g + 0;
                if (i11 == 0 || i11 == 2) {
                    b.g.b.g gVar3 = cVar2.i;
                    int i13 = this.p0 - i12;
                    b.g.b.b bVarM = dVar.m();
                    b.g.b.g gVarN = dVar.n();
                    gVarN.f1212d = 0;
                    bVarM.f(gVar3, gVarL, gVarN, i13);
                    dVar.c(bVarM);
                } else {
                    b.g.b.g gVar4 = cVar2.i;
                    int i14 = this.p0 + i12;
                    b.g.b.b bVarM2 = dVar.m();
                    b.g.b.g gVarN2 = dVar.n();
                    gVarN2.f1212d = 0;
                    bVarM2.e(gVar4, gVarL, gVarN2, i14);
                    dVar.c(bVarM2);
                }
                dVar.d(cVar2.i, gVarL, this.p0 + i12, i9);
            }
        }
        int i15 = this.n0;
        if (i15 == 0) {
            dVar.d(this.F.i, this.D.i, 0, 8);
            dVar.d(this.D.i, this.P.F.i, 0, 4);
            gVar = this.D.i;
            cVar = this.P.D;
        } else if (i15 == 1) {
            dVar.d(this.D.i, this.F.i, 0, 8);
            dVar.d(this.D.i, this.P.D.i, 0, 4);
            gVar = this.D.i;
            cVar = this.P.F;
        } else if (i15 == 2) {
            dVar.d(this.G.i, this.E.i, 0, 8);
            dVar.d(this.E.i, this.P.G.i, 0, 4);
            gVar = this.E.i;
            cVar = this.P.E;
        } else {
            if (i15 != 3) {
                return;
            }
            dVar.d(this.E.i, this.G.i, 0, 8);
            dVar.d(this.E.i, this.P.E.i, 0, 4);
            gVar = this.E.i;
            cVar = this.P.G;
        }
        dVar.d(gVar, cVar.i, 0, 0);
    }

    @Override // b.g.b.h.d
    public boolean e() {
        return true;
    }

    @Override // b.g.b.h.d
    public String toString() {
        String strF = c.a.a.a.a.f(c.a.a.a.a.j("[Barrier] "), this.d0, " {");
        for (int i = 0; i < this.m0; i++) {
            d dVar = this.l0[i];
            if (i > 0) {
                strF = c.a.a.a.a.d(strF, ", ");
            }
            StringBuilder sbJ = c.a.a.a.a.j(strF);
            sbJ.append(dVar.d0);
            strF = sbJ.toString();
        }
        return c.a.a.a.a.d(strF, "}");
    }

    @Override // b.g.b.h.d
    public boolean z() {
        return this.q0;
    }
}
