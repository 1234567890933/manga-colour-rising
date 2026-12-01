package b.g.b.h.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class o implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b.g.b.h.d f1274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f1275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b.g.b.h.d.a f1276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f1277e = new g(this);
    public int f = 0;
    public boolean g = false;
    public f h = new f(this);
    public f i = new f(this);
    public a j = a.NONE;

    public enum a {
        NONE,
        START,
        END,
        CENTER
    }

    public o(b.g.b.h.d dVar) {
        this.f1274b = dVar;
    }

    @Override // b.g.b.h.l.d
    public void a(d dVar) {
    }

    public final void b(f fVar, f fVar2, int i) {
        fVar.l.add(fVar2);
        fVar.f = i;
        fVar2.k.add(fVar);
    }

    public final void c(f fVar, f fVar2, int i, g gVar) {
        fVar.l.add(fVar2);
        fVar.l.add(this.f1277e);
        fVar.h = i;
        fVar.i = gVar;
        fVar2.k.add(fVar);
        gVar.k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i, int i2) {
        int iMax;
        if (i2 == 0) {
            b.g.b.h.d dVar = this.f1274b;
            int i3 = dVar.p;
            iMax = Math.max(dVar.o, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax == i) {
                return i;
            }
        } else {
            b.g.b.h.d dVar2 = this.f1274b;
            int i4 = dVar2.s;
            iMax = Math.max(dVar2.r, i);
            if (i4 > 0) {
                iMax = Math.min(i4, i);
            }
            if (iMax == i) {
                return i;
            }
        }
        return iMax;
    }

    public final f h(b.g.b.h.c cVar) {
        o oVar;
        o oVar2;
        b.g.b.h.c cVar2 = cVar.f;
        if (cVar2 == null) {
            return null;
        }
        b.g.b.h.d dVar = cVar2.f1226d;
        int iOrdinal = cVar2.f1227e.ordinal();
        if (iOrdinal == 1) {
            oVar = dVar.f1235d;
        } else {
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    oVar2 = dVar.f1235d;
                } else {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            return null;
                        }
                        return dVar.f1236e.k;
                    }
                    oVar2 = dVar.f1236e;
                }
                return oVar2.i;
            }
            oVar = dVar.f1236e;
        }
        return oVar.h;
    }

    public final f i(b.g.b.h.c cVar, int i) {
        b.g.b.h.c cVar2 = cVar.f;
        if (cVar2 == null) {
            return null;
        }
        b.g.b.h.d dVar = cVar2.f1226d;
        o oVar = i == 0 ? dVar.f1235d : dVar.f1236e;
        int iOrdinal = cVar2.f1227e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            return oVar.h;
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            return oVar.i;
        }
        return null;
    }

    public long j() {
        g gVar = this.f1277e;
        if (gVar.j) {
            return gVar.g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code duplicated, block: B:29:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    public void l(b.g.b.h.c cVar, b.g.b.h.c cVar2, int i) {
        int i2;
        int iG;
        g gVar;
        float f;
        f fVarH = h(cVar);
        f fVarH2 = h(cVar2);
        if (fVarH.j && fVarH2.j) {
            int iD = cVar.d() + fVarH.g;
            int iD2 = fVarH2.g - cVar2.d();
            int i3 = iD2 - iD;
            g gVar2 = this.f1277e;
            if (!gVar2.j) {
                b.g.b.h.d.a aVar = this.f1276d;
                b.g.b.h.d.a aVar2 = b.g.b.h.d.a.MATCH_CONSTRAINT;
                if (aVar == aVar2) {
                    int i4 = this.f1273a;
                    if (i4 != 0) {
                        if (i4 == 1) {
                            int iG2 = g(gVar2.m, i);
                            g gVar3 = this.f1277e;
                            iG = Math.min(iG2, i3);
                            gVar2 = gVar3;
                        } else if (i4 == 2) {
                            b.g.b.h.d dVar = this.f1274b;
                            b.g.b.h.d dVar2 = dVar.P;
                            if (dVar2 != null) {
                                g gVar4 = (i == 0 ? dVar2.f1235d : dVar2.f1236e).f1277e;
                                if (gVar4.j) {
                                    i2 = (int) ((gVar4.g * (i == 0 ? dVar.q : dVar.t)) + 0.5f);
                                }
                            }
                        } else if (i4 == 3) {
                            b.g.b.h.d dVar3 = this.f1274b;
                            o oVar = dVar3.f1235d;
                            if (oVar.f1276d == aVar2 && oVar.f1273a == 3) {
                                m mVar = dVar3.f1236e;
                                if (mVar.f1276d != aVar2 || mVar.f1273a != 3) {
                                    if (i == 0) {
                                        oVar = dVar3.f1236e;
                                    }
                                    gVar = oVar.f1277e;
                                    if (gVar.j) {
                                        f = dVar3.S;
                                        if (i == 1) {
                                            iG = (int) ((gVar.g / f) + 0.5f);
                                        } else {
                                            iG = (int) ((f * gVar.g) + 0.5f);
                                        }
                                    }
                                }
                            } else {
                                if (i == 0) {
                                    oVar = dVar3.f1236e;
                                }
                                gVar = oVar.f1277e;
                                if (gVar.j) {
                                    f = dVar3.S;
                                    if (i == 1) {
                                        iG = (int) ((gVar.g / f) + 0.5f);
                                    } else {
                                        iG = (int) ((f * gVar.g) + 0.5f);
                                    }
                                }
                            }
                        }
                        gVar2.c(iG);
                    } else {
                        i2 = i3;
                    }
                    iG = g(i2, i);
                    gVar2.c(iG);
                }
            }
            g gVar5 = this.f1277e;
            if (gVar5.j) {
                int i5 = gVar5.g;
                if (i5 == i3) {
                    this.h.c(iD);
                    this.i.c(iD2);
                    return;
                }
                float f2 = i == 0 ? this.f1274b.Z : this.f1274b.a0;
                if (fVarH == fVarH2) {
                    iD = fVarH.g;
                    iD2 = fVarH2.g;
                    f2 = 0.5f;
                }
                this.h.c((int) ((((iD2 - iD) - i5) * f2) + iD + 0.5f));
                this.i.c(this.h.g + this.f1277e.g);
            }
        }
    }
}
