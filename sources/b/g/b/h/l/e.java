package b.g.b.h.l;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b.g.b.h.e f1250a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b.g.b.h.e f1253d;
    public b.InterfaceC0020b f;
    public b.a g;
    public ArrayList<l> h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1251b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1252c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<o> f1254e = new ArrayList<>();

    public e(b.g.b.h.e eVar) {
        new ArrayList();
        this.f = null;
        this.g = new b.a();
        this.h = new ArrayList<>();
        this.f1250a = eVar;
        this.f1253d = eVar;
    }

    public final void a(f fVar, int i, int i2, f fVar2, ArrayList<l> arrayList, l lVar) {
        o oVar = fVar.f1258d;
        if (oVar.f1275c == null) {
            b.g.b.h.e eVar = this.f1250a;
            if (oVar == eVar.f1235d || oVar == eVar.f1236e) {
                return;
            }
            if (lVar == null) {
                lVar = new l(oVar, i2);
                arrayList.add(lVar);
            }
            oVar.f1275c = lVar;
            lVar.f1267b.add(oVar);
            for (d dVar : oVar.h.k) {
                if (dVar instanceof f) {
                    a((f) dVar, i, 0, fVar2, arrayList, lVar);
                }
            }
            for (d dVar2 : oVar.i.k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i, 1, fVar2, arrayList, lVar);
                }
            }
            if (i == 1 && (oVar instanceof m)) {
                for (d dVar3 : ((m) oVar).k.k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i, 2, fVar2, arrayList, lVar);
                    }
                }
            }
            Iterator<f> it = oVar.h.l.iterator();
            while (it.hasNext()) {
                a(it.next(), i, 0, fVar2, arrayList, lVar);
            }
            Iterator<f> it2 = oVar.i.l.iterator();
            while (it2.hasNext()) {
                a(it2.next(), i, 1, fVar2, arrayList, lVar);
            }
            if (i == 1 && (oVar instanceof m)) {
                Iterator<f> it3 = ((m) oVar).k.l.iterator();
                while (it3.hasNext()) {
                    a(it3.next(), i, 2, fVar2, arrayList, lVar);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    public final boolean b(b.g.b.h.e eVar) {
        b.g.b.h.d.a aVar;
        int iR;
        int iL;
        b.g.b.h.d.a aVar2;
        int iR2;
        int iL2;
        b.g.b.h.d.a aVar3;
        int iL3;
        g gVar;
        int iL4;
        int iR3;
        b.g.b.h.d.a aVar4;
        b.g.b.h.d.a aVar5 = b.g.b.h.d.a.MATCH_CONSTRAINT;
        b.g.b.h.d.a aVar6 = b.g.b.h.d.a.WRAP_CONTENT;
        b.g.b.h.d.a aVar7 = b.g.b.h.d.a.FIXED;
        for (b.g.b.h.d dVar : eVar.l0) {
            b.g.b.h.d.a[] aVarArr = dVar.O;
            b.g.b.h.d.a aVar8 = aVarArr[0];
            b.g.b.h.d.a aVar9 = aVarArr[1];
            if (dVar.c0 != 8) {
                float f = dVar.q;
                if (f < 1.0f && aVar8 == aVar5) {
                    dVar.l = 2;
                }
                float f2 = dVar.t;
                if (f2 < 1.0f && aVar9 == aVar5) {
                    dVar.m = 2;
                }
                if (dVar.S > 0.0f) {
                    if (aVar8 == aVar5 && (aVar9 == aVar6 || aVar9 == aVar7)) {
                        dVar.l = 3;
                    } else if (aVar9 == aVar5 && (aVar8 == aVar6 || aVar8 == aVar7)) {
                        dVar.m = 3;
                    } else if (aVar8 == aVar5 && aVar9 == aVar5) {
                        if (dVar.l == 0) {
                            dVar.l = 3;
                        }
                        if (dVar.m == 0) {
                            dVar.m = 3;
                        }
                    }
                }
                if (aVar8 == aVar5 && dVar.l == 1 && (dVar.D.f == null || dVar.F.f == null)) {
                    aVar8 = aVar6;
                }
                b.g.b.h.d.a aVar10 = (aVar9 == aVar5 && dVar.m == 1 && (dVar.E.f == null || dVar.G.f == null)) ? aVar6 : aVar9;
                k kVar = dVar.f1235d;
                kVar.f1276d = aVar8;
                int i = dVar.l;
                kVar.f1273a = i;
                m mVar = dVar.f1236e;
                mVar.f1276d = aVar10;
                int i2 = dVar.m;
                mVar.f1273a = i2;
                b.g.b.h.d.a aVar11 = b.g.b.h.d.a.MATCH_PARENT;
                if ((aVar8 == aVar11 || aVar8 == aVar7 || aVar8 == aVar6) && (aVar10 == aVar11 || aVar10 == aVar7 || aVar10 == aVar6)) {
                    int iR4 = dVar.r();
                    if (aVar8 == aVar11) {
                        iR = (eVar.r() - dVar.D.g) - dVar.F.g;
                        aVar = aVar7;
                    } else {
                        aVar = aVar8;
                        iR = iR4;
                    }
                    int iL5 = dVar.l();
                    if (aVar10 == aVar11) {
                        iL = (eVar.l() - dVar.E.g) - dVar.G.g;
                        aVar2 = aVar7;
                    } else {
                        iL = iL5;
                        aVar2 = aVar10;
                    }
                    f(dVar, aVar, iR, aVar2, iL);
                    dVar.f1235d.f1277e.c(dVar.r());
                    dVar.f1236e.f1277e.c(dVar.l());
                    dVar.f1232a = true;
                } else {
                    if (aVar8 == aVar5 && (aVar10 == aVar6 || aVar10 == aVar7)) {
                        if (i == 3) {
                            if (aVar10 == aVar6) {
                                f(dVar, aVar6, 0, aVar6, 0);
                            }
                            iL4 = dVar.l();
                            iR3 = (int) ((iL4 * dVar.S) + 0.5f);
                            aVar4 = aVar7;
                        } else {
                            if (i == 1) {
                                f(dVar, aVar6, 0, aVar10, 0);
                                gVar = dVar.f1235d.f1277e;
                                iL3 = dVar.r();
                            } else if (i == 2) {
                                b.g.b.h.d.a[] aVarArr2 = eVar.O;
                                if (aVarArr2[0] == aVar7 || aVarArr2[0] == aVar11) {
                                    iR3 = (int) ((f * eVar.r()) + 0.5f);
                                    iL4 = dVar.l();
                                    aVar4 = aVar10;
                                }
                            } else {
                                b.g.b.h.c[] cVarArr = dVar.L;
                                if (cVarArr[0].f == null || cVarArr[1].f == null) {
                                }
                                iR2 = 0;
                                iL2 = 0;
                                aVar8 = aVar6;
                                aVar3 = aVar10;
                                f(dVar, aVar8, iR2, aVar3, iL2);
                                dVar.f1235d.f1277e.c(dVar.r());
                                dVar.f1236e.f1277e.c(dVar.l());
                                dVar.f1232a = true;
                            }
                            gVar.m = iL3;
                        }
                        f(dVar, aVar7, iR3, aVar4, iL4);
                        dVar.f1235d.f1277e.c(dVar.r());
                        dVar.f1236e.f1277e.c(dVar.l());
                    }
                    if (aVar10 == aVar5 && (aVar8 == aVar6 || aVar8 == aVar7)) {
                        if (i2 == 3) {
                            if (aVar8 == aVar6) {
                                f(dVar, aVar6, 0, aVar6, 0);
                            }
                            int iR5 = dVar.r();
                            float f3 = dVar.S;
                            if (dVar.T == -1) {
                                f3 = 1.0f / f3;
                            }
                            f(dVar, aVar7, iR5, aVar7, (int) ((iR5 * f3) + 0.5f));
                            dVar.f1235d.f1277e.c(dVar.r());
                            dVar.f1236e.f1277e.c(dVar.l());
                            dVar.f1232a = true;
                        } else {
                            if (i2 == 1) {
                                f(dVar, aVar8, 0, aVar6, 0);
                            } else if (i2 == 2) {
                                b.g.b.h.d.a[] aVarArr3 = eVar.O;
                                if (aVarArr3[1] == aVar7 || aVarArr3[1] == aVar11) {
                                    iR2 = dVar.r();
                                    iL2 = (int) ((f2 * eVar.l()) + 0.5f);
                                    aVar3 = aVar7;
                                    f(dVar, aVar8, iR2, aVar3, iL2);
                                    dVar.f1235d.f1277e.c(dVar.r());
                                    dVar.f1236e.f1277e.c(dVar.l());
                                    dVar.f1232a = true;
                                }
                            } else {
                                b.g.b.h.c[] cVarArr2 = dVar.L;
                                if (cVarArr2[2].f == null || cVarArr2[3].f == null) {
                                    iR2 = 0;
                                    iL2 = 0;
                                    aVar8 = aVar6;
                                    aVar3 = aVar10;
                                    f(dVar, aVar8, iR2, aVar3, iL2);
                                    dVar.f1235d.f1277e.c(dVar.r());
                                    dVar.f1236e.f1277e.c(dVar.l());
                                    dVar.f1232a = true;
                                }
                            }
                            gVar = dVar.f1236e.f1277e;
                            iL3 = dVar.l();
                            gVar.m = iL3;
                        }
                    }
                    if (aVar8 == aVar5 && aVar10 == aVar5) {
                        if (i == 1 || i2 == 1) {
                            f(dVar, aVar6, 0, aVar6, 0);
                            dVar.f1235d.f1277e.m = dVar.r();
                            gVar = dVar.f1236e.f1277e;
                            iL3 = dVar.l();
                            gVar.m = iL3;
                        } else if (i2 == 2 && i == 2) {
                            b.g.b.h.d.a[] aVarArr4 = eVar.O;
                            if (aVarArr4[0] == aVar7 || aVarArr4[0] == aVar7) {
                                if (aVarArr4[1] == aVar7 || aVarArr4[1] == aVar7) {
                                    f(dVar, aVar7, (int) ((f * eVar.r()) + 0.5f), aVar7, (int) ((f2 * eVar.l()) + 0.5f));
                                    dVar.f1235d.f1277e.c(dVar.r());
                                    dVar.f1236e.f1277e.c(dVar.l());
                                    dVar.f1232a = true;
                                }
                            }
                        }
                    }
                }
            }
            dVar.f1232a = true;
        }
        return false;
    }

    public void c() {
        o iVar;
        ArrayList<o> arrayList = this.f1254e;
        arrayList.clear();
        this.f1253d.f1235d.f();
        this.f1253d.f1236e.f();
        arrayList.add(this.f1253d.f1235d);
        arrayList.add(this.f1253d.f1236e);
        HashSet hashSet = null;
        for (b.g.b.h.d dVar : this.f1253d.l0) {
            if (dVar instanceof b.g.b.h.f) {
                iVar = new i(dVar);
            } else {
                if (dVar.w()) {
                    if (dVar.f1233b == null) {
                        dVar.f1233b = new c(dVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f1233b);
                } else {
                    arrayList.add(dVar.f1235d);
                }
                if (dVar.x()) {
                    if (dVar.f1234c == null) {
                        dVar.f1234c = new c(dVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f1234c);
                } else {
                    arrayList.add(dVar.f1236e);
                }
                if (dVar instanceof b.g.b.h.h) {
                    iVar = new j(dVar);
                }
            }
            arrayList.add(iVar);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<o> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        for (o oVar : arrayList) {
            if (oVar.f1274b != this.f1253d) {
                oVar.d();
            }
        }
        this.h.clear();
        l.f1265c = 0;
        e(this.f1250a.f1235d, 0, this.h);
        e(this.f1250a.f1236e, 1, this.h);
        this.f1251b = false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:50:0x0103  */
    public final int d(b.g.b.h.e eVar, int i) {
        o oVar;
        o oVar2;
        boolean zContains;
        boolean zContains2;
        long j;
        o oVar3;
        long j2;
        long jB;
        float f;
        long j3;
        e eVar2 = this;
        int size = eVar2.h.size();
        long jMax = 0;
        int i2 = 0;
        long j4 = 0;
        while (i2 < size) {
            l lVar = eVar2.h.get(i2);
            o oVar4 = lVar.f1266a;
            if (oVar4 instanceof c) {
                if (((c) oVar4).f == i) {
                    if (i == 0) {
                        oVar = eVar.f1235d;
                    } else {
                        oVar = eVar.f1236e;
                    }
                    f fVar = oVar.h;
                    if (i == 0) {
                        oVar2 = eVar.f1235d;
                    } else {
                        oVar2 = eVar.f1236e;
                    }
                    f fVar2 = oVar2.i;
                    zContains = oVar4.h.l.contains(fVar);
                    zContains2 = lVar.f1266a.i.l.contains(fVar2);
                    j = lVar.f1266a.j();
                    if (zContains || !zContains2) {
                        oVar3 = lVar.f1266a;
                        if (zContains) {
                            f fVar3 = oVar3.h;
                            jB = lVar.b(fVar3, fVar3.f);
                            j2 = ((long) lVar.f1266a.h.f) + j;
                        } else if (zContains2) {
                            f fVar4 = oVar3.i;
                            long jA = lVar.a(fVar4, fVar4.f);
                            j2 = ((long) (-lVar.f1266a.i.f)) + j;
                            jB = -jA;
                        } else {
                            j4 = (oVar3.j() + ((long) oVar3.h.f)) - ((long) lVar.f1266a.i.f);
                        }
                        j4 = Math.max(jB, j2);
                    } else {
                        long jB2 = lVar.b(lVar.f1266a.h, j4);
                        long jA2 = lVar.a(lVar.f1266a.i, j4);
                        long j5 = jB2 - j;
                        o oVar5 = lVar.f1266a;
                        int i3 = oVar5.i.f;
                        if (j5 >= (-i3)) {
                            j5 += (long) i3;
                        }
                        long j6 = (-jA2) - j;
                        long j7 = oVar5.h.f;
                        long j8 = j6 - j7;
                        if (j8 >= j7) {
                            j8 -= j7;
                        }
                        b.g.b.h.d dVar = oVar5.f1274b;
                        Objects.requireNonNull(dVar);
                        if (i == 0) {
                            f = dVar.Z;
                        } else {
                            f = i == 1 ? dVar.a0 : -1.0f;
                        }
                        if (f > 0.0f) {
                            j3 = (long) ((j5 / (1.0f - f)) + (j8 / f));
                        } else {
                            j3 = 0;
                        }
                        float f2 = j3;
                        long jA3 = ((long) ((f2 * f) + 0.5f)) + j + ((long) c.a.a.a.a.a(1.0f, f, f2, 0.5f));
                        o oVar6 = lVar.f1266a;
                        j4 = (((long) oVar6.h.f) + jA3) - ((long) oVar6.i.f);
                    }
                }
            } else if (i == 0) {
                if (oVar4 instanceof k) {
                    if (i == 0) {
                        oVar = eVar.f1235d;
                    } else {
                        oVar = eVar.f1236e;
                    }
                    f fVar5 = oVar.h;
                    if (i == 0) {
                        oVar2 = eVar.f1235d;
                    } else {
                        oVar2 = eVar.f1236e;
                    }
                    f fVar6 = oVar2.i;
                    zContains = oVar4.h.l.contains(fVar5);
                    zContains2 = lVar.f1266a.i.l.contains(fVar6);
                    j = lVar.f1266a.j();
                    if (zContains) {
                        oVar3 = lVar.f1266a;
                        if (zContains) {
                            f fVar7 = oVar3.h;
                            jB = lVar.b(fVar7, fVar7.f);
                            j2 = ((long) lVar.f1266a.h.f) + j;
                        } else if (zContains2) {
                            f fVar8 = oVar3.i;
                            long jA4 = lVar.a(fVar8, fVar8.f);
                            j2 = ((long) (-lVar.f1266a.i.f)) + j;
                            jB = -jA4;
                        } else {
                            j4 = (oVar3.j() + ((long) oVar3.h.f)) - ((long) lVar.f1266a.i.f);
                        }
                        j4 = Math.max(jB, j2);
                    } else {
                        oVar3 = lVar.f1266a;
                        if (zContains) {
                            f fVar9 = oVar3.h;
                            jB = lVar.b(fVar9, fVar9.f);
                            j2 = ((long) lVar.f1266a.h.f) + j;
                        } else if (zContains2) {
                            f fVar10 = oVar3.i;
                            long jA5 = lVar.a(fVar10, fVar10.f);
                            j2 = ((long) (-lVar.f1266a.i.f)) + j;
                            jB = -jA5;
                        } else {
                            j4 = (oVar3.j() + ((long) oVar3.h.f)) - ((long) lVar.f1266a.i.f);
                        }
                        j4 = Math.max(jB, j2);
                    }
                }
            } else if (oVar4 instanceof m) {
                if (i == 0) {
                    oVar = eVar.f1235d;
                } else {
                    oVar = eVar.f1236e;
                }
                f fVar11 = oVar.h;
                if (i == 0) {
                    oVar2 = eVar.f1235d;
                } else {
                    oVar2 = eVar.f1236e;
                }
                f fVar12 = oVar2.i;
                zContains = oVar4.h.l.contains(fVar11);
                zContains2 = lVar.f1266a.i.l.contains(fVar12);
                j = lVar.f1266a.j();
                if (zContains) {
                    oVar3 = lVar.f1266a;
                    if (zContains) {
                        f fVar13 = oVar3.h;
                        jB = lVar.b(fVar13, fVar13.f);
                        j2 = ((long) lVar.f1266a.h.f) + j;
                    } else if (zContains2) {
                        f fVar14 = oVar3.i;
                        long jA6 = lVar.a(fVar14, fVar14.f);
                        j2 = ((long) (-lVar.f1266a.i.f)) + j;
                        jB = -jA6;
                    } else {
                        j4 = (oVar3.j() + ((long) oVar3.h.f)) - ((long) lVar.f1266a.i.f);
                    }
                    j4 = Math.max(jB, j2);
                } else {
                    oVar3 = lVar.f1266a;
                    if (zContains) {
                        f fVar15 = oVar3.h;
                        jB = lVar.b(fVar15, fVar15.f);
                        j2 = ((long) lVar.f1266a.h.f) + j;
                    } else if (zContains2) {
                        f fVar16 = oVar3.i;
                        long jA7 = lVar.a(fVar16, fVar16.f);
                        j2 = ((long) (-lVar.f1266a.i.f)) + j;
                        jB = -jA7;
                    } else {
                        j4 = (oVar3.j() + ((long) oVar3.h.f)) - ((long) lVar.f1266a.i.f);
                    }
                    j4 = Math.max(jB, j2);
                }
            }
            jMax = Math.max(jMax, j4);
            i2++;
            j4 = 0;
            eVar2 = this;
        }
        return (int) jMax;
    }

    public final void e(o oVar, int i, ArrayList<l> arrayList) {
        for (d dVar : oVar.h.k) {
            if (dVar instanceof f) {
                a((f) dVar, i, 0, oVar.i, arrayList, null);
            } else if (dVar instanceof o) {
                a(((o) dVar).h, i, 0, oVar.i, arrayList, null);
            }
        }
        for (d dVar2 : oVar.i.k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i, 1, oVar.h, arrayList, null);
            } else if (dVar2 instanceof o) {
                a(((o) dVar2).i, i, 1, oVar.h, arrayList, null);
            }
        }
        if (i == 1) {
            for (d dVar3 : ((m) oVar).k.k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i, 2, null, arrayList, null);
                }
            }
        }
    }

    public final void f(b.g.b.h.d dVar, b.g.b.h.d.a aVar, int i, b.g.b.h.d.a aVar2, int i2) {
        b.a aVar3 = this.g;
        aVar3.f1245a = aVar;
        aVar3.f1246b = aVar2;
        aVar3.f1247c = i;
        aVar3.f1248d = i2;
        ((ConstraintLayout.b) this.f).b(dVar, aVar3);
        dVar.M(this.g.f1249e);
        dVar.H(this.g.f);
        b.a aVar4 = this.g;
        dVar.y = aVar4.h;
        dVar.E(aVar4.g);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0073 A[PHI: r0 r1
      0x0073: PHI (r0v13 b.g.b.h.l.g) = (r0v11 b.g.b.h.l.g), (r0v16 b.g.b.h.l.g) binds: [B:33:0x0091, B:27:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x0073: PHI (r1v6 int) = (r1v4 int), (r1v8 int) binds: [B:33:0x0091, B:27:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0076 A[PHI: r0 r1
      0x0076: PHI (r0v12 b.g.b.h.l.g) = (r0v11 b.g.b.h.l.g), (r0v16 b.g.b.h.l.g) binds: [B:33:0x0091, B:27:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x0076: PHI (r1v5 int) = (r1v4 int), (r1v8 int) binds: [B:33:0x0091, B:27:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    public void g() {
        g gVar;
        int iR;
        g gVar2;
        b.g.b.h.d.a aVar = b.g.b.h.d.a.FIXED;
        b.g.b.h.d.a aVar2 = b.g.b.h.d.a.MATCH_CONSTRAINT;
        for (b.g.b.h.d dVar : this.f1250a.l0) {
            if (!dVar.f1232a) {
                b.g.b.h.d.a[] aVarArr = dVar.O;
                boolean z = false;
                b.g.b.h.d.a aVar3 = aVarArr[0];
                b.g.b.h.d.a aVar4 = aVarArr[1];
                int i = dVar.l;
                int i2 = dVar.m;
                b.g.b.h.d.a aVar5 = b.g.b.h.d.a.WRAP_CONTENT;
                boolean z2 = aVar3 == aVar5 || (aVar3 == aVar2 && i == 1);
                if (aVar4 == aVar5 || (aVar4 == aVar2 && i2 == 1)) {
                    z = true;
                }
                g gVar3 = dVar.f1235d.f1277e;
                boolean z3 = gVar3.j;
                g gVar4 = dVar.f1236e.f1277e;
                boolean z4 = gVar4.j;
                if (z3 && z4) {
                    f(dVar, aVar, gVar3.g, aVar, gVar4.g);
                } else {
                    if (z3 && z) {
                        f(dVar, aVar, gVar3.g, aVar5, gVar4.g);
                        gVar = dVar.f1236e.f1277e;
                        iR = dVar.l();
                        if (aVar4 == aVar2) {
                            gVar.m = iR;
                        } else {
                            gVar.c(iR);
                        }
                    } else if (z4 && z2) {
                        f(dVar, aVar5, gVar3.g, aVar, gVar4.g);
                        gVar = dVar.f1235d.f1277e;
                        iR = dVar.r();
                        if (aVar3 == aVar2) {
                            gVar.m = iR;
                        } else {
                            gVar.c(iR);
                        }
                    }
                    if (!dVar.f1232a && (gVar2 = dVar.f1236e.l) != null) {
                        gVar2.c(dVar.W);
                    }
                }
                dVar.f1232a = true;
                if (!dVar.f1232a) {
                }
            }
        }
    }
}
