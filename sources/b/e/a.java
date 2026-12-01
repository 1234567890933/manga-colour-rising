package b.e;

import b.g.b.d;
import b.g.b.g;
import b.g.b.h.c;
import b.g.b.h.e;
import b.g.b.h.f;
import b.g.b.h.h;
import b.g.b.h.l.n;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:181:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:201:0x0327  */
    /* JADX WARN: Code duplicated, block: B:203:0x032a  */
    /* JADX WARN: Code duplicated, block: B:205:0x0330  */
    /* JADX WARN: Code duplicated, block: B:206:0x033e  */
    /* JADX WARN: Code duplicated, block: B:208:0x0353  */
    /* JADX WARN: Code duplicated, block: B:231:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:233:0x03de  */
    /* JADX WARN: Code duplicated, block: B:235:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:248:0x0456  */
    /* JADX WARN: Code duplicated, block: B:250:0x0475  */
    /* JADX WARN: Code duplicated, block: B:294:0x052b  */
    /* JADX WARN: Code duplicated, block: B:310:0x056e  */
    /* JADX WARN: Code duplicated, block: B:311:0x057b  */
    /* JADX WARN: Code duplicated, block: B:313:0x0583  */
    /* JADX WARN: Code duplicated, block: B:314:0x0588  */
    /* JADX WARN: Code duplicated, block: B:318:0x0594  */
    /* JADX WARN: Code duplicated, block: B:321:0x059e  */
    /* JADX WARN: Code duplicated, block: B:375:0x066b  */
    /* JADX WARN: Code duplicated, block: B:376:0x0673  */
    /* JADX WARN: Code duplicated, block: B:379:0x0680  */
    /* JADX WARN: Code duplicated, block: B:380:0x0683  */
    /* JADX WARN: Code duplicated, block: B:386:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:411:0x0739  */
    /* JADX WARN: Code duplicated, block: B:412:0x073c  */
    /* JADX WARN: Code duplicated, block: B:415:0x0742  */
    /* JADX WARN: Code duplicated, block: B:416:0x0745  */
    /* JADX WARN: Code duplicated, block: B:419:0x074b  */
    /* JADX WARN: Code duplicated, block: B:421:0x0753  */
    /* JADX WARN: Code duplicated, block: B:423:0x075a  */
    /* JADX WARN: Code duplicated, block: B:425:0x075d  */
    /* JADX WARN: Code duplicated, block: B:427:0x0763 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:437:0x0780 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0124  */
    /* JADX WARN: Code duplicated, block: B:76:0x014a  */
    public static void a(e eVar, d dVar, ArrayList<b.g.b.h.d> arrayList, int i) {
        int i2;
        b.g.b.h.b[] bVarArr;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i4;
        b.g.b.h.d.a aVar;
        b.g.b.h.d dVar2;
        b.g.b.h.d dVar3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        b.g.b.h.d dVar4;
        b.g.b.h.d dVar5;
        c cVar;
        g gVar;
        c cVar2;
        g gVar2;
        int iD;
        int i11;
        c cVar3;
        int iD2;
        int i12;
        int iD3;
        c cVar4;
        g gVar3;
        c cVar5;
        c[] cVarArr;
        c cVar6;
        int i13;
        c cVar7;
        c cVar8;
        g gVar4;
        c cVar9;
        g gVar5;
        b.g.b.h.d dVar6;
        g gVar6;
        int size;
        g gVar7;
        g gVar8;
        g gVar9;
        g gVar10;
        b.g.b.b bVarM;
        g gVar11;
        g gVar12;
        int i14;
        int i15;
        c cVar10;
        b.g.b.h.d dVar7;
        int i16;
        int i17;
        b.g.b.h.d dVar8;
        int iL;
        e eVar2 = eVar;
        b.g.b.h.d.a aVar2 = b.g.b.h.d.a.MATCH_CONSTRAINT;
        int i18 = 2;
        if (i == 0) {
            i2 = eVar2.t0;
            bVarArr = eVar2.w0;
            i3 = 0;
        } else {
            i2 = eVar2.u0;
            bVarArr = eVar2.v0;
            i3 = 2;
        }
        int i19 = 0;
        while (i19 < i2) {
            b.g.b.h.b bVar = bVarArr[i19];
            int i20 = 8;
            int i21 = 1;
            if (bVar.t) {
                z = true;
            } else {
                int i22 = bVar.o * i18;
                b.g.b.h.d dVar9 = bVar.f1218a;
                b.g.b.h.d dVar10 = dVar9;
                boolean z8 = false;
                while (!z8) {
                    bVar.i += i21;
                    b.g.b.h.d[] dVarArr = dVar9.i0;
                    int i23 = bVar.o;
                    dVarArr[i23] = null;
                    dVar9.h0[i23] = null;
                    if (dVar9.c0 != i20) {
                        bVar.l += i21;
                        if (dVar9.k(i23) != aVar2) {
                            int i24 = bVar.m;
                            int i25 = bVar.o;
                            if (i25 == 0) {
                                iL = dVar9.r();
                            } else {
                                iL = i25 == i21 ? dVar9.l() : 0;
                            }
                            bVar.m = i24 + iL;
                        }
                        int iD4 = dVar9.L[i22].d() + bVar.m;
                        bVar.m = iD4;
                        int i26 = i22 + 1;
                        bVar.m = dVar9.L[i26].d() + iD4;
                        int iD5 = dVar9.L[i22].d() + bVar.n;
                        bVar.n = iD5;
                        bVar.n = dVar9.L[i26].d() + iD5;
                        if (bVar.f1219b == null) {
                            bVar.f1219b = dVar9;
                        }
                        bVar.f1221d = dVar9;
                        b.g.b.h.d.a[] aVarArr = dVar9.O;
                        int i27 = bVar.o;
                        if (aVarArr[i27] == aVar2) {
                            int[] iArr = dVar9.n;
                            if (iArr[i27] == 0 || iArr[i27] == 3 || iArr[i27] == 2) {
                                bVar.j++;
                                float[] fArr = dVar9.g0;
                                float f = fArr[i27];
                                if (f > 0.0f) {
                                    bVar.k += fArr[i27];
                                }
                                if (dVar9.c0 != 8 && aVarArr[i27] == aVar2 && (iArr[i27] == 0 || iArr[i27] == 3)) {
                                    if (f < 0.0f) {
                                        bVar.q = true;
                                    } else {
                                        bVar.r = true;
                                    }
                                    if (bVar.h == null) {
                                        bVar.h = new ArrayList<>();
                                    }
                                    bVar.h.add(dVar9);
                                }
                                if (bVar.f == null) {
                                    bVar.f = dVar9;
                                }
                                b.g.b.h.d dVar11 = bVar.g;
                                if (dVar11 != null) {
                                    dVar11.h0[bVar.o] = dVar9;
                                }
                                bVar.g = dVar9;
                            } else {
                                z8 = z8;
                            }
                            int i28 = bVar.o;
                        } else {
                            z8 = z8;
                        }
                    } else {
                        z8 = z8;
                    }
                    if (dVar10 != dVar9) {
                        dVar10.i0[bVar.o] = dVar9;
                    }
                    c cVar11 = dVar9.L[i22 + 1].f;
                    if (cVar11 != null) {
                        dVar8 = cVar11.f1226d;
                        c[] cVarArr2 = dVar8.L;
                        if (cVarArr2[i22].f == null || cVarArr2[i22].f.f1226d != dVar9) {
                            dVar8 = null;
                        }
                    } else {
                        dVar8 = null;
                    }
                    if (dVar8 != null) {
                        z8 = z8;
                    } else {
                        dVar8 = dVar9;
                        z8 = true;
                    }
                    dVar10 = dVar9;
                    i21 = 1;
                    i20 = 8;
                    dVar9 = dVar8;
                }
                b.g.b.h.d dVar12 = bVar.f1219b;
                if (dVar12 != null) {
                    bVar.m -= dVar12.L[i22].d();
                }
                b.g.b.h.d dVar13 = bVar.f1221d;
                if (dVar13 != null) {
                    bVar.m -= dVar13.L[i22 + 1].d();
                }
                bVar.f1220c = dVar9;
                if (bVar.o == 0 && bVar.p) {
                    bVar.f1222e = dVar9;
                } else {
                    bVar.f1222e = bVar.f1218a;
                }
                bVar.s = bVar.r && bVar.q;
                z = true;
            }
            bVar.t = z;
            if (arrayList == 0 || arrayList.contains(bVar.f1218a)) {
                b.g.b.h.d dVar14 = bVar.f1218a;
                b.g.b.h.d dVar15 = bVar.f1220c;
                b.g.b.h.d dVar16 = bVar.f1219b;
                b.g.b.h.d dVar17 = bVar.f1221d;
                b.g.b.h.d dVar18 = bVar.f1222e;
                float f2 = bVar.k;
                boolean z9 = eVar2.O[i] == b.g.b.h.d.a.WRAP_CONTENT;
                if (i == 0) {
                    int i29 = dVar18.e0;
                    boolean z10 = i29 == 0;
                    if (i29 == 1) {
                        z3 = true;
                        i17 = 2;
                    } else {
                        i17 = 2;
                        z3 = false;
                    }
                    if (i29 == i17) {
                        z4 = z10;
                        z5 = z3;
                        z6 = z4;
                        z7 = true;
                    } else {
                        z2 = z10;
                        z5 = z3;
                        z6 = z2;
                        z7 = false;
                    }
                } else {
                    i19 = i19;
                    int i30 = dVar18.f0;
                    boolean z11 = i30 == 0;
                    boolean z12 = i30 == 1;
                    if (i30 == 2) {
                        z4 = z11;
                        z3 = z12;
                        z5 = z3;
                        z6 = z4;
                        z7 = true;
                    } else {
                        z2 = z11;
                        z3 = z12;
                        z5 = z3;
                        z6 = z2;
                        z7 = false;
                    }
                }
                b.g.b.h.d dVar19 = dVar14;
                boolean z13 = false;
                while (!z13) {
                    c cVar12 = dVar19.L[i3];
                    int i31 = z7 ? 1 : 4;
                    int iD6 = cVar12.d();
                    boolean z14 = z13;
                    boolean z15 = dVar19.O[i] == aVar2 && dVar19.n[i] == 0;
                    c cVar13 = cVar12.f;
                    if (cVar13 != null && dVar19 != dVar14) {
                        iD6 = cVar13.d() + iD6;
                    }
                    int i32 = iD6;
                    if (z7 && dVar19 != dVar14 && dVar19 != dVar16) {
                        i31 = 8;
                    }
                    c cVar14 = cVar12.f;
                    b.g.b.h.d dVar20 = dVar18;
                    if (cVar14 != null) {
                        if (dVar19 == dVar16) {
                            dVar.f(cVar12.i, cVar14.i, i32, 6);
                        } else {
                            dVar.f(cVar12.i, cVar14.i, i32, 8);
                        }
                        dVar.d(cVar12.i, cVar12.f.i, i32, (!z15 || z7) ? i31 : 5);
                    } else {
                        dVar14 = dVar14;
                    }
                    if (z9) {
                        if (dVar19.c0 == 8 || dVar19.O[i] != aVar2) {
                            i16 = 0;
                        } else {
                            c[] cVarArr3 = dVar19.L;
                            i16 = 0;
                            dVar.f(cVarArr3[i3 + 1].i, cVarArr3[i3].i, 0, 5);
                        }
                        dVar.f(dVar19.L[i3].i, eVar2.L[i3].i, i16, 8);
                    }
                    c cVar15 = dVar19.L[i3 + 1].f;
                    if (cVar15 != null) {
                        dVar7 = cVar15.f1226d;
                        c[] cVarArr4 = dVar7.L;
                        if (cVarArr4[i3].f == null || cVarArr4[i3].f.f1226d != dVar19) {
                            dVar7 = null;
                        }
                    } else {
                        dVar7 = null;
                    }
                    if (dVar7 != null) {
                        dVar19 = dVar7;
                        z13 = z14;
                    } else {
                        z13 = true;
                    }
                    i2 = i2;
                    dVar18 = dVar20;
                    dVar14 = dVar14;
                }
                b.g.b.h.d dVar21 = dVar18;
                b.g.b.h.d dVar22 = dVar14;
                i4 = i2;
                if (dVar17 != null) {
                    int i33 = i3 + 1;
                    if (dVar15.L[i33].f != null) {
                        c cVar16 = dVar17.L[i33];
                        if ((dVar17.O[i] == aVar2 && dVar17.n[i] == 0) && !z7) {
                            c cVar17 = cVar16.f;
                            if (cVar17.f1226d == eVar2) {
                                dVar.d(cVar16.i, cVar17.i, -cVar16.d(), 5);
                            } else if (z7) {
                                cVar10 = cVar16.f;
                                if (cVar10.f1226d == eVar2) {
                                    dVar.d(cVar16.i, cVar10.i, -cVar16.d(), 4);
                                }
                            }
                        } else if (z7) {
                            cVar10 = cVar16.f;
                            if (cVar10.f1226d == eVar2) {
                                dVar.d(cVar16.i, cVar10.i, -cVar16.d(), 4);
                            }
                        }
                        dVar.g(cVar16.i, dVar15.L[i33].f.i, -cVar16.d(), 6);
                    }
                }
                if (z9) {
                    int i34 = i3 + 1;
                    g gVar13 = eVar2.L[i34].i;
                    c[] cVarArr5 = dVar15.L;
                    dVar.f(gVar13, cVarArr5[i34].i, cVarArr5[i34].d(), 8);
                }
                ArrayList<b.g.b.h.d> arrayList2 = bVar.h;
                if (arrayList2 != null && (size = arrayList2.size()) > 1) {
                    float f3 = (!bVar.q || bVar.s) ? f2 : bVar.j;
                    b.g.b.h.d dVar23 = null;
                    float f4 = 0.0f;
                    int i35 = 0;
                    while (i35 < size) {
                        b.g.b.h.d dVar24 = arrayList2.get(i35);
                        float f5 = dVar24.g0[i];
                        if (f5 < 0.0f) {
                            if (bVar.s) {
                                c[] cVarArr6 = dVar24.L;
                                g gVar14 = cVarArr6[i3 + 1].i;
                                gVar11 = cVarArr6[i3].i;
                                gVar12 = gVar14;
                                i14 = 0;
                                i15 = 4;
                            } else {
                                f5 = 1.0f;
                                if (f5 == 0.0f) {
                                    c[] cVarArr7 = dVar24.L;
                                    g gVar15 = cVarArr7[i3 + 1].i;
                                    gVar11 = cVarArr7[i3].i;
                                    gVar12 = gVar15;
                                    i14 = 0;
                                    i15 = 8;
                                } else {
                                    aVar2 = aVar2;
                                    if (dVar23 != null) {
                                        c[] cVarArr8 = dVar23.L;
                                        gVar7 = cVarArr8[i3].i;
                                        int i36 = i3 + 1;
                                        gVar8 = cVarArr8[i36].i;
                                        c[] cVarArr9 = dVar24.L;
                                        gVar9 = cVarArr9[i3].i;
                                        gVar10 = cVarArr9[i36].i;
                                        bVarM = dVar.m();
                                        bVarM.f1192b = 0.0f;
                                        if (f3 != 0.0f) {
                                            bVarM.f1194d.g(gVar7, 1.0f);
                                            bVarM.f1194d.g(gVar8, -1.0f);
                                            bVarM.f1194d.g(gVar10, 1.0f);
                                            bVarM.f1194d.g(gVar9, -1.0f);
                                        } else {
                                            bVarM.f1194d.g(gVar7, 1.0f);
                                            bVarM.f1194d.g(gVar8, -1.0f);
                                            bVarM.f1194d.g(gVar10, 1.0f);
                                            bVarM.f1194d.g(gVar9, -1.0f);
                                        }
                                        dVar.c(bVarM);
                                    } else {
                                        f3 = f3;
                                    }
                                    f4 = f5;
                                    dVar23 = dVar24;
                                }
                            }
                            dVar.d(gVar12, gVar11, i14, i15);
                            arrayList2 = arrayList2;
                            size = size;
                            f3 = f3;
                        } else if (f5 == 0.0f) {
                            c[] cVarArr10 = dVar24.L;
                            g gVar16 = cVarArr10[i3 + 1].i;
                            gVar11 = cVarArr10[i3].i;
                            gVar12 = gVar16;
                            i14 = 0;
                            i15 = 8;
                            dVar.d(gVar12, gVar11, i14, i15);
                            arrayList2 = arrayList2;
                            size = size;
                            f3 = f3;
                        } else {
                            aVar2 = aVar2;
                            if (dVar23 != null) {
                                c[] cVarArr11 = dVar23.L;
                                gVar7 = cVarArr11[i3].i;
                                int i37 = i3 + 1;
                                gVar8 = cVarArr11[i37].i;
                                c[] cVarArr12 = dVar24.L;
                                gVar9 = cVarArr12[i3].i;
                                gVar10 = cVarArr12[i37].i;
                                bVarM = dVar.m();
                                bVarM.f1192b = 0.0f;
                                if (f3 != 0.0f || f4 == f5) {
                                    bVarM.f1194d.g(gVar7, 1.0f);
                                    bVarM.f1194d.g(gVar8, -1.0f);
                                    bVarM.f1194d.g(gVar10, 1.0f);
                                    bVarM.f1194d.g(gVar9, -1.0f);
                                } else if (f4 == 0.0f) {
                                    bVarM.f1194d.g(gVar7, 1.0f);
                                    bVarM.f1194d.g(gVar8, -1.0f);
                                } else if (f5 == 0.0f) {
                                    bVarM.f1194d.g(gVar9, 1.0f);
                                    bVarM.f1194d.g(gVar10, -1.0f);
                                } else {
                                    float f6 = (f4 / f3) / (f5 / f3);
                                    bVarM.f1194d.g(gVar7, 1.0f);
                                    bVarM.f1194d.g(gVar8, -1.0f);
                                    bVarM.f1194d.g(gVar10, f6);
                                    bVarM.f1194d.g(gVar9, -f6);
                                }
                                dVar.c(bVarM);
                            } else {
                                f3 = f3;
                            }
                            f4 = f5;
                            dVar23 = dVar24;
                        }
                        i35++;
                        aVar2 = aVar2;
                        f3 = f3;
                        size = size;
                        arrayList2 = arrayList2;
                    }
                }
                aVar = aVar2;
                if (dVar16 == null || !(dVar16 == dVar17 || z7)) {
                    dVar2 = dVar17;
                    dVar3 = dVar16;
                    i5 = i19;
                    i6 = 2;
                    if (!z6 || dVar3 == null) {
                        int i38 = 8;
                        if (z5 && dVar3 != null) {
                            int i39 = bVar.j;
                            boolean z16 = i39 > 0 && bVar.i == i39;
                            b.g.b.h.d dVar25 = dVar3;
                            b.g.b.h.d dVar26 = dVar25;
                            while (dVar26 != null) {
                                b.g.b.h.d dVar27 = dVar26.i0[i];
                                while (dVar27 != null && dVar27.c0 == i38) {
                                    dVar27 = dVar27.i0[i];
                                }
                                if (dVar26 == dVar3 || dVar26 == dVar2 || dVar27 == null) {
                                    dVar25 = dVar25;
                                    i5 = i5;
                                    i10 = i38;
                                    dVar4 = dVar27;
                                } else {
                                    b.g.b.h.d dVar28 = dVar27 == dVar2 ? null : dVar27;
                                    c cVar18 = dVar26.L[i3];
                                    g gVar17 = cVar18.i;
                                    int i40 = i3 + 1;
                                    g gVar18 = dVar25.L[i40].i;
                                    int iD7 = cVar18.d();
                                    int iD8 = dVar26.L[i40].d();
                                    if (dVar28 != null) {
                                        cVar = dVar28.L[i3];
                                        gVar = cVar.i;
                                        dVar5 = dVar28;
                                        cVar2 = cVar.f;
                                        if (cVar2 == null) {
                                            gVar2 = null;
                                        }
                                        if (cVar != null) {
                                            iD = cVar.d() + iD8;
                                        } else {
                                            iD = iD8;
                                        }
                                        int iD9 = dVar25.L[i40].d() + iD7;
                                        if (z16) {
                                            i11 = 8;
                                        } else {
                                            i11 = 4;
                                        }
                                        if (gVar17 != null || gVar18 == null || gVar == null || gVar2 == null) {
                                            i10 = 8;
                                        } else {
                                            i10 = 8;
                                            dVar.b(gVar17, gVar18, iD9, 0.5f, gVar, gVar2, iD, i11);
                                        }
                                        dVar4 = dVar5;
                                    } else {
                                        dVar5 = dVar28;
                                        cVar = dVar2.L[i3];
                                        gVar = cVar != null ? cVar.i : null;
                                        cVar2 = dVar26.L[i40];
                                    }
                                    gVar2 = cVar2.i;
                                    if (cVar != null) {
                                        iD = cVar.d() + iD8;
                                    } else {
                                        iD = iD8;
                                    }
                                    int iD10 = dVar25.L[i40].d() + iD7;
                                    if (z16) {
                                        i11 = 8;
                                    } else {
                                        i11 = 4;
                                    }
                                    if (gVar17 != null) {
                                        i10 = 8;
                                    } else {
                                        i10 = 8;
                                    }
                                    dVar4 = dVar5;
                                }
                                if (dVar26.c0 != i10) {
                                    dVar25 = dVar26;
                                }
                                dVar26 = dVar4;
                                i38 = i10;
                                i5 = i5;
                                dVar25 = dVar25;
                            }
                            i7 = i5;
                            c cVar19 = dVar3.L[i3];
                            c cVar20 = dVar22.L[i3].f;
                            int i41 = i3 + 1;
                            c cVar21 = dVar2.L[i41];
                            c cVar22 = dVar15.L[i41].f;
                            if (cVar20 != null) {
                                if (dVar3 != dVar2) {
                                    i9 = 5;
                                    dVar.d(cVar19.i, cVar20.i, cVar19.d(), 5);
                                } else {
                                    i9 = 5;
                                    if (cVar22 != null) {
                                        i8 = 5;
                                        dVar.b(cVar19.i, cVar20.i, cVar19.d(), 0.5f, cVar21.i, cVar22.i, cVar21.d(), 5);
                                    }
                                }
                                i8 = i9;
                            } else {
                                i8 = 5;
                            }
                            if (cVar22 != null && dVar3 != dVar2) {
                                dVar.d(cVar21.i, cVar22.i, -cVar21.d(), i8);
                            }
                        }
                        if ((z6 || z5) && dVar3 != null && dVar3 != dVar2) {
                            cVarArr = dVar3.L;
                            cVar6 = cVarArr[i3];
                            i13 = i3 + 1;
                            cVar7 = dVar2.L[i13];
                            cVar8 = cVar6.f;
                            if (cVar8 != null) {
                                gVar4 = cVar8.i;
                            } else {
                                gVar4 = null;
                            }
                            cVar9 = cVar7.f;
                            if (cVar9 != null) {
                                gVar5 = cVar9.i;
                            } else {
                                gVar5 = null;
                            }
                            dVar6 = dVar15;
                            if (dVar6 != dVar2) {
                                c cVar23 = dVar6.L[i13].f;
                                gVar6 = cVar23 != null ? cVar23.i : null;
                            } else {
                                gVar6 = gVar5;
                            }
                            if (dVar3 == dVar2) {
                                cVar6 = cVarArr[i3];
                                cVar7 = cVarArr[i13];
                            }
                            if (gVar4 == null && gVar6 != null) {
                                dVar.b(cVar6.i, gVar4, cVar6.d(), 0.5f, gVar6, cVar7.i, dVar2.L[i13].d(), 5);
                            }
                        }
                    } else {
                        int i42 = bVar.j;
                        boolean z17 = i42 > 0 && bVar.i == i42;
                        b.g.b.h.d dVar29 = dVar3;
                        b.g.b.h.d dVar30 = dVar29;
                        while (dVar30 != null) {
                            b.g.b.h.d dVar31 = dVar30.i0[i];
                            while (dVar31 != null && dVar31.c0 == 8) {
                                dVar31 = dVar31.i0[i];
                            }
                            if (dVar31 != null || dVar30 == dVar2) {
                                c cVar24 = dVar30.L[i3];
                                g gVar19 = cVar24.i;
                                c cVar25 = cVar24.f;
                                g gVar20 = cVar25 != null ? cVar25.i : null;
                                if (dVar29 != dVar30) {
                                    cVar3 = dVar29.L[i3 + 1];
                                } else {
                                    if (dVar30 == dVar3 && dVar29 == dVar30) {
                                        c[] cVarArr13 = dVar22.L;
                                        if (cVarArr13[i3].f != null) {
                                            cVar3 = cVarArr13[i3].f;
                                        } else {
                                            gVar20 = null;
                                        }
                                    }
                                    iD2 = cVar24.d();
                                    i12 = i3 + 1;
                                    iD3 = dVar30.L[i12].d();
                                    if (dVar31 != null) {
                                        c cVar26 = dVar31.L[i3];
                                        gVar3 = cVar26.i;
                                        cVar4 = cVar26;
                                        cVar5 = dVar30.L[i12];
                                    } else {
                                        cVar4 = dVar15.L[i12].f;
                                        if (cVar4 != null) {
                                            gVar3 = cVar4.i;
                                        } else {
                                            gVar3 = null;
                                        }
                                        cVar5 = dVar30.L[i12];
                                    }
                                    g gVar21 = cVar5.i;
                                    if (cVar4 != null) {
                                        iD3 += cVar4.d();
                                    }
                                    int iD11 = iD3;
                                    if (dVar29 != null) {
                                        iD2 += dVar29.L[i12].d();
                                    }
                                    if (gVar19 == null && gVar20 != null && gVar3 != null && gVar21 != null) {
                                        if (dVar30 == dVar3) {
                                            iD2 = dVar3.L[i3].d();
                                        }
                                        int i43 = iD2;
                                        if (dVar30 == dVar2) {
                                            iD11 = dVar2.L[i12].d();
                                        }
                                        dVar.b(gVar19, gVar20, i43, 0.5f, gVar3, gVar21, iD11, z17 ? 8 : 5);
                                    }
                                }
                                gVar20 = cVar3.i;
                                iD2 = cVar24.d();
                                i12 = i3 + 1;
                                iD3 = dVar30.L[i12].d();
                                if (dVar31 != null) {
                                    c cVar27 = dVar31.L[i3];
                                    gVar3 = cVar27.i;
                                    cVar4 = cVar27;
                                    cVar5 = dVar30.L[i12];
                                } else {
                                    cVar4 = dVar15.L[i12].f;
                                    if (cVar4 != null) {
                                        gVar3 = cVar4.i;
                                    } else {
                                        gVar3 = null;
                                    }
                                    cVar5 = dVar30.L[i12];
                                }
                                g gVar22 = cVar5.i;
                                if (cVar4 != null) {
                                    iD3 += cVar4.d();
                                }
                                int iD12 = iD3;
                                if (dVar29 != null) {
                                    iD2 += dVar29.L[i12].d();
                                }
                                if (gVar19 == null) {
                                }
                            }
                            if (dVar30.c0 != 8) {
                                dVar29 = dVar30;
                            }
                            dVar30 = dVar31;
                            dVar29 = dVar29;
                        }
                    }
                } else {
                    c cVar28 = dVar22.L[i3];
                    int i44 = i3 + 1;
                    c cVar29 = dVar15.L[i44];
                    c cVar30 = cVar28.f;
                    g gVar23 = cVar30 != null ? cVar30.i : null;
                    c cVar31 = cVar29.f;
                    g gVar24 = cVar31 != null ? cVar31.i : null;
                    c cVar32 = dVar16.L[i3];
                    c cVar33 = dVar17.L[i44];
                    if (gVar23 == null || gVar24 == null) {
                        dVar2 = dVar17;
                        dVar3 = dVar16;
                        i5 = i19;
                        i6 = 2;
                    } else {
                        dVar2 = dVar17;
                        dVar3 = dVar16;
                        i5 = i19;
                        i6 = 2;
                        dVar.b(cVar32.i, gVar23, cVar32.d(), i == 0 ? dVar21.Z : dVar21.a0, gVar24, cVar33.i, cVar33.d(), 7);
                    }
                }
                dVar15 = dVar15;
                i7 = i5;
                if (z6) {
                    cVarArr = dVar3.L;
                    cVar6 = cVarArr[i3];
                    i13 = i3 + 1;
                    cVar7 = dVar2.L[i13];
                    cVar8 = cVar6.f;
                    if (cVar8 != null) {
                        gVar4 = cVar8.i;
                    } else {
                        gVar4 = null;
                    }
                    cVar9 = cVar7.f;
                    if (cVar9 != null) {
                        gVar5 = cVar9.i;
                    } else {
                        gVar5 = null;
                    }
                    dVar6 = dVar15;
                    if (dVar6 != dVar2) {
                        c cVar210 = dVar6.L[i13].f;
                        gVar6 = cVar210 != null ? cVar210.i : null;
                    } else {
                        gVar6 = gVar5;
                    }
                    if (dVar3 == dVar2) {
                        cVar6 = cVarArr[i3];
                        cVar7 = cVarArr[i13];
                    }
                    if (gVar4 == null) {
                    }
                } else {
                    cVarArr = dVar3.L;
                    cVar6 = cVarArr[i3];
                    i13 = i3 + 1;
                    cVar7 = dVar2.L[i13];
                    cVar8 = cVar6.f;
                    if (cVar8 != null) {
                        gVar4 = cVar8.i;
                    } else {
                        gVar4 = null;
                    }
                    cVar9 = cVar7.f;
                    if (cVar9 != null) {
                        gVar5 = cVar9.i;
                    } else {
                        gVar5 = null;
                    }
                    dVar6 = dVar15;
                    if (dVar6 != dVar2) {
                        c cVar211 = dVar6.L[i13].f;
                        gVar6 = cVar211 != null ? cVar211.i : null;
                    } else {
                        gVar6 = gVar5;
                    }
                    if (dVar3 == dVar2) {
                        cVar6 = cVarArr[i3];
                        cVar7 = cVarArr[i13];
                    }
                    if (gVar4 == null) {
                    }
                }
            } else {
                i7 = i19;
                aVar = aVar2;
                i4 = i2;
                i6 = 2;
            }
            i19 = i7 + 1;
            eVar2 = eVar;
            aVar2 = aVar;
            i18 = i6;
            i2 = i4;
        }
    }

    public static n b(b.g.b.h.d dVar, int i, ArrayList<n> arrayList, n nVar) {
        c cVar;
        int i2;
        int i3 = i == 0 ? dVar.j0 : dVar.k0;
        if (i3 != -1 && (nVar == null || i3 != nVar.f1269b)) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                n nVar2 = arrayList.get(i4);
                if (nVar2.f1269b == i3) {
                    if (nVar != null) {
                        nVar.d(i, nVar2);
                        arrayList.remove(nVar);
                    }
                    nVar = nVar2;
                    break;
                }
            }
        } else if (i3 != -1) {
            return nVar;
        }
        if (nVar == null) {
            if (dVar instanceof h) {
                h hVar = (h) dVar;
                int i5 = 0;
                while (true) {
                    if (i5 >= hVar.m0) {
                        i2 = -1;
                        break;
                    }
                    b.g.b.h.d dVar2 = hVar.l0[i5];
                    if ((i == 0 && (i2 = dVar2.j0) != -1) || (i == 1 && (i2 = dVar2.k0) != -1)) {
                        break;
                    }
                    i5++;
                }
                if (i2 != -1) {
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        n nVar3 = arrayList.get(i6);
                        if (nVar3.f1269b == i2) {
                            nVar = nVar3;
                            break;
                        }
                    }
                }
            }
            if (nVar == null) {
                nVar = new n(i);
            }
            arrayList.add(nVar);
        }
        if (nVar.a(dVar)) {
            if (dVar instanceof f) {
                f fVar = (f) dVar;
                fVar.o0.b(fVar.p0 == 0 ? 1 : 0, arrayList, nVar);
            }
            if (i == 0) {
                dVar.j0 = nVar.f1269b;
                dVar.D.b(i, arrayList, nVar);
                cVar = dVar.F;
            } else {
                dVar.k0 = nVar.f1269b;
                dVar.E.b(i, arrayList, nVar);
                dVar.H.b(i, arrayList, nVar);
                cVar = dVar.G;
            }
            cVar.b(i, arrayList, nVar);
            dVar.K.b(i, arrayList, nVar);
        }
        return nVar;
    }

    public static n c(ArrayList<n> arrayList, int i) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            n nVar = arrayList.get(i2);
            if (i == nVar.f1269b) {
                return nVar;
            }
        }
        return null;
    }

    public static boolean d(b.g.b.h.d.a aVar, b.g.b.h.d.a aVar2, b.g.b.h.d.a aVar3, b.g.b.h.d.a aVar4) {
        b.g.b.h.d.a aVar5 = b.g.b.h.d.a.MATCH_PARENT;
        b.g.b.h.d.a aVar6 = b.g.b.h.d.a.WRAP_CONTENT;
        b.g.b.h.d.a aVar7 = b.g.b.h.d.a.FIXED;
        return (aVar3 == aVar7 || aVar3 == aVar6 || (aVar3 == aVar5 && aVar != aVar6)) || (aVar4 == aVar7 || aVar4 == aVar6 || (aVar4 == aVar5 && aVar2 != aVar6));
    }
}
