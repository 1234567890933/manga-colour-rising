package b.g.b.h.l;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b.a f1264a = new b.a();

    public static boolean a(b.g.b.h.d dVar) {
        b.g.b.h.d.a aVar = b.g.b.h.d.a.MATCH_CONSTRAINT;
        b.g.b.h.d.a aVar2 = b.g.b.h.d.a.WRAP_CONTENT;
        b.g.b.h.d.a aVar3 = b.g.b.h.d.a.FIXED;
        b.g.b.h.d.a aVarM = dVar.m();
        b.g.b.h.d.a aVarQ = dVar.q();
        b.g.b.h.d dVar2 = dVar.P;
        b.g.b.h.e eVar = dVar2 != null ? (b.g.b.h.e) dVar2 : null;
        if (eVar != null) {
            eVar.m();
        }
        if (eVar != null) {
            eVar.q();
        }
        boolean z = aVarM == aVar3 || aVarM == aVar2 || (aVarM == aVar && dVar.l == 0 && dVar.S == 0.0f && dVar.u(0)) || dVar.z();
        boolean z2 = aVarQ == aVar3 || aVarQ == aVar2 || (aVarQ == aVar && dVar.m == 0 && dVar.S == 0.0f && dVar.u(1)) || dVar.A();
        if (dVar.S <= 0.0f || !(z || z2)) {
            return z && z2;
        }
        return true;
    }

    public static void b(b.g.b.h.d dVar, b.InterfaceC0020b interfaceC0020b, boolean z) {
        HashSet<b.g.b.h.c> hashSet;
        b.g.b.h.c cVar;
        b.g.b.h.c cVar2;
        b.g.b.h.c cVar3;
        b.g.b.h.c cVar4;
        b.g.b.h.c cVar5;
        b.g.b.h.d.a aVar = b.g.b.h.d.a.MATCH_CONSTRAINT;
        if (!(dVar instanceof b.g.b.h.e) && dVar.y() && a(dVar)) {
            b.g.b.h.e.X(dVar, interfaceC0020b, new b.a(), 0);
        }
        b.g.b.h.c cVarI = dVar.i(b.g.b.h.c.a.LEFT);
        b.g.b.h.c cVarI2 = dVar.i(b.g.b.h.c.a.RIGHT);
        int iC = cVarI.c();
        int iC2 = cVarI2.c();
        HashSet<b.g.b.h.c> hashSet2 = cVarI.f1223a;
        if (hashSet2 != null && cVarI.f1225c) {
            Iterator<b.g.b.h.c> it = hashSet2.iterator();
            while (it.hasNext()) {
                b.g.b.h.c next = it.next();
                b.g.b.h.d dVar2 = next.f1226d;
                boolean zA = a(dVar2);
                if (dVar2.y() && zA) {
                    b.g.b.h.e.X(dVar2, interfaceC0020b, new b.a(), 0);
                }
                if (dVar2.m() != aVar || zA) {
                    if (!dVar2.y()) {
                        b.g.b.h.c cVar6 = dVar2.D;
                        if (next == cVar6 && dVar2.F.f == null) {
                            int iD = cVar6.d() + iC;
                            dVar2.F(iD, dVar2.r() + iD);
                        } else {
                            b.g.b.h.c cVar7 = dVar2.F;
                            if (next == cVar7 && cVar6.f == null) {
                                int iD2 = iC - cVar7.d();
                                dVar2.F(iD2 - dVar2.r(), iD2);
                            } else if (next == cVar6 && (cVar3 = cVar7.f) != null && cVar3.f1225c && !dVar2.w()) {
                                c(interfaceC0020b, dVar2, z);
                            }
                        }
                        b(dVar2, interfaceC0020b, z);
                    }
                } else if (dVar2.m() == aVar && dVar2.p >= 0 && dVar2.o >= 0 && (dVar2.c0 == 8 || (dVar2.l == 0 && dVar2.S == 0.0f))) {
                    if (!dVar2.w() && !dVar2.A) {
                        b.g.b.h.c cVar8 = dVar2.D;
                        if (((next == cVar8 && (cVar5 = dVar2.F.f) != null && cVar5.f1225c) || (next == dVar2.F && (cVar4 = cVar8.f) != null && cVar4.f1225c)) && !dVar2.w()) {
                            d(dVar, interfaceC0020b, dVar2, z);
                        }
                    }
                }
            }
        }
        if ((dVar instanceof b.g.b.h.f) || (hashSet = cVarI2.f1223a) == null || !cVarI2.f1225c) {
            return;
        }
        Iterator<b.g.b.h.c> it2 = hashSet.iterator();
        while (it2.hasNext()) {
            b.g.b.h.c next2 = it2.next();
            b.g.b.h.d dVar3 = next2.f1226d;
            boolean zA2 = a(dVar3);
            if (dVar3.y() && zA2) {
                b.g.b.h.e.X(dVar3, interfaceC0020b, new b.a(), 0);
            }
            b.g.b.h.c cVar9 = dVar3.D;
            boolean z2 = (next2 == cVar9 && (cVar2 = dVar3.F.f) != null && cVar2.f1225c) || (next2 == dVar3.F && (cVar = cVar9.f) != null && cVar.f1225c);
            if (dVar3.m() != aVar || zA2) {
                if (!dVar3.y()) {
                    b.g.b.h.c cVar10 = dVar3.D;
                    if (next2 == cVar10 && dVar3.F.f == null) {
                        int iD3 = cVar10.d() + iC2;
                        dVar3.F(iD3, dVar3.r() + iD3);
                    } else {
                        b.g.b.h.c cVar11 = dVar3.F;
                        if (next2 == cVar11 && cVar10.f == null) {
                            int iD4 = iC2 - cVar11.d();
                            dVar3.F(iD4 - dVar3.r(), iD4);
                        } else if (z2 && !dVar3.w()) {
                            c(interfaceC0020b, dVar3, z);
                        }
                    }
                    b(dVar3, interfaceC0020b, z);
                }
            } else if (dVar3.m() == aVar && dVar3.p >= 0 && dVar3.o >= 0 && (dVar3.c0 == 8 || (dVar3.l == 0 && dVar3.S == 0.0f))) {
                if (!dVar3.w() && !dVar3.A && z2 && !dVar3.w()) {
                    d(dVar, interfaceC0020b, dVar3, z);
                }
            }
        }
    }

    public static void c(b.InterfaceC0020b interfaceC0020b, b.g.b.h.d dVar, boolean z) {
        float f = dVar.Z;
        int iC = dVar.D.f.c();
        int iC2 = dVar.F.f.c();
        int iD = dVar.D.d() + iC;
        int iD2 = iC2 - dVar.F.d();
        if (iC == iC2) {
            f = 0.5f;
        } else {
            iC = iD;
            iC2 = iD2;
        }
        int iR = dVar.r();
        int i = (iC2 - iC) - iR;
        if (iC > iC2) {
            i = (iC - iC2) - iR;
        }
        int i2 = ((int) ((f * i) + 0.5f)) + iC;
        int i3 = i2 + iR;
        if (iC > iC2) {
            i3 = i2 - iR;
        }
        dVar.F(i2, i3);
        b(dVar, interfaceC0020b, z);
    }

    public static void d(b.g.b.h.d dVar, b.InterfaceC0020b interfaceC0020b, b.g.b.h.d dVar2, boolean z) {
        float f = dVar2.Z;
        int iD = dVar2.D.d() + dVar2.D.f.c();
        int iC = dVar2.F.f.c() - dVar2.F.d();
        if (iC >= iD) {
            int iR = dVar2.r();
            if (dVar2.c0 != 8) {
                int i = dVar2.l;
                if (i == 2) {
                    if (!(dVar instanceof b.g.b.h.e)) {
                        dVar = dVar.P;
                    }
                    iR = (int) (dVar2.Z * 0.5f * dVar.r());
                } else if (i == 0) {
                    iR = iC - iD;
                }
                iR = Math.max(dVar2.o, iR);
                int i2 = dVar2.p;
                if (i2 > 0) {
                    iR = Math.min(i2, iR);
                }
            }
            int i3 = iD + ((int) ((f * ((iC - iD) - iR)) + 0.5f));
            dVar2.F(i3, iR + i3);
            b(dVar2, interfaceC0020b, z);
        }
    }

    public static void e(b.InterfaceC0020b interfaceC0020b, b.g.b.h.d dVar) {
        float f = dVar.a0;
        int iC = dVar.E.f.c();
        int iC2 = dVar.G.f.c();
        int iD = dVar.E.d() + iC;
        int iD2 = iC2 - dVar.G.d();
        if (iC == iC2) {
            f = 0.5f;
        } else {
            iC = iD;
            iC2 = iD2;
        }
        int iL = dVar.l();
        int i = (iC2 - iC) - iL;
        if (iC > iC2) {
            i = (iC - iC2) - iL;
        }
        int i2 = (int) ((f * i) + 0.5f);
        int i3 = iC + i2;
        int i4 = i3 + iL;
        if (iC > iC2) {
            i3 = iC - i2;
            i4 = i3 - iL;
        }
        dVar.G(i3, i4);
        g(dVar, interfaceC0020b);
    }

    public static void f(b.g.b.h.d dVar, b.InterfaceC0020b interfaceC0020b, b.g.b.h.d dVar2) {
        float f = dVar2.a0;
        int iD = dVar2.E.d() + dVar2.E.f.c();
        int iC = dVar2.G.f.c() - dVar2.G.d();
        if (iC >= iD) {
            int iL = dVar2.l();
            if (dVar2.c0 != 8) {
                int i = dVar2.m;
                if (i == 2) {
                    if (!(dVar instanceof b.g.b.h.e)) {
                        dVar = dVar.P;
                    }
                    iL = (int) (f * 0.5f * dVar.l());
                } else if (i == 0) {
                    iL = iC - iD;
                }
                iL = Math.max(dVar2.r, iL);
                int i2 = dVar2.s;
                if (i2 > 0) {
                    iL = Math.min(i2, iL);
                }
            }
            int i3 = iD + ((int) ((f * ((iC - iD) - iL)) + 0.5f));
            dVar2.G(i3, iL + i3);
            g(dVar2, interfaceC0020b);
        }
    }

    public static void g(b.g.b.h.d dVar, b.InterfaceC0020b interfaceC0020b) {
        b.g.b.h.c cVar;
        b.g.b.h.c cVar2;
        b.g.b.h.c cVar3;
        b.g.b.h.c cVar4;
        b.g.b.h.c cVar5;
        b.g.b.h.d.a aVar = b.g.b.h.d.a.MATCH_CONSTRAINT;
        if (!(dVar instanceof b.g.b.h.e) && dVar.y() && a(dVar)) {
            b.g.b.h.e.X(dVar, interfaceC0020b, new b.a(), 0);
        }
        b.g.b.h.c cVarI = dVar.i(b.g.b.h.c.a.TOP);
        b.g.b.h.c cVarI2 = dVar.i(b.g.b.h.c.a.BOTTOM);
        int iC = cVarI.c();
        int iC2 = cVarI2.c();
        HashSet<b.g.b.h.c> hashSet = cVarI.f1223a;
        if (hashSet != null && cVarI.f1225c) {
            Iterator<b.g.b.h.c> it = hashSet.iterator();
            while (it.hasNext()) {
                b.g.b.h.c next = it.next();
                b.g.b.h.d dVar2 = next.f1226d;
                boolean zA = a(dVar2);
                if (dVar2.y() && zA) {
                    b.g.b.h.e.X(dVar2, interfaceC0020b, new b.a(), 0);
                }
                if (dVar2.q() != aVar || zA) {
                    if (!dVar2.y()) {
                        b.g.b.h.c cVar6 = dVar2.E;
                        if (next == cVar6 && dVar2.G.f == null) {
                            int iD = cVar6.d() + iC;
                            dVar2.G(iD, dVar2.l() + iD);
                        } else {
                            b.g.b.h.c cVar7 = dVar2.G;
                            if (next == cVar7 && cVar7.f == null) {
                                int iD2 = iC - cVar7.d();
                                dVar2.G(iD2 - dVar2.l(), iD2);
                            } else if (next == cVar6 && (cVar3 = cVar7.f) != null && cVar3.f1225c) {
                                e(interfaceC0020b, dVar2);
                            }
                        }
                        g(dVar2, interfaceC0020b);
                    }
                } else if (dVar2.q() == aVar && dVar2.s >= 0 && dVar2.r >= 0 && (dVar2.c0 == 8 || (dVar2.m == 0 && dVar2.S == 0.0f))) {
                    if (!dVar2.x() && !dVar2.A) {
                        b.g.b.h.c cVar8 = dVar2.E;
                        if (((next == cVar8 && (cVar5 = dVar2.G.f) != null && cVar5.f1225c) || (next == dVar2.G && (cVar4 = cVar8.f) != null && cVar4.f1225c)) && !dVar2.x()) {
                            f(dVar, interfaceC0020b, dVar2);
                        }
                    }
                }
            }
        }
        if (dVar instanceof b.g.b.h.f) {
            return;
        }
        HashSet<b.g.b.h.c> hashSet2 = cVarI2.f1223a;
        if (hashSet2 != null && cVarI2.f1225c) {
            Iterator<b.g.b.h.c> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                b.g.b.h.c next2 = it2.next();
                b.g.b.h.d dVar3 = next2.f1226d;
                boolean zA2 = a(dVar3);
                if (dVar3.y() && zA2) {
                    b.g.b.h.e.X(dVar3, interfaceC0020b, new b.a(), 0);
                }
                b.g.b.h.c cVar9 = dVar3.E;
                boolean z = (next2 == cVar9 && (cVar2 = dVar3.G.f) != null && cVar2.f1225c) || (next2 == dVar3.G && (cVar = cVar9.f) != null && cVar.f1225c);
                if (dVar3.q() != aVar || zA2) {
                    if (!dVar3.y()) {
                        b.g.b.h.c cVar10 = dVar3.E;
                        if (next2 == cVar10 && dVar3.G.f == null) {
                            int iD3 = cVar10.d() + iC2;
                            dVar3.G(iD3, dVar3.l() + iD3);
                        } else {
                            b.g.b.h.c cVar11 = dVar3.G;
                            if (next2 == cVar11 && cVar10.f == null) {
                                int iD4 = iC2 - cVar11.d();
                                dVar3.G(iD4 - dVar3.l(), iD4);
                            } else if (z && !dVar3.x()) {
                                e(interfaceC0020b, dVar3);
                            }
                        }
                        g(dVar3, interfaceC0020b);
                    }
                } else if (dVar3.q() == aVar && dVar3.s >= 0 && dVar3.r >= 0 && (dVar3.c0 == 8 || (dVar3.m == 0 && dVar3.S == 0.0f))) {
                    if (!dVar3.x() && !dVar3.A && z && !dVar3.x()) {
                        f(dVar, interfaceC0020b, dVar3);
                    }
                }
            }
        }
        b.g.b.h.c cVarI3 = dVar.i(b.g.b.h.c.a.BASELINE);
        if (cVarI3.f1223a == null || !cVarI3.f1225c) {
            return;
        }
        int iC3 = cVarI3.c();
        for (b.g.b.h.c cVar12 : cVarI3.f1223a) {
            b.g.b.h.d dVar4 = cVar12.f1226d;
            boolean zA3 = a(dVar4);
            if (dVar4.y() && zA3) {
                b.g.b.h.e.X(dVar4, interfaceC0020b, new b.a(), 0);
            }
            if (dVar4.q() != aVar || zA3) {
                if (!dVar4.y() && cVar12 == dVar4.H) {
                    if (dVar4.y) {
                        int i = iC3 - dVar4.W;
                        int i2 = dVar4.R + i;
                        dVar4.V = i;
                        dVar4.E.j(i);
                        dVar4.G.j(i2);
                        b.g.b.h.c cVar13 = dVar4.H;
                        cVar13.f1224b = iC3;
                        cVar13.f1225c = true;
                        dVar4.i = true;
                    }
                    g(dVar4, interfaceC0020b);
                }
            }
        }
    }
}
