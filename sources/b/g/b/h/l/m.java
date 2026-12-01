package b.g.b.h.l;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class m extends o {
    public f k;
    public g l;

    public m(b.g.b.h.d dVar) {
        super(dVar);
        f fVar = new f(this);
        this.k = fVar;
        this.l = null;
        this.h.f1259e = f.a.TOP;
        this.i.f1259e = f.a.BOTTOM;
        fVar.f1259e = f.a.BASELINE;
        this.f = 1;
    }

    @Override // b.g.b.h.l.o, b.g.b.h.l.d
    public void a(d dVar) {
        float f;
        float f2;
        float f3;
        int i;
        b.g.b.h.d.a aVar = b.g.b.h.d.a.MATCH_CONSTRAINT;
        int iOrdinal = this.j.ordinal();
        if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal == 3) {
            b.g.b.h.d dVar2 = this.f1274b;
            l(dVar2.E, dVar2.G, 1);
            return;
        }
        g gVar = this.f1277e;
        if (gVar.f1257c && !gVar.j && this.f1276d == aVar) {
            b.g.b.h.d dVar3 = this.f1274b;
            int i2 = dVar3.m;
            if (i2 == 2) {
                b.g.b.h.d dVar4 = dVar3.P;
                if (dVar4 != null) {
                    g gVar2 = dVar4.f1236e.f1277e;
                    if (gVar2.j) {
                        f = dVar3.t;
                        f2 = gVar2.g;
                        f3 = f2 * f;
                        i = (int) (f3 + 0.5f);
                        gVar.c(i);
                    }
                }
            } else if (i2 == 3) {
                g gVar3 = dVar3.f1235d.f1277e;
                if (gVar3.j) {
                    int i3 = dVar3.T;
                    if (i3 != -1) {
                        if (i3 == 0) {
                            f2 = gVar3.g;
                            f = dVar3.S;
                            f3 = f2 * f;
                            i = (int) (f3 + 0.5f);
                        } else if (i3 != 1) {
                            i = 0;
                        }
                        gVar.c(i);
                    }
                    f3 = gVar3.g / dVar3.S;
                    i = (int) (f3 + 0.5f);
                    gVar.c(i);
                }
            }
        }
        f fVar = this.h;
        if (fVar.f1257c) {
            f fVar2 = this.i;
            if (fVar2.f1257c) {
                if (fVar.j && fVar2.j && this.f1277e.j) {
                    return;
                }
                if (!this.f1277e.j && this.f1276d == aVar) {
                    b.g.b.h.d dVar5 = this.f1274b;
                    if (dVar5.l == 0 && !dVar5.x()) {
                        f fVar3 = this.h.l.get(0);
                        f fVar4 = this.i.l.get(0);
                        int i4 = fVar3.g;
                        f fVar5 = this.h;
                        int i5 = i4 + fVar5.f;
                        int i6 = fVar4.g + this.i.f;
                        fVar5.c(i5);
                        this.i.c(i6);
                        this.f1277e.c(i6 - i5);
                        return;
                    }
                }
                if (!this.f1277e.j && this.f1276d == aVar && this.f1273a == 1 && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    f fVar6 = this.h.l.get(0);
                    int i7 = (this.i.l.get(0).g + this.i.f) - (fVar6.g + this.h.f);
                    g gVar4 = this.f1277e;
                    int i8 = gVar4.m;
                    if (i7 < i8) {
                        gVar4.c(i7);
                    } else {
                        gVar4.c(i8);
                    }
                }
                if (this.f1277e.j && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    f fVar7 = this.h.l.get(0);
                    f fVar8 = this.i.l.get(0);
                    int i9 = fVar7.g;
                    f fVar9 = this.h;
                    int i10 = fVar9.f + i9;
                    int i11 = fVar8.g;
                    int i12 = this.i.f + i11;
                    float f4 = this.f1274b.a0;
                    if (fVar7 == fVar8) {
                        f4 = 0.5f;
                    } else {
                        i9 = i10;
                        i11 = i12;
                    }
                    fVar9.c((int) ((((i11 - i9) - this.f1277e.g) * f4) + i9 + 0.5f));
                    this.i.c(this.h.g + this.f1277e.g);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0421 A[PHI: r0
      0x0421: PHI (r0v27 b.g.b.h.l.k) = (r0v14 b.g.b.h.l.k), (r0v41 b.g.b.h.l.k) binds: [B:158:0x041f, B:132:0x0378] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x031c, code lost:
    
        if (r10.f1274b.y != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x031e, code lost:
    
        r0 = r10.k;
        r1 = r10.h;
        r2 = r10.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03b1, code lost:
    
        if (r10.f1274b.y != false) goto L118;
     */
    @Override // b.g.b.h.l.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d() {
        b.g.b.h.d dVar;
        b.g.b.h.d dVar2;
        k kVar;
        List<d> list;
        b.g.b.h.d dVar3;
        f fVar;
        f fVar2;
        b.g.b.h.d dVar4;
        b.g.b.h.d.a aVar = b.g.b.h.d.a.MATCH_PARENT;
        b.g.b.h.d.a aVar2 = b.g.b.h.d.a.FIXED;
        b.g.b.h.d.a aVar3 = b.g.b.h.d.a.MATCH_CONSTRAINT;
        b.g.b.h.d dVar5 = this.f1274b;
        if (dVar5.f1232a) {
            this.f1277e.c(dVar5.l());
        }
        if (!this.f1277e.j) {
            this.f1276d = this.f1274b.q();
            if (this.f1274b.y) {
                this.l = new a(this);
            }
            b.g.b.h.d.a aVar4 = this.f1276d;
            if (aVar4 != aVar3) {
                if (aVar4 == aVar && (dVar4 = this.f1274b.P) != null && dVar4.q() == aVar2) {
                    int iL = (dVar4.l() - this.f1274b.E.d()) - this.f1274b.G.d();
                    b(this.h, dVar4.f1236e.h, this.f1274b.E.d());
                    b(this.i, dVar4.f1236e.i, -this.f1274b.G.d());
                    this.f1277e.c(iL);
                    return;
                }
                if (this.f1276d == aVar2) {
                    this.f1277e.c(this.f1274b.l());
                }
            }
        } else if (this.f1276d == aVar && (dVar = this.f1274b.P) != null && dVar.q() == aVar2) {
            b(this.h, dVar.f1236e.h, this.f1274b.E.d());
            b(this.i, dVar.f1236e.i, -this.f1274b.G.d());
            return;
        }
        g gVar = this.f1277e;
        boolean z = gVar.j;
        if (z) {
            b.g.b.h.d dVar6 = this.f1274b;
            if (dVar6.f1232a) {
                b.g.b.h.c[] cVarArr = dVar6.L;
                if (cVarArr[2].f != null && cVarArr[3].f != null) {
                    if (dVar6.x()) {
                        this.h.f = this.f1274b.L[2].d();
                        this.i.f = -this.f1274b.L[3].d();
                    } else {
                        f fVarH = h(this.f1274b.L[2]);
                        if (fVarH != null) {
                            f fVar3 = this.h;
                            int iD = this.f1274b.L[2].d();
                            fVar3.l.add(fVarH);
                            fVar3.f = iD;
                            fVarH.k.add(fVar3);
                        }
                        f fVarH2 = h(this.f1274b.L[3]);
                        if (fVarH2 != null) {
                            f fVar4 = this.i;
                            int i = -this.f1274b.L[3].d();
                            fVar4.l.add(fVarH2);
                            fVar4.f = i;
                            fVarH2.k.add(fVar4);
                        }
                        this.h.f1256b = true;
                        this.i.f1256b = true;
                    }
                    dVar3 = this.f1274b;
                    if (!dVar3.y) {
                        return;
                    }
                    fVar = this.k;
                    fVar2 = this.h;
                } else if (cVarArr[2].f != null) {
                    f fVarH3 = h(cVarArr[2]);
                    if (fVarH3 == null) {
                        return;
                    }
                    f fVar5 = this.h;
                    int iD2 = this.f1274b.L[2].d();
                    fVar5.l.add(fVarH3);
                    fVar5.f = iD2;
                    fVarH3.k.add(fVar5);
                    b(this.i, this.h, this.f1277e.g);
                    dVar3 = this.f1274b;
                    if (!dVar3.y) {
                        return;
                    }
                    fVar = this.k;
                    fVar2 = this.h;
                } else if (cVarArr[3].f != null) {
                    f fVarH4 = h(cVarArr[3]);
                    if (fVarH4 != null) {
                        f fVar6 = this.i;
                        int i2 = -this.f1274b.L[3].d();
                        fVar6.l.add(fVarH4);
                        fVar6.f = i2;
                        fVarH4.k.add(fVar6);
                        b(this.h, this.i, -this.f1277e.g);
                    }
                    dVar3 = this.f1274b;
                    if (!dVar3.y) {
                        return;
                    }
                    fVar = this.k;
                    fVar2 = this.h;
                } else {
                    if (cVarArr[4].f != null) {
                        f fVarH5 = h(cVarArr[4]);
                        if (fVarH5 != null) {
                            f fVar7 = this.k;
                            fVar7.l.add(fVarH5);
                            fVar7.f = 0;
                            fVarH5.k.add(fVar7);
                            b(this.h, this.k, -this.f1274b.W);
                            b(this.i, this.h, this.f1277e.g);
                            return;
                        }
                        return;
                    }
                    if ((dVar6 instanceof b.g.b.h.g) || dVar6.P == null || dVar6.i(b.g.b.h.c.a.CENTER).f != null) {
                        return;
                    }
                    b.g.b.h.d dVar7 = this.f1274b;
                    b(this.h, dVar7.P.f1236e.h, dVar7.t());
                    b(this.i, this.h, this.f1277e.g);
                    dVar3 = this.f1274b;
                    if (!dVar3.y) {
                        return;
                    }
                    fVar = this.k;
                    fVar2 = this.h;
                }
                b(fVar, fVar2, dVar3.W);
                return;
            }
        }
        if (z || this.f1276d != aVar3) {
            gVar.k.add(this);
            if (gVar.j) {
                a(this);
            }
        } else {
            b.g.b.h.d dVar8 = this.f1274b;
            int i3 = dVar8.m;
            if (i3 == 2) {
                b.g.b.h.d dVar9 = dVar8.P;
                if (dVar9 != null) {
                    g gVar2 = dVar9.f1236e.f1277e;
                    gVar.l.add(gVar2);
                    list = gVar2.k;
                    list.add(this.f1277e);
                    g gVar3 = this.f1277e;
                    gVar3.f1256b = true;
                    gVar3.k.add(this.h);
                    this.f1277e.k.add(this.i);
                }
            } else if (i3 == 3 && !dVar8.x()) {
                b.g.b.h.d dVar10 = this.f1274b;
                if (dVar10.l != 3) {
                    g gVar4 = dVar10.f1235d.f1277e;
                    this.f1277e.l.add(gVar4);
                    list = gVar4.k;
                    list.add(this.f1277e);
                    g gVar5 = this.f1277e;
                    gVar5.f1256b = true;
                    gVar5.k.add(this.h);
                    this.f1277e.k.add(this.i);
                }
            }
        }
        b.g.b.h.d dVar11 = this.f1274b;
        b.g.b.h.c[] cVarArr2 = dVar11.L;
        if (cVarArr2[2].f == null || cVarArr2[3].f == null) {
            if (cVarArr2[2].f != null) {
                f fVarH6 = h(cVarArr2[2]);
                if (fVarH6 != null) {
                    f fVar8 = this.h;
                    int iD3 = this.f1274b.L[2].d();
                    fVar8.l.add(fVarH6);
                    fVar8.f = iD3;
                    fVarH6.k.add(fVar8);
                    c(this.i, this.h, 1, this.f1277e);
                    if (this.f1274b.y) {
                        c(this.k, this.h, 1, this.l);
                    }
                    if (this.f1276d == aVar3) {
                        b.g.b.h.d dVar12 = this.f1274b;
                        if (dVar12.S > 0.0f) {
                            kVar = dVar12.f1235d;
                            if (kVar.f1276d == aVar3) {
                                kVar.f1277e.k.add(this.f1277e);
                                this.f1277e.l.add(this.f1274b.f1235d.f1277e);
                                this.f1277e.f1255a = this;
                            }
                        }
                    }
                }
            } else if (cVarArr2[3].f != null) {
                f fVarH7 = h(cVarArr2[3]);
                if (fVarH7 != null) {
                    f fVar9 = this.i;
                    int i4 = -this.f1274b.L[3].d();
                    fVar9.l.add(fVarH7);
                    fVar9.f = i4;
                    fVarH7.k.add(fVar9);
                    c(this.h, this.i, -1, this.f1277e);
                }
            } else if (cVarArr2[4].f != null) {
                f fVarH8 = h(cVarArr2[4]);
                if (fVarH8 != null) {
                    f fVar10 = this.k;
                    fVar10.l.add(fVarH8);
                    fVar10.f = 0;
                    fVarH8.k.add(fVar10);
                    c(this.h, this.k, -1, this.l);
                    f fVar11 = this.i;
                    f fVar12 = this.h;
                    g gVar6 = this.f1277e;
                    c(fVar11, fVar12, 1, gVar6);
                }
            } else if (!(dVar11 instanceof b.g.b.h.g) && (dVar2 = dVar11.P) != null) {
                b(this.h, dVar2.f1236e.h, dVar11.t());
                c(this.i, this.h, 1, this.f1277e);
                if (this.f1274b.y) {
                    c(this.k, this.h, 1, this.l);
                }
                if (this.f1276d == aVar3) {
                    b.g.b.h.d dVar13 = this.f1274b;
                    if (dVar13.S > 0.0f) {
                        kVar = dVar13.f1235d;
                        if (kVar.f1276d == aVar3) {
                            kVar.f1277e.k.add(this.f1277e);
                            this.f1277e.l.add(this.f1274b.f1235d.f1277e);
                            this.f1277e.f1255a = this;
                        }
                    }
                }
            }
        } else if (dVar11.x()) {
            this.h.f = this.f1274b.L[2].d();
            this.i.f = -this.f1274b.L[3].d();
        } else {
            f fVarH9 = h(this.f1274b.L[2]);
            f fVarH10 = h(this.f1274b.L[3]);
            fVarH9.k.add(this);
            if (fVarH9.j) {
                a(this);
            }
            fVarH10.k.add(this);
            if (fVarH10.j) {
                a(this);
            }
            this.j = o.a.CENTER;
        }
        if (this.f1277e.l.size() == 0) {
            this.f1277e.f1257c = true;
        }
    }

    @Override // b.g.b.h.l.o
    public void e() {
        f fVar = this.h;
        if (fVar.j) {
            this.f1274b.V = fVar.g;
        }
    }

    @Override // b.g.b.h.l.o
    public void f() {
        this.f1275c = null;
        this.h.b();
        this.i.b();
        this.k.b();
        this.f1277e.b();
        this.g = false;
    }

    @Override // b.g.b.h.l.o
    public boolean k() {
        return this.f1276d != b.g.b.h.d.a.MATCH_CONSTRAINT || this.f1274b.m == 0;
    }

    public void m() {
        this.g = false;
        this.h.b();
        this.h.j = false;
        this.i.b();
        this.i.j = false;
        this.k.b();
        this.k.j = false;
        this.f1277e.j = false;
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("VerticalRun ");
        sbJ.append(this.f1274b.d0);
        return sbJ.toString();
    }
}
