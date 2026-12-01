package b.g.b.h.l;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class k extends o {
    public static int[] k = new int[2];

    public k(b.g.b.h.d dVar) {
        super(dVar);
        this.h.f1259e = f.a.LEFT;
        this.i.f1259e = f.a.RIGHT;
        this.f = 0;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0264, code lost:
    
        if (r7 != 1) goto L135;
     */
    @Override // b.g.b.h.l.o, b.g.b.h.l.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(d dVar) {
        float f;
        float f2;
        float f3;
        int iG;
        int iG2;
        float f4;
        int iG3;
        int iG4;
        float f5;
        b.g.b.h.d.a aVar = b.g.b.h.d.a.MATCH_CONSTRAINT;
        int[] iArr = k;
        int iOrdinal = this.j.ordinal();
        if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal == 3) {
            b.g.b.h.d dVar2 = this.f1274b;
            l(dVar2.D, dVar2.F, 0);
            return;
        }
        g gVar = this.f1277e;
        if (!gVar.j && this.f1276d == aVar) {
            b.g.b.h.d dVar3 = this.f1274b;
            int i = dVar3.l;
            if (i == 2) {
                b.g.b.h.d dVar4 = dVar3.P;
                if (dVar4 != null) {
                    g gVar2 = dVar4.f1235d.f1277e;
                    if (gVar2.j) {
                        f = dVar3.q;
                        f2 = gVar2.g;
                        f3 = f2 * f;
                        iG = (int) (f3 + 0.5f);
                        gVar.c(iG);
                    }
                }
            } else if (i == 3) {
                int i2 = dVar3.m;
                if (i2 == 0 || i2 == 3) {
                    m mVar = dVar3.f1236e;
                    f fVar = mVar.h;
                    f fVar2 = mVar.i;
                    boolean z = dVar3.D.f != null;
                    boolean z2 = dVar3.E.f != null;
                    boolean z3 = dVar3.F.f != null;
                    boolean z4 = dVar3.G.f != null;
                    int i3 = dVar3.T;
                    if (z && z2 && z3 && z4) {
                        float f6 = dVar3.S;
                        if (fVar.j && fVar2.j) {
                            f fVar3 = this.h;
                            if (fVar3.f1257c && this.i.f1257c) {
                                m(iArr, fVar3.l.get(0).g + this.h.f, this.i.l.get(0).g - this.i.f, fVar.g + fVar.f, fVar2.g - fVar2.f, f6, i3);
                                this.f1277e.c(iArr[0]);
                                this.f1274b.f1236e.f1277e.c(iArr[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.h;
                        if (fVar4.j) {
                            f fVar5 = this.i;
                            if (fVar5.j) {
                                if (!fVar.f1257c || !fVar2.f1257c) {
                                    return;
                                }
                                m(iArr, fVar4.g + fVar4.f, fVar5.g - fVar5.f, fVar.l.get(0).g + fVar.f, fVar2.l.get(0).g - fVar2.f, f6, i3);
                                this.f1277e.c(iArr[0]);
                                this.f1274b.f1236e.f1277e.c(iArr[1]);
                            }
                        }
                        f fVar6 = this.h;
                        if (!fVar6.f1257c || !this.i.f1257c || !fVar.f1257c || !fVar2.f1257c) {
                            return;
                        }
                        m(iArr, fVar6.l.get(0).g + this.h.f, this.i.l.get(0).g - this.i.f, fVar.l.get(0).g + fVar.f, fVar2.l.get(0).g - fVar2.f, f6, i3);
                        this.f1277e.c(iArr[0]);
                        gVar = this.f1274b.f1236e.f1277e;
                        iG = iArr[1];
                    } else if (z && z3) {
                        f fVar7 = this.h;
                        if (!fVar7.f1257c || !this.i.f1257c) {
                            return;
                        }
                        float f7 = dVar3.S;
                        int i4 = fVar7.l.get(0).g + this.h.f;
                        int i5 = this.i.l.get(0).g - this.i.f;
                        if (i3 == -1 || i3 == 0) {
                            iG3 = g(i5 - i4, 0);
                            int i6 = (int) ((iG3 * f7) + 0.5f);
                            iG4 = g(i6, 1);
                            if (i6 != iG4) {
                                f5 = iG4 / f7;
                                iG3 = (int) (f5 + 0.5f);
                            }
                            this.f1277e.c(iG3);
                            this.f1274b.f1236e.f1277e.c(iG4);
                        } else if (i3 == 1) {
                            iG3 = g(i5 - i4, 0);
                            int i7 = (int) ((iG3 / f7) + 0.5f);
                            iG4 = g(i7, 1);
                            if (i7 != iG4) {
                                f5 = iG4 * f7;
                                iG3 = (int) (f5 + 0.5f);
                            }
                            this.f1277e.c(iG3);
                            this.f1274b.f1236e.f1277e.c(iG4);
                        }
                    } else if (z2 && z4) {
                        if (!fVar.f1257c || !fVar2.f1257c) {
                            return;
                        }
                        float f8 = dVar3.S;
                        int i8 = fVar.l.get(0).g + fVar.f;
                        int i9 = fVar2.l.get(0).g - fVar2.f;
                        if (i3 == -1) {
                            iG = g(i9 - i8, 1);
                            int i10 = (int) ((iG / f8) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                f4 = iG2 * f8;
                                iG = (int) (f4 + 0.5f);
                            }
                            this.f1277e.c(iG2);
                            gVar = this.f1274b.f1236e.f1277e;
                        } else if (i3 == 0) {
                            iG = g(i9 - i8, 1);
                            int i11 = (int) ((iG * f8) + 0.5f);
                            iG2 = g(i11, 0);
                            if (i11 != iG2) {
                                f4 = iG2 / f8;
                                iG = (int) (f4 + 0.5f);
                            }
                            this.f1277e.c(iG2);
                            gVar = this.f1274b.f1236e.f1277e;
                        }
                    }
                } else {
                    int i12 = dVar3.T;
                    if (i12 != -1) {
                        if (i12 == 0) {
                            f3 = dVar3.f1236e.f1277e.g / dVar3.S;
                            iG = (int) (f3 + 0.5f);
                        } else if (i12 != 1) {
                            iG = 0;
                        }
                    }
                    f2 = dVar3.f1236e.f1277e.g;
                    f = dVar3.S;
                    f3 = f2 * f;
                    iG = (int) (f3 + 0.5f);
                }
                gVar.c(iG);
            }
        }
        f fVar8 = this.h;
        if (fVar8.f1257c) {
            f fVar9 = this.i;
            if (fVar9.f1257c) {
                if (fVar8.j && fVar9.j && this.f1277e.j) {
                    return;
                }
                if (!this.f1277e.j && this.f1276d == aVar) {
                    b.g.b.h.d dVar5 = this.f1274b;
                    if (dVar5.l == 0 && !dVar5.w()) {
                        f fVar10 = this.h.l.get(0);
                        f fVar11 = this.i.l.get(0);
                        int i13 = fVar10.g;
                        f fVar12 = this.h;
                        int i14 = i13 + fVar12.f;
                        int i15 = fVar11.g + this.i.f;
                        fVar12.c(i14);
                        this.i.c(i15);
                        this.f1277e.c(i15 - i14);
                        return;
                    }
                }
                if (!this.f1277e.j && this.f1276d == aVar && this.f1273a == 1 && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    int iMin = Math.min((this.i.l.get(0).g + this.i.f) - (this.h.l.get(0).g + this.h.f), this.f1277e.m);
                    b.g.b.h.d dVar6 = this.f1274b;
                    int i16 = dVar6.p;
                    int iMax = Math.max(dVar6.o, iMin);
                    if (i16 > 0) {
                        iMax = Math.min(i16, iMax);
                    }
                    this.f1277e.c(iMax);
                }
                if (this.f1277e.j) {
                    f fVar13 = this.h.l.get(0);
                    f fVar14 = this.i.l.get(0);
                    int i17 = fVar13.g;
                    f fVar15 = this.h;
                    int i18 = fVar15.f + i17;
                    int i19 = fVar14.g;
                    int i20 = this.i.f + i19;
                    float f9 = this.f1274b.Z;
                    if (fVar13 == fVar14) {
                        f9 = 0.5f;
                    } else {
                        i17 = i18;
                        i19 = i20;
                    }
                    fVar15.c((int) ((((i19 - i17) - this.f1277e.g) * f9) + i17 + 0.5f));
                    this.i.c(this.h.g + this.f1277e.g);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x035f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0367  */
    /* JADX WARN: Code duplicated, block: B:112:0x0380  */
    /* JADX WARN: Code duplicated, block: B:114:0x0386  */
    /* JADX WARN: Code duplicated, block: B:116:0x038e  */
    /* JADX WARN: Code duplicated, block: B:117:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01db  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x0205  */
    /* JADX WARN: Code duplicated, block: B:80:0x0253  */
    /* JADX WARN: Code duplicated, block: B:82:0x025b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0274  */
    /* JADX WARN: Code duplicated, block: B:84:0x027b  */
    /* JADX WARN: Code duplicated, block: B:87:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:90:0x02ce  */
    @Override // b.g.b.h.l.o
    public void d() {
        b.g.b.h.d dVar;
        b.g.b.h.d dVar2;
        b.g.b.h.c[] cVarArr;
        b.g.b.h.d dVar3;
        f fVarH;
        f fVarH2;
        f fVar;
        b.g.b.h.c cVar;
        b.g.b.h.d dVar4;
        int i;
        b.g.b.h.d dVar5;
        List<d> list;
        d dVar6;
        f fVar2;
        f fVar3;
        f fVar4;
        int i2;
        b.g.b.h.d dVar7;
        b.g.b.h.d.a aVar = b.g.b.h.d.a.MATCH_CONSTRAINT;
        b.g.b.h.d.a aVar2 = b.g.b.h.d.a.MATCH_PARENT;
        b.g.b.h.d.a aVar3 = b.g.b.h.d.a.FIXED;
        b.g.b.h.d dVar8 = this.f1274b;
        if (dVar8.f1232a) {
            this.f1277e.c(dVar8.r());
        }
        if (!this.f1277e.j) {
            b.g.b.h.d.a aVarM = this.f1274b.m();
            this.f1276d = aVarM;
            if (aVarM != aVar) {
                if (aVarM == aVar2 && (((dVar7 = this.f1274b.P) != null && dVar7.m() == aVar3) || dVar7.m() == aVar2)) {
                    int iR = (dVar7.r() - this.f1274b.D.d()) - this.f1274b.F.d();
                    b(this.h, dVar7.f1235d.h, this.f1274b.D.d());
                    b(this.i, dVar7.f1235d.i, -this.f1274b.F.d());
                    this.f1277e.c(iR);
                    return;
                }
                if (this.f1276d == aVar3) {
                    this.f1277e.c(this.f1274b.r());
                }
            }
        } else if (this.f1276d == aVar2 && (((dVar = this.f1274b.P) != null && dVar.m() == aVar3) || dVar.m() == aVar2)) {
            b(this.h, dVar.f1235d.h, this.f1274b.D.d());
            b(this.i, dVar.f1235d.i, -this.f1274b.F.d());
            return;
        }
        g gVar = this.f1277e;
        if (!gVar.j) {
            if (this.f1276d == aVar) {
                dVar4 = this.f1274b;
                i = dVar4.l;
                if (i != 2) {
                    dVar5 = dVar4.P;
                    if (dVar5 != null) {
                        g gVar2 = dVar5.f1236e.f1277e;
                        gVar.l.add(gVar2);
                        gVar2.k.add(this.f1277e);
                        g gVar3 = this.f1277e;
                        gVar3.f1256b = true;
                        gVar3.k.add(this.h);
                        list = this.f1277e.k;
                        dVar6 = this.i;
                        list.add(dVar6);
                    }
                } else if (i == 3) {
                    if (dVar4.m == 3) {
                        this.h.f1255a = this;
                        this.i.f1255a = this;
                        m mVar = dVar4.f1236e;
                        mVar.h.f1255a = this;
                        mVar.i.f1255a = this;
                        gVar.f1255a = this;
                        if (dVar4.x()) {
                            this.f1277e.l.add(this.f1274b.f1236e.f1277e);
                            this.f1274b.f1236e.f1277e.k.add(this.f1277e);
                            m mVar2 = this.f1274b.f1236e;
                            mVar2.f1277e.f1255a = this;
                            this.f1277e.l.add(mVar2.h);
                            this.f1277e.l.add(this.f1274b.f1236e.i);
                            this.f1274b.f1236e.h.k.add(this.f1277e);
                            list = this.f1274b.f1236e.i.k;
                            dVar6 = this.f1277e;
                        } else if (this.f1274b.w()) {
                            this.f1274b.f1236e.f1277e.l.add(this.f1277e);
                            list = this.f1277e.k;
                            dVar6 = this.f1274b.f1236e.f1277e;
                        } else {
                            fVar2 = this.f1274b.f1236e.f1277e;
                        }
                        list.add(dVar6);
                    } else {
                        g gVar4 = dVar4.f1236e.f1277e;
                        gVar.l.add(gVar4);
                        gVar4.k.add(this.f1277e);
                        this.f1274b.f1236e.h.k.add(this.f1277e);
                        this.f1274b.f1236e.i.k.add(this.f1277e);
                        g gVar5 = this.f1277e;
                        gVar5.f1256b = true;
                        gVar5.k.add(this.h);
                        this.f1277e.k.add(this.i);
                        this.h.l.add(this.f1277e);
                        fVar2 = this.i;
                    }
                    list = fVar2.l;
                    dVar6 = this.f1277e;
                    list.add(dVar6);
                }
            }
            dVar2 = this.f1274b;
            cVarArr = dVar2.L;
            if (cVarArr[0].f != null) {
            }
            if (cVarArr[0].f == null) {
                if (cVarArr[1].f == null) {
                    if (dVar2 instanceof b.g.b.h.g) {
                        return;
                    } else {
                        return;
                    }
                }
                fVarH = h(cVarArr[1]);
                if (fVarH != null) {
                    f fVar5 = this.i;
                    int i3 = -this.f1274b.L[1].d();
                    fVar5.l.add(fVarH);
                    fVar5.f = i3;
                    fVarH.k.add(fVar5);
                    c(this.h, this.i, -1, this.f1277e);
                    return;
                }
                return;
            }
            fVarH2 = h(cVarArr[0]);
            if (fVarH2 != null) {
                return;
            }
            f fVar6 = this.h;
            int iD = this.f1274b.L[0].d();
            fVar6.l.add(fVarH2);
            fVar6.f = iD;
            fVarH2.k.add(fVar6);
            c(this.i, this.h, 1, this.f1277e);
            return;
        }
        b.g.b.h.d dVar9 = this.f1274b;
        if (dVar9.f1232a) {
            b.g.b.h.c[] cVarArr2 = dVar9.L;
            if (cVarArr2[0].f == null || cVarArr2[1].f == null) {
                if (cVarArr2[0].f == null) {
                    if (cVarArr2[1].f != null) {
                        f fVarH3 = h(cVarArr2[1]);
                        if (fVarH3 == null) {
                            return;
                        }
                        f fVar7 = this.i;
                        int i4 = -this.f1274b.L[1].d();
                        fVar7.l.add(fVarH3);
                        fVar7.f = i4;
                        fVarH3.k.add(fVar7);
                        fVar3 = this.h;
                        fVar4 = this.i;
                        i2 = -this.f1277e.g;
                    } else {
                        if ((dVar9 instanceof b.g.b.h.g) || dVar9.P == null || dVar9.i(b.g.b.h.c.a.CENTER).f != null) {
                            return;
                        }
                        b.g.b.h.d dVar10 = this.f1274b;
                        b(this.h, dVar10.P.f1235d.h, dVar10.s());
                    }
                    b(fVar3, fVar4, i2);
                    return;
                }
                f fVarH4 = h(cVarArr2[0]);
                if (fVarH4 == null) {
                    return;
                }
                f fVar8 = this.h;
                int iD2 = this.f1274b.L[0].d();
                fVar8.l.add(fVarH4);
                fVar8.f = iD2;
                fVarH4.k.add(fVar8);
                fVar3 = this.i;
                fVar4 = this.h;
                i2 = this.f1277e.g;
                b(fVar3, fVar4, i2);
                return;
            }
            if (!dVar9.w()) {
                f fVarH5 = h(this.f1274b.L[0]);
                if (fVarH5 != null) {
                    f fVar9 = this.h;
                    int iD3 = this.f1274b.L[0].d();
                    fVar9.l.add(fVarH5);
                    fVar9.f = iD3;
                    fVarH5.k.add(fVar9);
                }
                f fVarH6 = h(this.f1274b.L[1]);
                if (fVarH6 != null) {
                    f fVar10 = this.i;
                    int i5 = -this.f1274b.L[1].d();
                    fVar10.l.add(fVarH6);
                    fVar10.f = i5;
                    fVarH6.k.add(fVar10);
                }
                this.h.f1256b = true;
                this.i.f1256b = true;
                return;
            }
            this.h.f = this.f1274b.L[0].d();
            fVar = this.i;
            cVar = this.f1274b.L[1];
        } else {
            if (this.f1276d == aVar) {
                dVar4 = this.f1274b;
                i = dVar4.l;
                if (i != 2) {
                    dVar5 = dVar4.P;
                    if (dVar5 != null) {
                        g gVar6 = dVar5.f1236e.f1277e;
                        gVar.l.add(gVar6);
                        gVar6.k.add(this.f1277e);
                        g gVar7 = this.f1277e;
                        gVar7.f1256b = true;
                        gVar7.k.add(this.h);
                        list = this.f1277e.k;
                        dVar6 = this.i;
                        list.add(dVar6);
                    }
                } else if (i == 3) {
                    if (dVar4.m == 3) {
                        this.h.f1255a = this;
                        this.i.f1255a = this;
                        m mVar3 = dVar4.f1236e;
                        mVar3.h.f1255a = this;
                        mVar3.i.f1255a = this;
                        gVar.f1255a = this;
                        if (dVar4.x()) {
                            this.f1277e.l.add(this.f1274b.f1236e.f1277e);
                            this.f1274b.f1236e.f1277e.k.add(this.f1277e);
                            m mVar4 = this.f1274b.f1236e;
                            mVar4.f1277e.f1255a = this;
                            this.f1277e.l.add(mVar4.h);
                            this.f1277e.l.add(this.f1274b.f1236e.i);
                            this.f1274b.f1236e.h.k.add(this.f1277e);
                            list = this.f1274b.f1236e.i.k;
                            dVar6 = this.f1277e;
                        } else if (this.f1274b.w()) {
                            this.f1274b.f1236e.f1277e.l.add(this.f1277e);
                            list = this.f1277e.k;
                            dVar6 = this.f1274b.f1236e.f1277e;
                        } else {
                            fVar2 = this.f1274b.f1236e.f1277e;
                        }
                        list.add(dVar6);
                    } else {
                        g gVar8 = dVar4.f1236e.f1277e;
                        gVar.l.add(gVar8);
                        gVar8.k.add(this.f1277e);
                        this.f1274b.f1236e.h.k.add(this.f1277e);
                        this.f1274b.f1236e.i.k.add(this.f1277e);
                        g gVar9 = this.f1277e;
                        gVar9.f1256b = true;
                        gVar9.k.add(this.h);
                        this.f1277e.k.add(this.i);
                        this.h.l.add(this.f1277e);
                        fVar2 = this.i;
                    }
                    list = fVar2.l;
                    dVar6 = this.f1277e;
                    list.add(dVar6);
                }
            }
            dVar2 = this.f1274b;
            cVarArr = dVar2.L;
            if (cVarArr[0].f != null || cVarArr[1].f == null) {
                if (cVarArr[0].f == null) {
                    fVarH2 = h(cVarArr[0]);
                    if (fVarH2 != null) {
                        return;
                    }
                    f fVar11 = this.h;
                    int iD4 = this.f1274b.L[0].d();
                    fVar11.l.add(fVarH2);
                    fVar11.f = iD4;
                    fVarH2.k.add(fVar11);
                } else {
                    if (cVarArr[1].f == null) {
                        fVarH = h(cVarArr[1]);
                        if (fVarH != null) {
                            f fVar12 = this.i;
                            int i6 = -this.f1274b.L[1].d();
                            fVar12.l.add(fVarH);
                            fVar12.f = i6;
                            fVarH.k.add(fVar12);
                            c(this.h, this.i, -1, this.f1277e);
                            return;
                        }
                        return;
                    }
                    if ((dVar2 instanceof b.g.b.h.g) || (dVar3 = dVar2.P) == null) {
                        return;
                    } else {
                        b(this.h, dVar3.f1235d.h, dVar2.s());
                    }
                }
                c(this.i, this.h, 1, this.f1277e);
                return;
            }
            if (!dVar2.w()) {
                f fVarH7 = h(this.f1274b.L[0]);
                f fVarH8 = h(this.f1274b.L[1]);
                fVarH7.k.add(this);
                if (fVarH7.j) {
                    a(this);
                }
                fVarH8.k.add(this);
                if (fVarH8.j) {
                    a(this);
                }
                this.j = o.a.CENTER;
                return;
            }
            this.h.f = this.f1274b.L[0].d();
            fVar = this.i;
            cVar = this.f1274b.L[1];
        }
        fVar.f = -cVar.d();
    }

    @Override // b.g.b.h.l.o
    public void e() {
        f fVar = this.h;
        if (fVar.j) {
            this.f1274b.U = fVar.g;
        }
    }

    @Override // b.g.b.h.l.o
    public void f() {
        this.f1275c = null;
        this.h.b();
        this.i.b();
        this.f1277e.b();
        this.g = false;
    }

    @Override // b.g.b.h.l.o
    public boolean k() {
        return this.f1276d != b.g.b.h.d.a.MATCH_CONSTRAINT || this.f1274b.l == 0;
    }

    public final void m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6 && i7 <= i7) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else {
            if (i6 > i6 || i9 > i7) {
                return;
            }
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    public void n() {
        this.g = false;
        this.h.b();
        this.h.j = false;
        this.i.b();
        this.i.j = false;
        this.f1277e.j = false;
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("HorizontalRun ");
        sbJ.append(this.f1274b.d0);
        return sbJ.toString();
    }
}
