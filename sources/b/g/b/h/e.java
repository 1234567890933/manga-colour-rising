package b.g.b.h;

import androidx.constraintlayout.widget.ConstraintLayout;
import b.g.b.h.l.n;
import b.g.b.h.l.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class e extends k {
    public int r0;
    public int s0;
    public b.g.b.h.l.b m0 = new b.g.b.h.l.b(this);
    public b.g.b.h.l.e n0 = new b.g.b.h.l.e(this);
    public b.g.b.h.l.b.InterfaceC0020b o0 = null;
    public boolean p0 = false;
    public b.g.b.d q0 = new b.g.b.d();
    public int t0 = 0;
    public int u0 = 0;
    public b[] v0 = new b[4];
    public b[] w0 = new b[4];
    public int x0 = 257;
    public boolean y0 = false;
    public boolean z0 = false;
    public WeakReference<c> A0 = null;
    public WeakReference<c> B0 = null;
    public WeakReference<c> C0 = null;
    public WeakReference<c> D0 = null;
    public b.g.b.h.l.b.a E0 = new b.g.b.h.l.b.a();

    public static boolean X(d dVar, b.g.b.h.l.b.InterfaceC0020b interfaceC0020b, b.g.b.h.l.b.a aVar, int i) {
        int i2;
        int i3;
        d.a aVar2 = d.a.WRAP_CONTENT;
        d.a aVar3 = d.a.FIXED;
        if (interfaceC0020b == null) {
            return false;
        }
        aVar.f1245a = dVar.m();
        aVar.f1246b = dVar.q();
        aVar.f1247c = dVar.r();
        aVar.f1248d = dVar.l();
        aVar.i = false;
        aVar.j = i;
        d.a aVar4 = aVar.f1245a;
        d.a aVar5 = d.a.MATCH_CONSTRAINT;
        boolean z = aVar4 == aVar5;
        boolean z2 = aVar.f1246b == aVar5;
        boolean z3 = z && dVar.S > 0.0f;
        boolean z4 = z2 && dVar.S > 0.0f;
        if (z && dVar.u(0) && dVar.l == 0 && !z3) {
            aVar.f1245a = aVar2;
            if (z2 && dVar.m == 0) {
                aVar.f1245a = aVar3;
            }
            z = false;
        }
        if (z2 && dVar.u(1) && dVar.m == 0 && !z4) {
            aVar.f1246b = aVar2;
            if (z && dVar.l == 0) {
                aVar.f1246b = aVar3;
            }
            z2 = false;
        }
        if (dVar.z()) {
            aVar.f1245a = aVar3;
            z = false;
        }
        if (dVar.A()) {
            aVar.f1246b = aVar3;
            z2 = false;
        }
        if (z3) {
            if (dVar.n[0] == 4) {
                aVar.f1245a = aVar3;
            } else if (!z2) {
                if (aVar.f1246b == aVar3) {
                    i3 = aVar.f1248d;
                } else {
                    aVar.f1245a = aVar2;
                    ((ConstraintLayout.b) interfaceC0020b).b(dVar, aVar);
                    i3 = aVar.f;
                }
                aVar.f1245a = aVar3;
                int i4 = dVar.T;
                aVar.f1247c = (int) ((i4 == 0 || i4 == -1) ? dVar.S * i3 : dVar.S / i3);
            }
        }
        if (z4) {
            if (dVar.n[1] == 4) {
                aVar.f1246b = aVar3;
            } else if (!z) {
                if (aVar.f1245a == aVar3) {
                    i2 = aVar.f1247c;
                } else {
                    aVar.f1246b = aVar2;
                    ((ConstraintLayout.b) interfaceC0020b).b(dVar, aVar);
                    i2 = aVar.f1249e;
                }
                aVar.f1246b = aVar3;
                int i5 = dVar.T;
                aVar.f1248d = (int) ((i5 == 0 || i5 == -1) ? i2 / dVar.S : i2 * dVar.S);
            }
        }
        ((ConstraintLayout.b) interfaceC0020b).b(dVar, aVar);
        dVar.M(aVar.f1249e);
        dVar.H(aVar.f);
        dVar.y = aVar.h;
        dVar.E(aVar.g);
        aVar.j = 0;
        return aVar.i;
    }

    @Override // b.g.b.h.k, b.g.b.h.d
    public void B() {
        this.q0.u();
        this.r0 = 0;
        this.s0 = 0;
        super.B();
    }

    @Override // b.g.b.h.d
    public void N(boolean z, boolean z2) {
        super.N(z, z2);
        int size = this.l0.size();
        for (int i = 0; i < size; i++) {
            this.l0.get(i).N(z, z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:325:0x059f  */
    /* JADX WARN: Code duplicated, block: B:340:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:358:0x0601  */
    /* JADX WARN: Code duplicated, block: B:363:0x0617  */
    /* JADX WARN: Code duplicated, block: B:376:0x0654  */
    /* JADX WARN: Code duplicated, block: B:387:0x0677  */
    /* JADX WARN: Code duplicated, block: B:390:0x0682  */
    /* JADX WARN: Code duplicated, block: B:392:0x068e  */
    /* JADX WARN: Code duplicated, block: B:396:0x069f  */
    /* JADX WARN: Code duplicated, block: B:399:0x06b4 A[Catch: Exception -> 0x078b, LOOP:11: B:398:0x06b2->B:399:0x06b4, LOOP_END, TryCatch #0 {Exception -> 0x078b, blocks: (B:397:0x06a2, B:399:0x06b4, B:400:0x06c6), top: B:494:0x06a2 }] */
    /* JADX WARN: Code duplicated, block: B:408:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:429:0x077b  */
    /* JADX WARN: Code duplicated, block: B:442:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:444:0x07c2 A[LOOP:12: B:443:0x07c0->B:444:0x07c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:445:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:447:0x07d8 A[LOOP:14: B:446:0x07d6->B:447:0x07d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:449:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:466:0x0850  */
    /* JADX WARN: Code duplicated, block: B:469:0x0861  */
    /* JADX WARN: Code duplicated, block: B:472:0x087c  */
    /* JADX WARN: Code duplicated, block: B:473:0x0888  */
    /* JADX WARN: Code duplicated, block: B:475:0x088b  */
    /* JADX WARN: Code duplicated, block: B:477:0x0892 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:480:0x089a  */
    /* JADX WARN: Code duplicated, block: B:483:0x08ac A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:487:0x08c0 A[PHI: r0 r19
      0x08c0: PHI (r0v18 ??) = (r0v17 ??), (r0v20 ??), (r0v20 ??), (r0v20 ??) binds: [B:474:0x0889, B:482:0x08aa, B:483:0x08ac, B:485:0x08b2] A[DONT_GENERATE, DONT_INLINE]
      0x08c0: PHI (r19v9 boolean) = (r19v8 boolean), (r19v10 boolean), (r19v10 boolean), (r19v10 boolean) binds: [B:474:0x0889, B:482:0x08aa, B:483:0x08ac, B:485:0x08b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:491:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:547:0x0693 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v93 */
    /* JADX WARN: Type inference failed for: r0v94 */
    /* JADX WARN: Type inference failed for: r0v95 */
    /* JADX WARN: Type inference failed for: r0v96 */
    /* JADX WARN: Type inference failed for: r0v97 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v52 */
    /* JADX WARN: Type inference failed for: r13v53 */
    /* JADX WARN: Type inference failed for: r13v54 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v16 */
    @Override // b.g.b.h.k
    public void P() {
        d.a aVar;
        int i;
        d.a aVar2;
        d.a aVar3;
        int i2;
        d.a aVar4;
        d.a aVar5;
        d.a aVar6;
        int iL;
        int iR;
        boolean z;
        boolean z2;
        b.g.b.d dVar;
        boolean z3;
        int i3;
        int i4;
        boolean zY;
        boolean z4;
        int i5;
        ?? r13;
        boolean z5;
        boolean z6;
        ?? r14;
        ?? r15;
        b.g.b.d dVar2;
        int i6;
        boolean z7;
        int iMax;
        boolean z8;
        int iMax2;
        ?? r3;
        ?? r0;
        ?? r16;
        boolean zY2;
        int size;
        int i7;
        int i8;
        WeakReference<c> weakReference;
        WeakReference<c> weakReference2;
        WeakReference<c> weakReference3;
        WeakReference<c> weakReference4;
        d dVar3;
        d.a aVar7;
        d.a aVar8;
        n nVar;
        n nVar2;
        boolean z9;
        int iC;
        int iC2;
        ArrayList arrayList;
        Object obj;
        Object obj2;
        int i9;
        int i10;
        d.a aVar9;
        boolean[] zArr = i.f1241a;
        d.a aVar10 = d.a.MATCH_CONSTRAINT;
        d.a aVar11 = d.a.WRAP_CONTENT;
        d.a aVar12 = d.a.FIXED;
        this.U = 0;
        this.V = 0;
        this.y0 = false;
        this.z0 = false;
        int size2 = this.l0.size();
        int iMax3 = Math.max(0, r());
        int iMax4 = Math.max(0, l());
        d.a[] aVarArr = this.O;
        d.a aVar13 = aVarArr[1];
        d.a aVar14 = aVarArr[0];
        if (i.b(this.x0, 1)) {
            b.g.b.h.l.b.InterfaceC0020b interfaceC0020b = this.o0;
            d.a aVarM = m();
            d.a aVarQ = q();
            C();
            ArrayList<d> arrayList2 = this.l0;
            int size3 = arrayList2.size();
            for (int i11 = 0; i11 < size3; i11++) {
                arrayList2.get(i11).C();
            }
            boolean z10 = this.p0;
            if (aVarM == aVar12) {
                F(0, r());
            } else {
                c cVar = this.D;
                cVar.f1224b = 0;
                cVar.f1225c = true;
                this.U = 0;
            }
            boolean z11 = false;
            int i12 = 0;
            boolean z12 = false;
            while (true) {
                i = iMax3;
                if (i12 >= size3) {
                    break;
                }
                d dVar4 = arrayList2.get(i12);
                d.a aVar15 = aVar13;
                if (dVar4 instanceof f) {
                    f fVar = (f) dVar4;
                    aVar9 = aVar11;
                    if (fVar.p0 == 1) {
                        int iR2 = fVar.m0;
                        if (iR2 == -1) {
                            if (fVar.n0 != -1 && z()) {
                                iR2 = r() - fVar.n0;
                            } else if (z()) {
                                iR2 = (int) ((fVar.l0 * r()) + 0.5f);
                            }
                            fVar.P(iR2);
                        } else {
                            fVar.P(iR2);
                        }
                        z11 = true;
                    }
                } else {
                    aVar9 = aVar11;
                    if ((dVar4 instanceof a) && ((a) dVar4).R() == 0) {
                        z12 = true;
                    }
                }
                i12++;
                iMax3 = i;
                aVar13 = aVar15;
                aVar11 = aVar9;
            }
            aVar = aVar11;
            aVar2 = aVar13;
            if (z11) {
                for (int i13 = 0; i13 < size3; i13++) {
                    d dVar5 = arrayList2.get(i13);
                    if (dVar5 instanceof f) {
                        f fVar2 = (f) dVar5;
                        if (fVar2.p0 == 1) {
                            b.g.b.h.l.h.b(fVar2, interfaceC0020b, z10);
                        }
                    }
                }
            }
            b.g.b.h.l.h.b(this, interfaceC0020b, z10);
            if (z12) {
                for (int i14 = 0; i14 < size3; i14++) {
                    d dVar6 = arrayList2.get(i14);
                    if (dVar6 instanceof a) {
                        a aVar16 = (a) dVar6;
                        if (aVar16.R() == 0 && aVar16.Q()) {
                            b.g.b.h.l.h.b(aVar16, interfaceC0020b, z10);
                        }
                    }
                }
            }
            if (aVarQ == aVar12) {
                G(0, l());
            } else {
                c cVar2 = this.E;
                cVar2.f1224b = 0;
                cVar2.f1225c = true;
                this.V = 0;
            }
            boolean z13 = false;
            boolean z14 = false;
            for (int i15 = 0; i15 < size3; i15++) {
                d dVar7 = arrayList2.get(i15);
                if (dVar7 instanceof f) {
                    f fVar3 = (f) dVar7;
                    if (fVar3.p0 == 0) {
                        int iL2 = fVar3.m0;
                        if (iL2 == -1) {
                            if (fVar3.n0 != -1 && A()) {
                                iL2 = l() - fVar3.n0;
                            } else if (A()) {
                                iL2 = (int) ((fVar3.l0 * l()) + 0.5f);
                            }
                            fVar3.P(iL2);
                        } else {
                            fVar3.P(iL2);
                        }
                        z13 = true;
                    }
                } else if ((dVar7 instanceof a) && ((a) dVar7).R() == 1) {
                    z14 = true;
                }
            }
            if (z13) {
                for (int i16 = 0; i16 < size3; i16++) {
                    d dVar8 = arrayList2.get(i16);
                    if (dVar8 instanceof f) {
                        f fVar4 = (f) dVar8;
                        if (fVar4.p0 == 0) {
                            b.g.b.h.l.h.g(fVar4, interfaceC0020b);
                        }
                    }
                }
            }
            b.g.b.h.l.h.g(this, interfaceC0020b);
            if (z14) {
                for (int i17 = 0; i17 < size3; i17++) {
                    d dVar9 = arrayList2.get(i17);
                    if (dVar9 instanceof a) {
                        a aVar17 = (a) dVar9;
                        if (aVar17.R() == 1 && aVar17.Q()) {
                            b.g.b.h.l.h.g(aVar17, interfaceC0020b);
                        }
                    }
                }
            }
            for (int i18 = 0; i18 < size3; i18++) {
                d dVar10 = arrayList2.get(i18);
                if (dVar10.y() && b.g.b.h.l.h.a(dVar10)) {
                    X(dVar10, interfaceC0020b, b.g.b.h.l.h.f1264a, 0);
                    b.g.b.h.l.h.b(dVar10, interfaceC0020b, z10);
                    b.g.b.h.l.h.g(dVar10, interfaceC0020b);
                }
            }
            for (int i19 = 0; i19 < size2; i19++) {
                d dVar11 = this.l0.get(i19);
                if (dVar11.y() && !(dVar11 instanceof f) && !(dVar11 instanceof a) && !(dVar11 instanceof j) && !dVar11.A) {
                    if (!(dVar11.k(0) == aVar10 && dVar11.l != 1 && dVar11.k(1) == aVar10 && dVar11.m != 1)) {
                        X(dVar11, this.o0, new b.g.b.h.l.b.a(), 0);
                    }
                }
            }
        } else {
            zArr = zArr;
            aVar = aVar11;
            i = iMax3;
            iMax4 = iMax4;
            aVar2 = aVar13;
        }
        if (size2 > 2) {
            d.a aVar18 = aVar;
            d.a aVar19 = aVar2;
            if ((aVar14 == aVar18 || aVar19 == aVar18) && i.b(this.x0, 1024)) {
                b.g.b.h.l.b.InterfaceC0020b interfaceC0020b2 = this.o0;
                c.a aVar20 = c.a.CENTER;
                ArrayList<d> arrayList3 = this.l0;
                int size4 = arrayList3.size();
                int i20 = 0;
                while (true) {
                    if (i20 >= size4) {
                        int i21 = 0;
                        ArrayList arrayList4 = null;
                        ArrayList<h> arrayList5 = null;
                        ArrayList arrayList6 = null;
                        ArrayList<h> arrayList7 = null;
                        ArrayList arrayList8 = null;
                        ArrayList arrayList9 = null;
                        while (i21 < size4) {
                            int i22 = size2;
                            d dVar12 = arrayList3.get(i21);
                            d.a aVar21 = aVar19;
                            d.a aVar22 = aVar14;
                            d.a aVar23 = aVar12;
                            d.a aVar24 = aVar18;
                            if (!b.e.a.d(m(), q(), dVar12.m(), dVar12.q())) {
                                X(dVar12, interfaceC0020b2, this.E0, 0);
                            }
                            boolean z15 = dVar12 instanceof f;
                            if (z15) {
                                f fVar5 = (f) dVar12;
                                if (fVar5.p0 == 0) {
                                    if (arrayList6 == null) {
                                        arrayList6 = new ArrayList();
                                    }
                                    arrayList6.add(fVar5);
                                }
                                if (fVar5.p0 == 1) {
                                    if (arrayList4 == null) {
                                        arrayList4 = new ArrayList();
                                    }
                                    arrayList4.add(fVar5);
                                }
                            }
                            if (dVar12 instanceof h) {
                                if (dVar12 instanceof a) {
                                    a aVar25 = (a) dVar12;
                                    if (aVar25.R() == 0) {
                                        if (arrayList5 == null) {
                                            arrayList5 = new ArrayList();
                                        }
                                        arrayList5.add(aVar25);
                                    }
                                    int iR3 = aVar25.R();
                                    obj = aVar25;
                                    if (iR3 == 1) {
                                        if (arrayList7 == null) {
                                            arrayList = new ArrayList();
                                            obj2 = aVar25;
                                            arrayList7 = arrayList;
                                            obj = obj2;
                                        }
                                        arrayList7.add(obj);
                                    }
                                } else {
                                    h hVar = (h) dVar12;
                                    if (arrayList5 == null) {
                                        arrayList5 = new ArrayList();
                                    }
                                    arrayList5.add(hVar);
                                    obj = hVar;
                                    if (arrayList7 == null) {
                                        arrayList = new ArrayList();
                                        obj2 = hVar;
                                        arrayList7 = arrayList;
                                        obj = obj2;
                                    }
                                    arrayList7.add(obj);
                                }
                            }
                            if (dVar12.D.f == null && dVar12.F.f == null && !z15 && !(dVar12 instanceof a)) {
                                if (arrayList8 == null) {
                                    arrayList8 = new ArrayList();
                                }
                                ArrayList arrayList10 = arrayList8;
                                arrayList10.add(dVar12);
                                arrayList8 = arrayList10;
                            }
                            if (dVar12.E.f == null && dVar12.G.f == null && dVar12.H.f == null && !z15 && !(dVar12 instanceof a)) {
                                if (arrayList9 == null) {
                                    arrayList9 = new ArrayList();
                                }
                                ArrayList arrayList11 = arrayList9;
                                arrayList11.add(dVar12);
                                arrayList9 = arrayList11;
                            }
                            i21++;
                            aVar19 = aVar21;
                            size2 = i22;
                            aVar14 = aVar22;
                            aVar12 = aVar23;
                            aVar18 = aVar24;
                        }
                        aVar3 = aVar12;
                        d.a aVar26 = aVar18;
                        i2 = size2;
                        aVar7 = aVar19;
                        aVar8 = aVar14;
                        ArrayList<n> arrayList12 = new ArrayList<>();
                        if (arrayList4 != null) {
                            Iterator it = arrayList4.iterator();
                            while (it.hasNext()) {
                                b.e.a.b((f) it.next(), 0, arrayList12, null);
                            }
                        }
                        n nVar3 = null;
                        int i23 = 0;
                        if (arrayList5 != null) {
                            for (h hVar2 : arrayList5) {
                                n nVarB = b.e.a.b(hVar2, i23, arrayList12, nVar3);
                                hVar2.P(arrayList12, i23, nVarB);
                                nVarB.b(arrayList12);
                                nVar3 = null;
                                i23 = 0;
                            }
                        }
                        HashSet<c> hashSet = i(c.a.LEFT).f1223a;
                        if (hashSet != null) {
                            Iterator<c> it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                b.e.a.b(it2.next().f1226d, 0, arrayList12, null);
                            }
                        }
                        HashSet<c> hashSet2 = i(c.a.RIGHT).f1223a;
                        if (hashSet2 != null) {
                            Iterator<c> it3 = hashSet2.iterator();
                            while (it3.hasNext()) {
                                b.e.a.b(it3.next().f1226d, 0, arrayList12, null);
                            }
                        }
                        HashSet<c> hashSet3 = i(aVar20).f1223a;
                        if (hashSet3 != null) {
                            Iterator<c> it4 = hashSet3.iterator();
                            while (it4.hasNext()) {
                                b.e.a.b(it4.next().f1226d, 0, arrayList12, null);
                            }
                        }
                        n nVar4 = null;
                        if (arrayList8 != null) {
                            Iterator it5 = arrayList8.iterator();
                            while (it5.hasNext()) {
                                b.e.a.b((d) it5.next(), 0, arrayList12, null);
                            }
                        }
                        if (arrayList6 != null) {
                            Iterator it6 = arrayList6.iterator();
                            while (it6.hasNext()) {
                                b.e.a.b((f) it6.next(), 1, arrayList12, null);
                            }
                        }
                        int i24 = 1;
                        if (arrayList7 != null) {
                            for (h hVar3 : arrayList7) {
                                n nVarB2 = b.e.a.b(hVar3, i24, arrayList12, nVar4);
                                hVar3.P(arrayList12, i24, nVarB2);
                                nVarB2.b(arrayList12);
                                nVar4 = null;
                                i24 = 1;
                            }
                        }
                        HashSet<c> hashSet4 = i(c.a.TOP).f1223a;
                        if (hashSet4 != null) {
                            Iterator<c> it7 = hashSet4.iterator();
                            while (it7.hasNext()) {
                                b.e.a.b(it7.next().f1226d, 1, arrayList12, null);
                            }
                        }
                        HashSet<c> hashSet5 = i(c.a.BASELINE).f1223a;
                        if (hashSet5 != null) {
                            Iterator<c> it8 = hashSet5.iterator();
                            while (it8.hasNext()) {
                                b.e.a.b(it8.next().f1226d, 1, arrayList12, null);
                            }
                        }
                        HashSet<c> hashSet6 = i(c.a.BOTTOM).f1223a;
                        if (hashSet6 != null) {
                            Iterator<c> it9 = hashSet6.iterator();
                            while (it9.hasNext()) {
                                b.e.a.b(it9.next().f1226d, 1, arrayList12, null);
                            }
                        }
                        HashSet<c> hashSet7 = i(aVar20).f1223a;
                        if (hashSet7 != null) {
                            Iterator<c> it10 = hashSet7.iterator();
                            while (it10.hasNext()) {
                                b.e.a.b(it10.next().f1226d, 1, arrayList12, null);
                            }
                        }
                        char c2 = 1;
                        if (arrayList9 != null) {
                            Iterator it11 = arrayList9.iterator();
                            while (it11.hasNext()) {
                                b.e.a.b((d) it11.next(), 1, arrayList12, null);
                            }
                        }
                        int i25 = 0;
                        while (i25 < size4) {
                            d dVar13 = arrayList3.get(i25);
                            d.a[] aVarArr2 = dVar13.O;
                            if (aVarArr2[0] == aVar10 && aVarArr2[c2] == aVar10) {
                                n nVarC = b.e.a.c(arrayList12, dVar13.j0);
                                n nVarC2 = b.e.a.c(arrayList12, dVar13.k0);
                                if (nVarC != null && nVarC2 != null) {
                                    nVarC.d(0, nVarC2);
                                    nVarC2.f1270c = 2;
                                    arrayList12.remove(nVarC);
                                }
                            }
                            i25++;
                            c2 = 1;
                        }
                        int i26 = 1;
                        if (arrayList12.size() > 1) {
                            aVar6 = aVar26;
                            if (m() == aVar6) {
                                int i27 = 0;
                                nVar = null;
                                for (n nVar5 : arrayList12) {
                                    if (nVar5.f1270c != i26 && (iC2 = nVar5.c(this.q0, 0)) > i27) {
                                        i27 = iC2;
                                        nVar = nVar5;
                                    }
                                    i26 = 1;
                                }
                                if (nVar != null) {
                                    this.O[0] = aVar3;
                                    M(i27);
                                } else {
                                    nVar = null;
                                }
                            } else {
                                nVar = null;
                            }
                            if (q() == aVar6) {
                                int i28 = 0;
                                nVar2 = null;
                                for (n nVar6 : arrayList12) {
                                    if (nVar6.f1270c != 0 && (iC = nVar6.c(this.q0, 1)) > i28) {
                                        nVar2 = nVar6;
                                        i28 = iC;
                                    }
                                }
                                if (nVar2 != null) {
                                    this.O[1] = aVar3;
                                    H(i28);
                                } else {
                                    nVar2 = null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar != null || nVar2 != null) {
                                z9 = true;
                                break;
                            }
                        } else {
                            aVar6 = aVar26;
                        }
                    } else {
                        d dVar14 = arrayList3.get(i20);
                        if (b.e.a.d(m(), q(), dVar14.m(), dVar14.q())) {
                            i20++;
                        } else {
                            aVar3 = aVar12;
                            aVar6 = aVar18;
                            i2 = size2;
                            aVar7 = aVar19;
                            aVar8 = aVar14;
                        }
                    }
                    z9 = false;
                    break;
                }
                if (z9) {
                    aVar4 = aVar8;
                    if (aVar4 == aVar6) {
                        i9 = i;
                        if (i9 >= r() || i9 <= 0) {
                            iR = r();
                        } else {
                            M(i9);
                            this.y0 = true;
                        }
                        aVar5 = aVar7;
                        if (aVar5 == aVar6) {
                            i10 = iMax4;
                            if (i10 < l() || i10 <= 0) {
                                iL = l();
                            } else {
                                H(i10);
                                this.z0 = true;
                            }
                            z = true;
                        } else {
                            i10 = iMax4;
                        }
                        iL = i10;
                        z = true;
                    } else {
                        i9 = i;
                    }
                    iR = i9;
                    aVar5 = aVar7;
                    if (aVar5 == aVar6) {
                        i10 = iMax4;
                        if (i10 < l()) {
                        }
                        iL = l();
                        z = true;
                    } else {
                        i10 = iMax4;
                    }
                    iL = i10;
                    z = true;
                } else {
                    aVar5 = aVar7;
                    aVar4 = aVar8;
                }
                if (!Y(64) || Y(128)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dVar = this.q0;
                Objects.requireNonNull(dVar);
                dVar.g = false;
                if (this.x0 != 0 && z2) {
                    dVar.g = true;
                }
                ArrayList<d> arrayList13 = this.l0;
                if (m() != aVar6 || q() == aVar6) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.t0 = 0;
                this.u0 = 0;
                i3 = i2;
                for (i4 = 0; i4 < i3; i4++) {
                    dVar3 = this.l0.get(i4);
                    if (dVar3 instanceof k) {
                        ((k) dVar3).P();
                    }
                }
                zY = Y(64);
                z4 = z;
                i5 = 0;
                r13 = 1;
                while (r13 != 0) {
                    int i29 = i5 + 1;
                    try {
                        this.q0.u();
                        this.t0 = 0;
                        this.u0 = 0;
                        g(this.q0);
                        for (i8 = 0; i8 < i3; i8++) {
                            this.l0.get(i8).g(this.q0);
                        }
                        R(this.q0);
                        try {
                            weakReference = this.A0;
                            if (weakReference != null || weakReference.get() == null) {
                                z6 = z4;
                            } else {
                                z6 = z4;
                                try {
                                    this.q0.f(this.q0.l(this.A0.get()), this.q0.l(this.E), 0, 5);
                                    this.A0 = null;
                                } catch (Exception e2) {
                                    e = e2;
                                    r14 = 1;
                                    e.printStackTrace();
                                    System.out.println("EXCEPTION : " + e);
                                    r15 = r14;
                                    dVar2 = this.q0;
                                    if (r15 != 0) {
                                        zArr[2] = false;
                                        zY2 = Y(64);
                                        O(dVar2, zY2);
                                        size = this.l0.size();
                                        for (i7 = 0; i7 < size; i7++) {
                                            this.l0.get(i7).O(dVar2, zY2);
                                        }
                                    } else {
                                        O(dVar2, zY);
                                        for (i6 = 0; i6 < i3; i6++) {
                                            this.l0.get(i6).O(this.q0, zY);
                                        }
                                    }
                                    if (z3) {
                                        z7 = false;
                                    } else {
                                        z7 = false;
                                    }
                                    iMax = Math.max(this.X, r());
                                    z8 = z7;
                                    if (iMax > r()) {
                                        M(iMax);
                                        this.O[0] = aVar3;
                                        z8 = true;
                                        z6 = true;
                                    }
                                    iMax2 = Math.max(this.Y, l());
                                    if (iMax2 > l()) {
                                        H(iMax2);
                                        r3 = 1;
                                        this.O[1] = aVar3;
                                        r0 = 1;
                                        z6 = true;
                                    } else {
                                        r3 = 1;
                                    }
                                    if (z6) {
                                        r0 = z8;
                                        r16 = r0;
                                        z4 = z6;
                                    } else {
                                        r0 = z8;
                                        if (this.O[0] == aVar6) {
                                            r0 = r0;
                                            if (r() > iR) {
                                                this.y0 = r3;
                                                this.O[0] = aVar3;
                                                M(iR);
                                                ?? r1 = r3;
                                                z6 = r1 == true ? 1 : 0;
                                                r0 = r1;
                                            }
                                        }
                                        r0 = r0;
                                        r0 = r0;
                                        if (this.O[r3] == aVar6) {
                                            r0 = z8;
                                            r16 = r0;
                                            z4 = z6;
                                        } else {
                                            r0 = z8;
                                            r16 = r0;
                                            z4 = z6;
                                        }
                                    }
                                    i5 = i29;
                                    r13 = r16;
                                }
                            }
                            weakReference2 = this.C0;
                            if (weakReference2 != null && weakReference2.get() != null) {
                                this.q0.f(this.q0.l(this.G), this.q0.l(this.C0.get()), 0, 5);
                                this.C0 = null;
                            }
                            weakReference3 = this.B0;
                            if (weakReference3 != null && weakReference3.get() != null) {
                                this.q0.f(this.q0.l(this.B0.get()), this.q0.l(this.D), 0, 5);
                                this.B0 = null;
                            }
                            weakReference4 = this.D0;
                            if (weakReference4 == null && weakReference4.get() != null) {
                                this.q0.f(this.q0.l(this.F), this.q0.l(this.D0.get()), 0, 5);
                                try {
                                    this.D0 = null;
                                } catch (Exception e3) {
                                    e = e3;
                                    r14 = 1;
                                    e.printStackTrace();
                                    System.out.println("EXCEPTION : " + e);
                                    r15 = r14;
                                }
                            }
                            this.q0.q();
                            r15 = 1;
                        } catch (Exception e4) {
                            e = e4;
                            z6 = z4;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        z6 = z4;
                        r14 = r13;
                    }
                    dVar2 = this.q0;
                    if (r15 != 0) {
                        zArr[2] = false;
                        zY2 = Y(64);
                        O(dVar2, zY2);
                        size = this.l0.size();
                        while (i7 < size) {
                            this.l0.get(i7).O(dVar2, zY2);
                        }
                    } else {
                        O(dVar2, zY);
                        while (i6 < i3) {
                            this.l0.get(i6).O(this.q0, zY);
                        }
                    }
                    if (z3 || i29 >= 8 || !zArr[2]) {
                        z7 = false;
                    } else {
                        int iMax5 = 0;
                        int iMax6 = 0;
                        for (int i30 = 0; i30 < i3; i30++) {
                            d dVar15 = this.l0.get(i30);
                            iMax5 = Math.max(iMax5, dVar15.r() + dVar15.U);
                            iMax6 = Math.max(iMax6, dVar15.l() + dVar15.V);
                        }
                        int iMax7 = Math.max(this.X, iMax5);
                        int iMax8 = Math.max(this.Y, iMax6);
                        if (aVar4 != aVar6 || r() >= iMax7) {
                            z7 = false;
                        } else {
                            M(iMax7);
                            this.O[0] = aVar6;
                            z7 = true;
                            z6 = true;
                        }
                        if (aVar5 == aVar6 && l() < iMax8) {
                            H(iMax8);
                            this.O[1] = aVar6;
                            z7 = true;
                            z6 = true;
                        }
                    }
                    iMax = Math.max(this.X, r());
                    z8 = z7;
                    if (iMax > r()) {
                        M(iMax);
                        this.O[0] = aVar3;
                        z8 = true;
                        z6 = true;
                    }
                    iMax2 = Math.max(this.Y, l());
                    if (iMax2 > l()) {
                        H(iMax2);
                        r3 = 1;
                        this.O[1] = aVar3;
                        r0 = 1;
                        z6 = true;
                    } else {
                        r3 = 1;
                    }
                    if (z6) {
                        r0 = z8;
                        if (this.O[0] == aVar6 && iR > 0) {
                            r0 = r0;
                            if (r() > iR) {
                                this.y0 = r3;
                                this.O[0] = aVar3;
                                M(iR);
                                ?? r2 = r3;
                                z6 = r2 == true ? 1 : 0;
                                r0 = r2;
                            }
                        }
                        r0 = r0;
                        r0 = r0;
                        if (this.O[r3] == aVar6 || iL <= 0 || l() <= iL) {
                            r0 = z8;
                            r16 = r0;
                            z4 = z6;
                        } else {
                            this.z0 = r3;
                            this.O[r3] = aVar3;
                            H(iL);
                            z4 = true;
                            r16 = 1;
                        }
                    } else {
                        r0 = z8;
                        r16 = r0;
                        z4 = z6;
                    }
                    i5 = i29;
                    r13 = r16;
                }
                z5 = z4;
                this.l0 = arrayList13;
                if (z5) {
                    d.a[] aVarArr3 = this.O;
                    aVarArr3[0] = aVar4;
                    aVarArr3[1] = aVar5;
                }
                D(this.q0.l);
            }
            aVar3 = aVar12;
            aVar6 = aVar18;
            i2 = size2;
            aVar5 = aVar19;
            aVar4 = aVar14;
        } else {
            aVar3 = aVar12;
            i2 = size2;
            aVar4 = aVar14;
            aVar5 = aVar2;
            aVar6 = aVar;
        }
        iR = i;
        iL = iMax4;
        z = false;
        if (Y(64)) {
            z2 = true;
        } else {
            z2 = true;
        }
        dVar = this.q0;
        Objects.requireNonNull(dVar);
        dVar.g = false;
        if (this.x0 != 0) {
            dVar.g = true;
        }
        ArrayList<d> arrayList14 = this.l0;
        if (m() != aVar6) {
            z3 = true;
        } else {
            z3 = true;
        }
        this.t0 = 0;
        this.u0 = 0;
        i3 = i2;
        while (i4 < i3) {
            dVar3 = this.l0.get(i4);
            if (dVar3 instanceof k) {
                ((k) dVar3).P();
            }
        }
        zY = Y(64);
        z4 = z;
        i5 = 0;
        r13 = 1;
        while (r13 != 0) {
            int i210 = i5 + 1;
            this.q0.u();
            this.t0 = 0;
            this.u0 = 0;
            g(this.q0);
            while (i8 < i3) {
                this.l0.get(i8).g(this.q0);
            }
            R(this.q0);
            weakReference = this.A0;
            if (weakReference != null) {
                z6 = z4;
            } else {
                z6 = z4;
            }
            weakReference2 = this.C0;
            if (weakReference2 != null) {
                this.q0.f(this.q0.l(this.G), this.q0.l(this.C0.get()), 0, 5);
                this.C0 = null;
            }
            weakReference3 = this.B0;
            if (weakReference3 != null) {
                this.q0.f(this.q0.l(this.B0.get()), this.q0.l(this.D), 0, 5);
                this.B0 = null;
            }
            weakReference4 = this.D0;
            if (weakReference4 == null) {
            }
            this.q0.q();
            r15 = 1;
            dVar2 = this.q0;
            if (r15 != 0) {
                zArr[2] = false;
                zY2 = Y(64);
                O(dVar2, zY2);
                size = this.l0.size();
                while (i7 < size) {
                    this.l0.get(i7).O(dVar2, zY2);
                }
            } else {
                O(dVar2, zY);
                while (i6 < i3) {
                    this.l0.get(i6).O(this.q0, zY);
                }
            }
            if (z3) {
                z7 = false;
            } else {
                z7 = false;
            }
            iMax = Math.max(this.X, r());
            z8 = z7;
            if (iMax > r()) {
                M(iMax);
                this.O[0] = aVar3;
                z8 = true;
                z6 = true;
            }
            iMax2 = Math.max(this.Y, l());
            if (iMax2 > l()) {
                H(iMax2);
                r3 = 1;
                this.O[1] = aVar3;
                r0 = 1;
                z6 = true;
            } else {
                r3 = 1;
            }
            if (z6) {
                r0 = z8;
                if (this.O[0] == aVar6) {
                    r0 = r0;
                    if (r() > iR) {
                        this.y0 = r3;
                        this.O[0] = aVar3;
                        M(iR);
                        ?? r4 = r3;
                        z6 = r4 == true ? 1 : 0;
                        r0 = r4;
                    }
                }
                r0 = r0;
                r0 = r0;
                if (this.O[r3] == aVar6) {
                    r0 = z8;
                    r16 = r0;
                    z4 = z6;
                } else {
                    r0 = z8;
                    r16 = r0;
                    z4 = z6;
                }
            } else {
                r0 = z8;
                r16 = r0;
                z4 = z6;
            }
            i5 = i210;
            r13 = r16;
        }
        z5 = z4;
        this.l0 = arrayList14;
        if (z5) {
            d.a[] aVarArr4 = this.O;
            aVarArr4[0] = aVar4;
            aVarArr4[1] = aVar5;
        }
        D(this.q0.l);
    }

    public void Q(d dVar, int i) {
        if (i == 0) {
            int i2 = this.t0 + 1;
            b[] bVarArr = this.w0;
            if (i2 >= bVarArr.length) {
                this.w0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            b[] bVarArr2 = this.w0;
            int i3 = this.t0;
            bVarArr2[i3] = new b(dVar, 0, this.p0);
            this.t0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.u0 + 1;
            b[] bVarArr3 = this.v0;
            if (i4 >= bVarArr3.length) {
                this.v0 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            b[] bVarArr4 = this.v0;
            int i5 = this.u0;
            bVarArr4[i5] = new b(dVar, 1, this.p0);
            this.u0 = i5 + 1;
        }
    }

    public boolean R(b.g.b.d dVar) {
        d.a aVar = d.a.FIXED;
        d.a aVar2 = d.a.WRAP_CONTENT;
        boolean zY = Y(64);
        d(dVar, zY);
        int size = this.l0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            d dVar2 = this.l0.get(i);
            boolean[] zArr = dVar2.N;
            zArr[0] = false;
            zArr[1] = false;
            if (dVar2 instanceof a) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                d dVar3 = this.l0.get(i2);
                if (dVar3 instanceof a) {
                    a aVar3 = (a) dVar3;
                    for (int i3 = 0; i3 < aVar3.m0; i3++) {
                        d dVar4 = aVar3.l0[i3];
                        int i4 = aVar3.n0;
                        if (i4 == 0 || i4 == 1) {
                            dVar4.N[0] = true;
                        } else if (i4 == 2 || i4 == 3) {
                            dVar4.N[1] = true;
                        }
                    }
                }
            }
        }
        for (int i5 = 0; i5 < size; i5++) {
            d dVar5 = this.l0.get(i5);
            if (dVar5.c()) {
                dVar5.d(dVar, zY);
            }
        }
        if (b.g.b.d.p) {
            HashSet<d> hashSet = new HashSet<>();
            for (int i6 = 0; i6 < size; i6++) {
                d dVar6 = this.l0.get(i6);
                if (!dVar6.c()) {
                    hashSet.add(dVar6);
                }
            }
            b(this, dVar, hashSet, m() == aVar2 ? 0 : 1, false);
            for (d dVar7 : hashSet) {
                i.a(this, dVar, dVar7);
                dVar7.d(dVar, zY);
            }
        } else {
            for (int i7 = 0; i7 < size; i7++) {
                d dVar8 = this.l0.get(i7);
                if (dVar8 instanceof e) {
                    d.a[] aVarArr = dVar8.O;
                    d.a aVar4 = aVarArr[0];
                    d.a aVar5 = aVarArr[1];
                    if (aVar4 == aVar2) {
                        aVarArr[0] = aVar;
                    }
                    if (aVar5 == aVar2) {
                        aVarArr[1] = aVar;
                    }
                    dVar8.d(dVar, zY);
                    if (aVar4 == aVar2) {
                        dVar8.I(aVar4);
                    }
                    if (aVar5 == aVar2) {
                        dVar8.L(aVar5);
                    }
                } else {
                    i.a(this, dVar, dVar8);
                    if (!dVar8.c()) {
                        dVar8.d(dVar, zY);
                    }
                }
            }
        }
        if (this.t0 > 0) {
            b.e.a.a(this, dVar, null, 0);
        }
        if (this.u0 > 0) {
            b.e.a.a(this, dVar, null, 1);
        }
        return true;
    }

    public void S(c cVar) {
        WeakReference<c> weakReference = this.D0;
        if (weakReference == null || weakReference.get() == null || cVar.c() > this.D0.get().c()) {
            this.D0 = new WeakReference<>(cVar);
        }
    }

    public void T(c cVar) {
        WeakReference<c> weakReference = this.C0;
        if (weakReference == null || weakReference.get() == null || cVar.c() > this.C0.get().c()) {
            this.C0 = new WeakReference<>(cVar);
        }
    }

    public void U(c cVar) {
        WeakReference<c> weakReference = this.A0;
        if (weakReference == null || weakReference.get() == null || cVar.c() > this.A0.get().c()) {
            this.A0 = new WeakReference<>(cVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00af  */
    public boolean V(boolean z, int i) {
        b.g.b.h.l.g gVar;
        int i2;
        boolean z2;
        b.g.b.h.l.g gVar2;
        int iL;
        b.g.b.h.l.e eVar = this.n0;
        d.a aVar = d.a.MATCH_PARENT;
        d.a aVar2 = d.a.WRAP_CONTENT;
        d.a aVar3 = d.a.FIXED;
        boolean z3 = true;
        boolean z4 = z & true;
        d.a aVarK = eVar.f1250a.k(0);
        d.a aVarK2 = eVar.f1250a.k(1);
        int iS = eVar.f1250a.s();
        int iT = eVar.f1250a.t();
        if (z4 && (aVarK == aVar2 || aVarK2 == aVar2)) {
            for (o oVar : eVar.f1254e) {
                if (oVar.f == i && !oVar.k()) {
                    z4 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z4 && aVarK == aVar2) {
                    e eVar2 = eVar.f1250a;
                    eVar2.O[0] = aVar3;
                    eVar2.M(eVar.d(eVar2, 0));
                    e eVar3 = eVar.f1250a;
                    gVar2 = eVar3.f1235d.f1277e;
                    iL = eVar3.r();
                    gVar2.c(iL);
                }
            } else if (z4 && aVarK2 == aVar2) {
                e eVar4 = eVar.f1250a;
                eVar4.O[1] = aVar3;
                eVar4.H(eVar.d(eVar4, 1));
                e eVar5 = eVar.f1250a;
                gVar2 = eVar5.f1236e.f1277e;
                iL = eVar5.l();
                gVar2.c(iL);
            }
        }
        e eVar6 = eVar.f1250a;
        d.a[] aVarArr = eVar6.O;
        if (i == 0) {
            if (aVarArr[0] == aVar3 || aVarArr[0] == aVar) {
                int iR = eVar6.r() + iS;
                eVar.f1250a.f1235d.i.c(iR);
                gVar = eVar.f1250a.f1235d.f1277e;
                i2 = iR - iS;
                gVar.c(i2);
                z2 = true;
            } else {
                z2 = false;
            }
        } else if (aVarArr[1] == aVar3 || aVarArr[1] == aVar) {
            int iL2 = eVar6.l() + iT;
            eVar.f1250a.f1236e.i.c(iL2);
            gVar = eVar.f1250a.f1236e.f1277e;
            i2 = iL2 - iT;
            gVar.c(i2);
            z2 = true;
        } else {
            z2 = false;
        }
        eVar.g();
        for (o oVar2 : eVar.f1254e) {
            if (oVar2.f == i && (oVar2.f1274b != eVar.f1250a || oVar2.g)) {
                oVar2.e();
            }
        }
        for (o oVar3 : eVar.f1254e) {
            if (oVar3.f == i && (z2 || oVar3.f1274b != eVar.f1250a)) {
                if (!oVar3.h.j || !oVar3.i.j || (!(oVar3 instanceof b.g.b.h.l.c) && !oVar3.f1277e.j)) {
                    z3 = false;
                    break;
                }
            }
        }
        eVar.f1250a.I(aVarK);
        eVar.f1250a.L(aVarK2);
        return z3;
    }

    public void W() {
        this.n0.f1251b = true;
    }

    public boolean Y(int i) {
        return (this.x0 & i) == i;
    }

    public void Z(int i) {
        this.x0 = i;
        b.g.b.d.p = Y(512);
    }
}
