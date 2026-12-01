package b.g.b.h;

import b.g.b.h.l.m;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public c D;
    public c E;
    public c F;
    public c G;
    public c H;
    public c I;
    public c J;
    public c K;
    public c[] L;
    public ArrayList<c> M;
    public boolean[] N;
    public a[] O;
    public d P;
    public int Q;
    public int R;
    public float S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public float Z;
    public float a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b.g.b.h.l.c f1233b;
    public Object b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b.g.b.h.l.c f1234c;
    public int c0;
    public String d0;
    public int e0;
    public int f0;
    public float[] g0;
    public d[] h0;
    public d[] i0;
    public int j0;
    public int k0;
    public boolean z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1232a = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b.g.b.h.l.k f1235d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f1236e = null;
    public boolean[] f = {true, true};
    public boolean g = true;
    public boolean h = false;
    public boolean i = false;
    public int j = -1;
    public int k = -1;
    public int l = 0;
    public int m = 0;
    public int[] n = new int[2];
    public int o = 0;
    public int p = 0;
    public float q = 1.0f;
    public int r = 0;
    public int s = 0;
    public float t = 1.0f;
    public int u = -1;
    public float v = 1.0f;
    public int[] w = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    public float x = 0.0f;
    public boolean y = false;
    public boolean A = false;
    public int B = 0;
    public int C = 0;

    public enum a {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public d() {
        c cVar = new c(this, c.a.LEFT);
        this.D = cVar;
        c cVar2 = new c(this, c.a.TOP);
        this.E = cVar2;
        c cVar3 = new c(this, c.a.RIGHT);
        this.F = cVar3;
        c cVar4 = new c(this, c.a.BOTTOM);
        this.G = cVar4;
        c cVar5 = new c(this, c.a.BASELINE);
        this.H = cVar5;
        this.I = new c(this, c.a.CENTER_X);
        this.J = new c(this, c.a.CENTER_Y);
        c cVar6 = new c(this, c.a.CENTER);
        this.K = cVar6;
        this.L = new c[]{cVar, cVar3, cVar2, cVar4, cVar5, cVar6};
        ArrayList<c> arrayList = new ArrayList<>();
        this.M = arrayList;
        this.N = new boolean[2];
        a aVar = a.FIXED;
        this.O = new a[]{aVar, aVar};
        this.P = null;
        this.Q = 0;
        this.R = 0;
        this.S = 0.0f;
        this.T = -1;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.Z = 0.5f;
        this.a0 = 0.5f;
        this.c0 = 0;
        this.d0 = null;
        this.e0 = 0;
        this.f0 = 0;
        this.g0 = new float[]{-1.0f, -1.0f};
        this.h0 = new d[]{null, null};
        this.i0 = new d[]{null, null};
        this.j0 = -1;
        this.k0 = -1;
        arrayList.add(this.D);
        this.M.add(this.E);
        this.M.add(this.F);
        this.M.add(this.G);
        this.M.add(this.I);
        this.M.add(this.J);
        this.M.add(this.K);
        this.M.add(this.H);
    }

    public boolean A() {
        return this.i || (this.E.f1225c && this.G.f1225c);
    }

    public void B() {
        this.D.h();
        this.E.h();
        this.F.h();
        this.G.h();
        this.H.h();
        this.I.h();
        this.J.h();
        this.K.h();
        this.P = null;
        this.x = 0.0f;
        this.Q = 0;
        this.R = 0;
        this.S = 0.0f;
        this.T = -1;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0.5f;
        this.a0 = 0.5f;
        a[] aVarArr = this.O;
        a aVar = a.FIXED;
        aVarArr[0] = aVar;
        aVarArr[1] = aVar;
        this.b0 = null;
        this.c0 = 0;
        this.e0 = 0;
        this.f0 = 0;
        float[] fArr = this.g0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.j = -1;
        this.k = -1;
        int[] iArr = this.w;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.l = 0;
        this.m = 0;
        this.q = 1.0f;
        this.t = 1.0f;
        this.p = Integer.MAX_VALUE;
        this.s = Integer.MAX_VALUE;
        this.o = 0;
        this.r = 0;
        this.u = -1;
        this.v = 1.0f;
        boolean[] zArr = this.f;
        zArr[0] = true;
        zArr[1] = true;
        this.A = false;
        boolean[] zArr2 = this.N;
        zArr2[0] = false;
        zArr2[1] = false;
        this.g = true;
    }

    public void C() {
        this.h = false;
        this.i = false;
        int size = this.M.size();
        for (int i = 0; i < size; i++) {
            c cVar = this.M.get(i);
            cVar.f1225c = false;
            cVar.f1224b = 0;
        }
    }

    public void D(b.g.b.c cVar) {
        this.D.i();
        this.E.i();
        this.F.i();
        this.G.i();
        this.H.i();
        this.K.i();
        this.I.i();
        this.J.i();
    }

    public void E(int i) {
        this.W = i;
        this.y = i > 0;
    }

    public void F(int i, int i2) {
        c cVar = this.D;
        cVar.f1224b = i;
        cVar.f1225c = true;
        c cVar2 = this.F;
        cVar2.f1224b = i2;
        cVar2.f1225c = true;
        this.U = i;
        this.Q = i2 - i;
        this.h = true;
    }

    public void G(int i, int i2) {
        c cVar = this.E;
        cVar.f1224b = i;
        cVar.f1225c = true;
        c cVar2 = this.G;
        cVar2.f1224b = i2;
        cVar2.f1225c = true;
        this.V = i;
        this.R = i2 - i;
        if (this.y) {
            this.H.j(i + this.W);
        }
        this.i = true;
    }

    public void H(int i) {
        this.R = i;
        int i2 = this.Y;
        if (i < i2) {
            this.R = i2;
        }
    }

    public void I(a aVar) {
        this.O[0] = aVar;
    }

    public void J(int i) {
        if (i < 0) {
            i = 0;
        }
        this.Y = i;
    }

    public void K(int i) {
        if (i < 0) {
            i = 0;
        }
        this.X = i;
    }

    public void L(a aVar) {
        this.O[1] = aVar;
    }

    public void M(int i) {
        this.Q = i;
        int i2 = this.X;
        if (i < i2) {
            this.Q = i2;
        }
    }

    public void N(boolean z, boolean z2) {
        int i;
        int i2;
        a aVar = a.FIXED;
        b.g.b.h.l.k kVar = this.f1235d;
        boolean z3 = z & kVar.g;
        m mVar = this.f1236e;
        boolean z4 = z2 & mVar.g;
        int i3 = kVar.h.g;
        int i4 = mVar.h.g;
        int i5 = kVar.i.g;
        int i6 = mVar.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i3 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (z3) {
            this.U = i3;
        }
        if (z4) {
            this.V = i4;
        }
        if (this.c0 == 8) {
            this.Q = 0;
            this.R = 0;
            return;
        }
        if (z3) {
            if (this.O[0] == aVar && i8 < (i2 = this.Q)) {
                i8 = i2;
            }
            this.Q = i8;
            int i10 = this.X;
            if (i8 < i10) {
                this.Q = i10;
            }
        }
        if (z4) {
            if (this.O[1] == aVar && i9 < (i = this.R)) {
                i9 = i;
            }
            this.R = i9;
            int i11 = this.Y;
            if (i9 < i11) {
                this.R = i11;
            }
        }
    }

    public void O(b.g.b.d dVar, boolean z) {
        int i;
        int i2;
        m mVar;
        b.g.b.h.l.k kVar;
        int iO = dVar.o(this.D);
        int iO2 = dVar.o(this.E);
        int iO3 = dVar.o(this.F);
        int iO4 = dVar.o(this.G);
        if (z && (kVar = this.f1235d) != null) {
            b.g.b.h.l.f fVar = kVar.h;
            if (fVar.j) {
                b.g.b.h.l.f fVar2 = kVar.i;
                if (fVar2.j) {
                    iO = fVar.g;
                    iO3 = fVar2.g;
                }
            }
        }
        if (z && (mVar = this.f1236e) != null) {
            b.g.b.h.l.f fVar3 = mVar.h;
            if (fVar3.j) {
                b.g.b.h.l.f fVar4 = mVar.i;
                if (fVar4.j) {
                    iO2 = fVar3.g;
                    iO4 = fVar4.g;
                }
            }
        }
        int i3 = iO4 - iO2;
        if (iO3 - iO < 0 || i3 < 0 || iO == Integer.MIN_VALUE || iO == Integer.MAX_VALUE || iO2 == Integer.MIN_VALUE || iO2 == Integer.MAX_VALUE || iO3 == Integer.MIN_VALUE || iO3 == Integer.MAX_VALUE || iO4 == Integer.MIN_VALUE || iO4 == Integer.MAX_VALUE) {
            iO4 = 0;
            iO = 0;
            iO2 = 0;
            iO3 = 0;
        }
        int i4 = iO3 - iO;
        int i5 = iO4 - iO2;
        this.U = iO;
        this.V = iO2;
        if (this.c0 == 8) {
            this.Q = 0;
            this.R = 0;
            return;
        }
        a[] aVarArr = this.O;
        a aVar = aVarArr[0];
        a aVar2 = a.FIXED;
        if (aVar == aVar2 && i4 < (i2 = this.Q)) {
            i4 = i2;
        }
        if (aVarArr[1] == aVar2 && i5 < (i = this.R)) {
            i5 = i;
        }
        this.Q = i4;
        this.R = i5;
        int i6 = this.Y;
        if (i5 < i6) {
            this.R = i6;
        }
        int i7 = this.X;
        if (i4 < i7) {
            this.Q = i7;
        }
    }

    public void b(e eVar, b.g.b.d dVar, HashSet<d> hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            i.a(eVar, dVar, this);
            hashSet.remove(this);
            d(dVar, eVar.Y(64));
        }
        if (i == 0) {
            HashSet<c> hashSet2 = this.D.f1223a;
            if (hashSet2 != null) {
                Iterator<c> it = hashSet2.iterator();
                while (it.hasNext()) {
                    it.next().f1226d.b(eVar, dVar, hashSet, i, true);
                }
            }
            HashSet<c> hashSet3 = this.F.f1223a;
            if (hashSet3 != null) {
                Iterator<c> it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    it2.next().f1226d.b(eVar, dVar, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet<c> hashSet4 = this.E.f1223a;
        if (hashSet4 != null) {
            Iterator<c> it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                it3.next().f1226d.b(eVar, dVar, hashSet, i, true);
            }
        }
        HashSet<c> hashSet5 = this.G.f1223a;
        if (hashSet5 != null) {
            Iterator<c> it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                it4.next().f1226d.b(eVar, dVar, hashSet, i, true);
            }
        }
        HashSet<c> hashSet6 = this.H.f1223a;
        if (hashSet6 != null) {
            Iterator<c> it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                it5.next().f1226d.b(eVar, dVar, hashSet, i, true);
            }
        }
    }

    public boolean c() {
        return (this instanceof j) || (this instanceof f);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 17441. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public void d(b.g.b.d r54, boolean r55) {
        /*
            Method dump skipped, instruction units count: 1744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b.g.b.h.d.d(b.g.b.d, boolean):void");
    }

    public boolean e() {
        return this.c0 != 8;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0184  */
    /* JADX WARN: Code duplicated, block: B:101:0x0186 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:104:0x018b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0195 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x01ac A[PHI: r5 r6
      0x01ac: PHI (r5v30 int) = (r5v17 int), (r5v17 int), (r5v28 int), (r5v31 int) binds: [B:115:0x01b8, B:116:0x01ba, B:112:0x01a5, B:107:0x0191] A[DONT_GENERATE, DONT_INLINE]
      0x01ac: PHI (r6v50 b.g.b.g) = (r6v34 b.g.b.g), (r6v34 b.g.b.g), (r6v46 b.g.b.g), (r6v51 b.g.b.g) binds: [B:115:0x01b8, B:116:0x01ba, B:112:0x01a5, B:107:0x0191] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:114:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ba A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:161:0x0267  */
    /* JADX WARN: Code duplicated, block: B:162:0x026b  */
    /* JADX WARN: Code duplicated, block: B:202:0x0321  */
    /* JADX WARN: Code duplicated, block: B:204:0x0325  */
    /* JADX WARN: Code duplicated, block: B:210:0x0338  */
    /* JADX WARN: Code duplicated, block: B:212:0x036e  */
    /* JADX WARN: Code duplicated, block: B:220:0x0394  */
    /* JADX WARN: Code duplicated, block: B:228:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:237:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:239:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:261:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:263:0x0402  */
    /* JADX WARN: Code duplicated, block: B:269:0x0411 A[PHI: r2
      0x0411: PHI (r2v18 int) = (r2v17 int), (r2v22 int), (r2v22 int), (r2v22 int) binds: [B:262:0x0400, B:264:0x0406, B:265:0x0408, B:267:0x040c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:272:0x0423  */
    /* JADX WARN: Code duplicated, block: B:274:0x0428  */
    /* JADX WARN: Code duplicated, block: B:275:0x042d  */
    /* JADX WARN: Code duplicated, block: B:277:0x0430  */
    /* JADX WARN: Code duplicated, block: B:278:0x0435  */
    /* JADX WARN: Code duplicated, block: B:289:0x044f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:292:0x0455 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:300:0x046e  */
    /* JADX WARN: Code duplicated, block: B:302:0x047d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:321:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:328:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:331:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0081 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Code duplicated, block: B:38:0x0099  */
    /* JADX WARN: Code duplicated, block: B:40:0x009c  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00de  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:79:0x0100  */
    /* JADX WARN: Code duplicated, block: B:82:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0107  */
    /* JADX WARN: Code duplicated, block: B:84:0x010b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0116  */
    /* JADX WARN: Code duplicated, block: B:88:0x0119  */
    /* JADX WARN: Code duplicated, block: B:90:0x011f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x013f  */
    /* JADX WARN: Code duplicated, block: B:96:0x016f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0173 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0175  */
    public final void f(b.g.b.d dVar, boolean z, boolean z2, boolean z3, boolean z4, b.g.b.g gVar, b.g.b.g gVar2, a aVar, boolean z5, c cVar, c cVar2, int i, int i2, int i3, int i4, float f, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i5, int i6, int i7, int i8, float f2, boolean z11) {
        boolean z12;
        int iMin;
        int i9;
        char c2;
        int i10;
        int i11;
        boolean z13;
        c.a aVar2;
        c.a aVar3;
        b.g.b.g gVarL;
        b.g.b.g gVarL2;
        boolean z14;
        int i12;
        int i13;
        char c3;
        c cVar3;
        b.g.b.g gVar3;
        int i14;
        int i15;
        boolean z15;
        boolean z16;
        int i16;
        boolean z17;
        boolean z18;
        int i17;
        int i18;
        int i19;
        boolean z19;
        boolean z20;
        boolean z21;
        int i20;
        boolean z22;
        boolean z23;
        b.g.b.g gVar4;
        int iMin2;
        int i21;
        b.g.b.g gVar5;
        int i22;
        int i23;
        int iD;
        d dVar2;
        int i24;
        int i25;
        int i26;
        int i27;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        int i28;
        int i29;
        int i30;
        boolean z28;
        boolean z29;
        boolean z30;
        boolean z31;
        boolean z32;
        boolean z33;
        int i31;
        boolean z34;
        int i32;
        int i33 = i7;
        int i34 = i8;
        c.a aVar4 = c.a.BOTTOM;
        b.g.b.g gVarL3 = dVar.l(cVar);
        b.g.b.g gVarL4 = dVar.l(cVar2);
        b.g.b.g gVarL5 = dVar.l(cVar.f);
        b.g.b.g gVarL6 = dVar.l(cVar2.f);
        boolean zG = cVar.g();
        boolean zG2 = cVar2.g();
        boolean zG3 = this.K.g();
        int i35 = zG2 ? (zG ? 1 : 0) + 1 : zG ? 1 : 0;
        if (zG3) {
            i35++;
        }
        int i36 = i35;
        int i37 = z6 ? 3 : i5;
        int iOrdinal = aVar.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal == 2) {
            boolean z35 = i37 != 4;
            z12 = z35;
            if (this.c0 == 8) {
                iMin = 0;
                z12 = false;
            } else {
                iMin = i2;
            }
            if (!z11) {
                if (zG && !zG2 && !zG3) {
                    dVar.e(gVarL3, i);
                } else if (zG && !zG2) {
                    i9 = 8;
                    dVar.d(gVarL3, gVarL5, cVar.d(), 8);
                }
                i9 = 8;
            } else {
                i9 = 8;
            }
            if (!z12) {
                c2 = 3;
                if (i36 != 2 || z6 || (i37 != 1 && i37 != 0)) {
                    if (i33 == -2) {
                        i33 = iMin;
                    }
                    if (i34 == -2) {
                        i34 = iMin;
                    }
                    if (iMin > 0 && i37 != 1) {
                        iMin = 0;
                    }
                    if (i33 > 0) {
                        dVar.f(gVarL4, gVarL3, i33, 8);
                        iMin = Math.max(iMin, i33);
                    }
                    if (i34 > 0) {
                        if (z2 || i37 != 1) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            i10 = 8;
                            dVar.g(gVarL4, gVarL3, i34, 8);
                        } else {
                            i10 = 8;
                        }
                        iMin = Math.min(iMin, i34);
                    } else {
                        i10 = 8;
                    }
                    if (i37 == 1) {
                        if (z2) {
                            dVar.d(gVarL4, gVarL3, iMin, i10);
                        } else {
                            dVar.d(gVarL4, gVarL3, iMin, 5);
                            dVar.g(gVarL4, gVarL3, iMin, i10);
                        }
                    } else if (i37 == 2) {
                        aVar2 = cVar.f1227e;
                        aVar3 = c.a.TOP;
                        if (aVar2 != aVar3 || aVar2 == aVar4) {
                            b.g.b.g gVarL7 = dVar.l(this.P.i(aVar3));
                            gVarL = dVar.l(this.P.i(aVar4));
                            gVarL2 = gVarL7;
                        } else {
                            gVarL2 = dVar.l(this.P.i(c.a.LEFT));
                            gVarL = dVar.l(this.P.i(c.a.RIGHT));
                        }
                        b.g.b.b bVarM = dVar.m();
                        bVarM.d(gVarL4, gVarL3, gVarL, gVarL2, f2);
                        dVar.c(bVarM);
                    } else {
                        i11 = i33;
                        z13 = true;
                    }
                    if (!z11) {
                        i12 = 0;
                        i13 = 1;
                        c3 = 2;
                    } else {
                        if (!z8) {
                            if ((!zG || zG2 || zG3) && (!zG || zG2)) {
                                if (!zG || !zG2) {
                                    gVar3 = gVarL6;
                                    i14 = 0;
                                    if (zG && zG2) {
                                        d dVar3 = cVar.f.f1226d;
                                        d dVar4 = cVar2.f.f1226d;
                                        d dVar5 = this.P;
                                        int i38 = 6;
                                        if (z12) {
                                            if (i37 == 0) {
                                                if (i34 != 0 || i11 != 0) {
                                                    z34 = true;
                                                    z32 = true;
                                                    z33 = false;
                                                    i31 = 5;
                                                    i32 = 5;
                                                } else if (gVarL5.f && gVar3.f) {
                                                    dVar.d(gVarL3, gVarL5, cVar.d(), 8);
                                                    dVar.d(gVarL4, gVar3, -cVar2.d(), 8);
                                                    return;
                                                } else {
                                                    z34 = false;
                                                    z32 = false;
                                                    z33 = true;
                                                    i31 = 8;
                                                    i32 = 8;
                                                }
                                                if ((dVar3 instanceof b.g.b.h.a) || (dVar4 instanceof b.g.b.h.a)) {
                                                    z31 = z34;
                                                    i30 = i31;
                                                    z15 = true;
                                                    z30 = z33;
                                                    z29 = z32;
                                                    i15 = i37;
                                                    z28 = z31;
                                                    i28 = 4;
                                                } else {
                                                    i28 = i32;
                                                    z15 = true;
                                                    i30 = i31;
                                                    z30 = z33;
                                                    z29 = z32;
                                                    i15 = i37;
                                                    z28 = z34;
                                                }
                                                z18 = z29;
                                                i18 = i30;
                                                z19 = z28;
                                                z17 = z30;
                                                i19 = i28;
                                                i17 = 6;
                                            } else if (i37 == 1) {
                                                z31 = true;
                                                z32 = true;
                                                z33 = false;
                                                i31 = 8;
                                                i30 = i31;
                                                z15 = true;
                                                z30 = z33;
                                                z29 = z32;
                                                i15 = i37;
                                                z28 = z31;
                                                i28 = 4;
                                                z18 = z29;
                                                i18 = i30;
                                                z19 = z28;
                                                z17 = z30;
                                                i19 = i28;
                                                i17 = 6;
                                            } else {
                                                if (i37 == 3) {
                                                    i15 = i37;
                                                    if (this.u == -1) {
                                                        if (z9) {
                                                            i17 = z2 ? 5 : 4;
                                                        } else {
                                                            i17 = 8;
                                                        }
                                                        gVar2 = gVar2;
                                                        z15 = true;
                                                        z19 = true;
                                                        i19 = 5;
                                                        z17 = true;
                                                        i18 = 8;
                                                        z18 = true;
                                                    } else if (z6) {
                                                        if (i6 != 2) {
                                                            z15 = true;
                                                            if (i6 != 1) {
                                                                z27 = false;
                                                            }
                                                            if (z27) {
                                                                i28 = 4;
                                                                i29 = 5;
                                                            } else {
                                                                i28 = 5;
                                                                i29 = 8;
                                                            }
                                                            i30 = i29;
                                                            z28 = z15;
                                                            z29 = z28;
                                                            z30 = z29;
                                                            z18 = z29;
                                                            i18 = i30;
                                                            z19 = z28;
                                                            z17 = z30;
                                                            i19 = i28;
                                                            i17 = 6;
                                                        } else {
                                                            z15 = true;
                                                        }
                                                        z27 = z15;
                                                        if (z27) {
                                                            i28 = 5;
                                                            i29 = 8;
                                                        } else {
                                                            i28 = 4;
                                                            i29 = 5;
                                                        }
                                                        i30 = i29;
                                                        z28 = z15;
                                                        z29 = z28;
                                                        z30 = z29;
                                                        z18 = z29;
                                                        i18 = i30;
                                                        z19 = z28;
                                                        z17 = z30;
                                                        i19 = i28;
                                                        i17 = 6;
                                                    } else {
                                                        z15 = true;
                                                        if (i34 > 0) {
                                                            z24 = true;
                                                            z25 = true;
                                                            z26 = true;
                                                            i19 = 5;
                                                        } else if (i34 != 0 || i11 != 0) {
                                                            z24 = true;
                                                            z25 = true;
                                                            z26 = true;
                                                        } else if (z9) {
                                                            i16 = (dVar3 == dVar5 || dVar4 == dVar5) ? 5 : 4;
                                                            z16 = true;
                                                        } else {
                                                            z24 = true;
                                                            z25 = true;
                                                            z26 = true;
                                                            i19 = 8;
                                                        }
                                                        z18 = z25;
                                                        z17 = z26;
                                                        i18 = 5;
                                                        z19 = z24;
                                                        i17 = 6;
                                                    }
                                                } else {
                                                    i15 = i37;
                                                    z15 = true;
                                                    z24 = false;
                                                    z25 = false;
                                                    z26 = false;
                                                }
                                                i19 = 4;
                                                z18 = z25;
                                                z17 = z26;
                                                i18 = 5;
                                                z19 = z24;
                                                i17 = 6;
                                            }
                                            if (z18 || gVarL5 != gVar3 || dVar3 == dVar5) {
                                                z20 = z15;
                                            } else {
                                                z20 = false;
                                                z18 = false;
                                            }
                                            if (z19) {
                                                if (z12 && !z7 && !z9 && gVarL5 == gVar && gVar3 == gVar2) {
                                                    z22 = false;
                                                    i27 = 8;
                                                    z20 = false;
                                                    i26 = 8;
                                                } else {
                                                    z22 = z2;
                                                    i26 = i18;
                                                    i27 = i17;
                                                }
                                                i20 = 4;
                                                z21 = true;
                                                dVar.b(gVarL3, gVarL5, cVar.d(), f, gVar3, gVarL4, cVar2.d(), i27);
                                                z23 = z20;
                                                i18 = i26;
                                            } else {
                                                z21 = z15;
                                                i20 = 4;
                                                z22 = z2;
                                                z23 = z20;
                                            }
                                            if (this.c0 != 8 && !cVar2.f()) {
                                                return;
                                            }
                                            gVar4 = gVar3;
                                            if (z18) {
                                                if (z22 || gVarL5 == gVar4 || z12 || !((dVar3 instanceof b.g.b.h.a) || (dVar4 instanceof b.g.b.h.a))) {
                                                    i25 = i18;
                                                } else {
                                                    i25 = 6;
                                                }
                                                dVar.f(gVarL3, gVarL5, cVar.d(), i25);
                                                dVar.g(gVarL4, gVar4, -cVar2.d(), i25);
                                                i18 = i25;
                                            }
                                            if (z22 || !z10 || (dVar3 instanceof b.g.b.h.a) || (dVar4 instanceof b.g.b.h.a)) {
                                                iMin2 = i19;
                                                i21 = i18;
                                            } else {
                                                iMin2 = 6;
                                                i21 = 6;
                                                z23 = z21;
                                            }
                                            if (z23) {
                                                if (z17 || (z9 && !z3)) {
                                                    dVar2 = dVar5;
                                                } else {
                                                    dVar2 = dVar5;
                                                    if (dVar3 != dVar2 && dVar4 != dVar2) {
                                                        i38 = iMin2;
                                                    }
                                                    if ((dVar3 instanceof f) || (dVar4 instanceof f)) {
                                                        i38 = 5;
                                                    }
                                                    if ((dVar3 instanceof b.g.b.h.a) || (dVar4 instanceof b.g.b.h.a)) {
                                                        i38 = 5;
                                                    }
                                                    iMin2 = Math.max(z9 ? 5 : i38, iMin2);
                                                }
                                                if (z22) {
                                                    iMin2 = Math.min(i21, iMin2);
                                                    if (z6 || z9 || !(dVar3 == dVar2 || dVar4 == dVar2)) {
                                                        i24 = iMin2;
                                                    } else {
                                                        i24 = i20;
                                                    }
                                                } else {
                                                    i24 = iMin2;
                                                }
                                                dVar.d(gVarL3, gVarL5, cVar.d(), i24);
                                                dVar.d(gVarL4, gVar4, -cVar2.d(), i24);
                                            }
                                            if (z22) {
                                                gVar5 = gVarL4;
                                                if (gVar == gVarL5) {
                                                    iD = cVar.d();
                                                } else {
                                                    iD = 0;
                                                }
                                                if (gVarL5 != gVar) {
                                                    dVar.f(gVarL3, gVar, iD, 5);
                                                }
                                            } else {
                                                gVar5 = gVarL4;
                                            }
                                            if (!z22 && z12 && i3 == 0 && i11 == 0) {
                                                if (z12 && i15 == 3) {
                                                    i23 = 8;
                                                    i22 = 0;
                                                } else {
                                                    i22 = 0;
                                                    i23 = 5;
                                                }
                                                dVar.f(gVar5, gVarL3, i22, i23);
                                            } else {
                                                i22 = 0;
                                            }
                                        } else {
                                            i15 = i37;
                                            z15 = true;
                                            if (gVarL5.f && gVar3.f) {
                                                dVar.b(gVarL3, gVarL5, cVar.d(), f, gVar3, gVarL4, cVar2.d(), 8);
                                                if (z2 && z13) {
                                                    int iD2 = cVar2.f != null ? cVar2.d() : 0;
                                                    if (gVar3 != gVar2) {
                                                        dVar.f(gVar2, gVarL4, iD2, 5);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            z16 = false;
                                            i16 = 5;
                                        }
                                        z17 = z16;
                                        z18 = z15;
                                        i17 = 6;
                                        i18 = i16;
                                        i19 = 4;
                                        z19 = z18;
                                        if (z18) {
                                            z20 = z15;
                                        } else {
                                            z20 = z15;
                                        }
                                        if (z19) {
                                            if (z12) {
                                                z22 = z2;
                                                i26 = i18;
                                                i27 = i17;
                                            } else {
                                                z22 = z2;
                                                i26 = i18;
                                                i27 = i17;
                                            }
                                            i20 = 4;
                                            z21 = true;
                                            dVar.b(gVarL3, gVarL5, cVar.d(), f, gVar3, gVarL4, cVar2.d(), i27);
                                            z23 = z20;
                                            i18 = i26;
                                        } else {
                                            z21 = z15;
                                            i20 = 4;
                                            z22 = z2;
                                            z23 = z20;
                                        }
                                        if (this.c0 != 8) {
                                        }
                                        gVar4 = gVar3;
                                        if (z18) {
                                            if (z22) {
                                                i25 = i18;
                                            } else {
                                                i25 = i18;
                                            }
                                            dVar.f(gVarL3, gVarL5, cVar.d(), i25);
                                            dVar.g(gVarL4, gVar4, -cVar2.d(), i25);
                                            i18 = i25;
                                        }
                                        if (z22) {
                                            iMin2 = i19;
                                            i21 = i18;
                                        } else {
                                            iMin2 = i19;
                                            i21 = i18;
                                        }
                                        if (z23) {
                                            if (z17) {
                                                dVar2 = dVar5;
                                            } else {
                                                dVar2 = dVar5;
                                            }
                                            if (z22) {
                                                iMin2 = Math.min(i21, iMin2);
                                                if (z6) {
                                                    i24 = iMin2;
                                                } else {
                                                    i24 = iMin2;
                                                }
                                            } else {
                                                i24 = iMin2;
                                            }
                                            dVar.d(gVarL3, gVarL5, cVar.d(), i24);
                                            dVar.d(gVarL4, gVar4, -cVar2.d(), i24);
                                        }
                                        if (z22) {
                                            gVar5 = gVarL4;
                                            if (gVar == gVarL5) {
                                                iD = cVar.d();
                                            } else {
                                                iD = 0;
                                            }
                                            if (gVarL5 != gVar) {
                                                dVar.f(gVarL3, gVar, iD, 5);
                                            }
                                        } else {
                                            gVar5 = gVarL4;
                                        }
                                        if (!z22) {
                                            i22 = 0;
                                        } else {
                                            i22 = 0;
                                        }
                                    }
                                    if (z22 || !z13) {
                                        return;
                                    }
                                    int iD3 = cVar2.f != null ? cVar2.d() : i22;
                                    if (gVar4 != gVar2) {
                                        dVar.f(gVar2, gVar5, iD3, 5);
                                        return;
                                    }
                                    return;
                                }
                                dVar.d(gVarL4, gVar3, -cVar2.d(), 8);
                                if (z2) {
                                    gVar3 = gVarL6;
                                    i14 = 0;
                                    dVar.f(gVarL3, gVar, 0, 5);
                                }
                                i22 = i14;
                                gVar4 = gVar3;
                                gVar5 = gVarL4;
                                z13 = z13;
                                z22 = z2;
                                if (z22) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            gVar3 = gVarL6;
                            gVar3 = gVarL6;
                            i14 = 0;
                            i22 = i14;
                            gVar4 = gVar3;
                            gVar5 = gVarL4;
                            z13 = z13;
                            z22 = z2;
                            if (z22) {
                                return;
                            } else {
                                return;
                            }
                        }
                        i12 = 0;
                        c3 = 2;
                        i13 = 1;
                    }
                    if (i36 >= c3 && z2 && z13) {
                        dVar.f(gVarL3, gVar, i12, 8);
                        int i39 = (z || this.H.f == null) ? i13 : i12;
                        if (!z && (cVar3 = this.H.f) != null) {
                            d dVar6 = cVar3.f1226d;
                            if (dVar6.S != 0.0f) {
                                a[] aVarArr = dVar6.O;
                                a aVar5 = aVarArr[i12];
                                a aVar6 = a.MATCH_CONSTRAINT;
                                if (aVar5 == aVar6 && aVarArr[i13] == aVar6) {
                                    i39 = i13;
                                } else {
                                    i39 = i12;
                                }
                            } else {
                                i39 = i12;
                            }
                        }
                        if (i39 != 0) {
                            dVar.f(gVar2, gVarL4, i12, 8);
                            return;
                        }
                        return;
                    }
                    return;
                }
                int iMax = Math.max(i33, iMin);
                if (i34 > 0) {
                    iMax = Math.min(i34, iMax);
                }
                dVar.d(gVarL4, gVarL3, iMax, 8);
                z13 = z4;
                i11 = i33;
                z12 = false;
                if (!z11) {
                    i12 = 0;
                    i13 = 1;
                    c3 = 2;
                } else {
                    if (!z8) {
                        if (zG) {
                            if (!zG) {
                                gVar3 = gVarL6;
                                i14 = 0;
                                if (zG) {
                                    i22 = i14;
                                    gVar4 = gVar3;
                                    gVar5 = gVarL4;
                                    z13 = z13;
                                    z22 = z2;
                                } else {
                                    i22 = i14;
                                    gVar4 = gVar3;
                                    gVar5 = gVarL4;
                                    z13 = z13;
                                    z22 = z2;
                                }
                            } else {
                                gVar3 = gVarL6;
                                i14 = 0;
                                if (zG) {
                                    i22 = i14;
                                    gVar4 = gVar3;
                                    gVar5 = gVarL4;
                                    z13 = z13;
                                    z22 = z2;
                                } else {
                                    i22 = i14;
                                    gVar4 = gVar3;
                                    gVar5 = gVarL4;
                                    z13 = z13;
                                    z22 = z2;
                                }
                            }
                        } else if (!zG) {
                            gVar3 = gVarL6;
                            i14 = 0;
                            if (zG) {
                                i22 = i14;
                                gVar4 = gVar3;
                                gVar5 = gVarL4;
                                z13 = z13;
                                z22 = z2;
                            } else {
                                i22 = i14;
                                gVar4 = gVar3;
                                gVar5 = gVarL4;
                                z13 = z13;
                                z22 = z2;
                            }
                        } else {
                            gVar3 = gVarL6;
                            i14 = 0;
                            if (zG) {
                                i22 = i14;
                                gVar4 = gVar3;
                                gVar5 = gVarL4;
                                z13 = z13;
                                z22 = z2;
                            } else {
                                i22 = i14;
                                gVar4 = gVar3;
                                gVar5 = gVarL4;
                                z13 = z13;
                                z22 = z2;
                            }
                        }
                        if (z22) {
                            return;
                        } else {
                            return;
                        }
                    }
                    i12 = 0;
                    c3 = 2;
                    i13 = 1;
                }
                if (i36 >= c3) {
                }
            }
            if (z5) {
                dVar.d(gVarL4, gVarL3, 0, 3);
                if (i3 > 0) {
                    dVar.f(gVarL4, gVarL3, i3, i9);
                }
                if (i4 < Integer.MAX_VALUE) {
                    dVar.g(gVarL4, gVarL3, i4, i9);
                }
            } else {
                dVar.d(gVarL4, gVarL3, iMin, i9);
            }
            c2 = 3;
            z13 = z4;
            i11 = i33;
            if (!z11) {
                i12 = 0;
                i13 = 1;
                c3 = 2;
            } else {
                if (!z8) {
                    if (zG) {
                        if (!zG) {
                            gVar3 = gVarL6;
                            i14 = 0;
                            if (zG) {
                                i22 = i14;
                                gVar4 = gVar3;
                                gVar5 = gVarL4;
                                z13 = z13;
                                z22 = z2;
                            } else {
                                i22 = i14;
                                gVar4 = gVar3;
                                gVar5 = gVarL4;
                                z13 = z13;
                                z22 = z2;
                            }
                        } else {
                            gVar3 = gVarL6;
                            i14 = 0;
                            if (zG) {
                                i22 = i14;
                                gVar4 = gVar3;
                                gVar5 = gVarL4;
                                z13 = z13;
                                z22 = z2;
                            } else {
                                i22 = i14;
                                gVar4 = gVar3;
                                gVar5 = gVarL4;
                                z13 = z13;
                                z22 = z2;
                            }
                        }
                    } else if (!zG) {
                        gVar3 = gVarL6;
                        i14 = 0;
                        if (zG) {
                            i22 = i14;
                            gVar4 = gVar3;
                            gVar5 = gVarL4;
                            z13 = z13;
                            z22 = z2;
                        } else {
                            i22 = i14;
                            gVar4 = gVar3;
                            gVar5 = gVarL4;
                            z13 = z13;
                            z22 = z2;
                        }
                    } else {
                        gVar3 = gVarL6;
                        i14 = 0;
                        if (zG) {
                            i22 = i14;
                            gVar4 = gVar3;
                            gVar5 = gVarL4;
                            z13 = z13;
                            z22 = z2;
                        } else {
                            i22 = i14;
                            gVar4 = gVar3;
                            gVar5 = gVarL4;
                            z13 = z13;
                            z22 = z2;
                        }
                    }
                    if (z22) {
                        return;
                    } else {
                        return;
                    }
                }
                i12 = 0;
                c3 = 2;
                i13 = 1;
            }
            if (i36 >= c3) {
            }
        }
        z12 = z35;
        if (this.c0 == 8) {
            iMin = 0;
            z12 = false;
        } else {
            iMin = i2;
        }
        if (!z11) {
            i9 = 8;
        } else if (zG) {
            if (zG) {
                i9 = 8;
            } else {
                i9 = 8;
            }
        } else if (zG) {
            i9 = 8;
        } else {
            i9 = 8;
        }
        if (!z12) {
            c2 = 3;
            if (i36 != 2) {
                if (i33 == -2) {
                    i33 = iMin;
                }
                if (i34 == -2) {
                    i34 = iMin;
                }
                if (iMin > 0) {
                    iMin = 0;
                }
                if (i33 > 0) {
                    dVar.f(gVarL4, gVarL3, i33, 8);
                    iMin = Math.max(iMin, i33);
                }
                if (i34 > 0) {
                    if (z2) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    if (z14) {
                        i10 = 8;
                        dVar.g(gVarL4, gVarL3, i34, 8);
                    } else {
                        i10 = 8;
                    }
                    iMin = Math.min(iMin, i34);
                } else {
                    i10 = 8;
                }
                if (i37 == 1) {
                    if (z2) {
                        dVar.d(gVarL4, gVarL3, iMin, i10);
                    } else {
                        dVar.d(gVarL4, gVarL3, iMin, 5);
                        dVar.g(gVarL4, gVarL3, iMin, i10);
                    }
                } else if (i37 == 2) {
                    aVar2 = cVar.f1227e;
                    aVar3 = c.a.TOP;
                    if (aVar2 != aVar3) {
                        b.g.b.g gVarL8 = dVar.l(this.P.i(aVar3));
                        gVarL = dVar.l(this.P.i(aVar4));
                        gVarL2 = gVarL8;
                    } else {
                        b.g.b.g gVarL9 = dVar.l(this.P.i(aVar3));
                        gVarL = dVar.l(this.P.i(aVar4));
                        gVarL2 = gVarL9;
                    }
                    b.g.b.b bVarM2 = dVar.m();
                    bVarM2.d(gVarL4, gVarL3, gVarL, gVarL2, f2);
                    dVar.c(bVarM2);
                    z13 = z4;
                    i11 = i33;
                    z12 = false;
                } else {
                    i11 = i33;
                    z13 = true;
                }
            } else {
                if (i33 == -2) {
                    i33 = iMin;
                }
                if (i34 == -2) {
                    i34 = iMin;
                }
                if (iMin > 0) {
                    iMin = 0;
                }
                if (i33 > 0) {
                    dVar.f(gVarL4, gVarL3, i33, 8);
                    iMin = Math.max(iMin, i33);
                }
                if (i34 > 0) {
                    if (z2) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    if (z14) {
                        i10 = 8;
                        dVar.g(gVarL4, gVarL3, i34, 8);
                    } else {
                        i10 = 8;
                    }
                    iMin = Math.min(iMin, i34);
                } else {
                    i10 = 8;
                }
                if (i37 == 1) {
                    if (z2) {
                        dVar.d(gVarL4, gVarL3, iMin, i10);
                    } else {
                        dVar.d(gVarL4, gVarL3, iMin, 5);
                        dVar.g(gVarL4, gVarL3, iMin, i10);
                    }
                } else if (i37 == 2) {
                    aVar2 = cVar.f1227e;
                    aVar3 = c.a.TOP;
                    if (aVar2 != aVar3) {
                        b.g.b.g gVarL10 = dVar.l(this.P.i(aVar3));
                        gVarL = dVar.l(this.P.i(aVar4));
                        gVarL2 = gVarL10;
                    } else {
                        b.g.b.g gVarL11 = dVar.l(this.P.i(aVar3));
                        gVarL = dVar.l(this.P.i(aVar4));
                        gVarL2 = gVarL11;
                    }
                    b.g.b.b bVarM3 = dVar.m();
                    bVarM3.d(gVarL4, gVarL3, gVarL, gVarL2, f2);
                    dVar.c(bVarM3);
                    z13 = z4;
                    i11 = i33;
                    z12 = false;
                } else {
                    i11 = i33;
                    z13 = true;
                }
            }
            if (!z11) {
                i12 = 0;
                i13 = 1;
                c3 = 2;
            } else {
                if (!z8) {
                    if (zG) {
                        if (!zG) {
                            gVar3 = gVarL6;
                            i14 = 0;
                            if (zG) {
                                i22 = i14;
                                gVar4 = gVar3;
                                gVar5 = gVarL4;
                                z13 = z13;
                                z22 = z2;
                            } else {
                                i22 = i14;
                                gVar4 = gVar3;
                                gVar5 = gVarL4;
                                z13 = z13;
                                z22 = z2;
                            }
                        } else {
                            gVar3 = gVarL6;
                            i14 = 0;
                            if (zG) {
                                i22 = i14;
                                gVar4 = gVar3;
                                gVar5 = gVarL4;
                                z13 = z13;
                                z22 = z2;
                            } else {
                                i22 = i14;
                                gVar4 = gVar3;
                                gVar5 = gVarL4;
                                z13 = z13;
                                z22 = z2;
                            }
                        }
                    } else if (!zG) {
                        gVar3 = gVarL6;
                        i14 = 0;
                        if (zG) {
                            i22 = i14;
                            gVar4 = gVar3;
                            gVar5 = gVarL4;
                            z13 = z13;
                            z22 = z2;
                        } else {
                            i22 = i14;
                            gVar4 = gVar3;
                            gVar5 = gVarL4;
                            z13 = z13;
                            z22 = z2;
                        }
                    } else {
                        gVar3 = gVarL6;
                        i14 = 0;
                        if (zG) {
                            i22 = i14;
                            gVar4 = gVar3;
                            gVar5 = gVarL4;
                            z13 = z13;
                            z22 = z2;
                        } else {
                            i22 = i14;
                            gVar4 = gVar3;
                            gVar5 = gVarL4;
                            z13 = z13;
                            z22 = z2;
                        }
                    }
                    if (z22) {
                        return;
                    } else {
                        return;
                    }
                }
                i12 = 0;
                c3 = 2;
                i13 = 1;
            }
            if (i36 >= c3) {
            }
        }
        if (z5) {
            dVar.d(gVarL4, gVarL3, 0, 3);
            if (i3 > 0) {
                dVar.f(gVarL4, gVarL3, i3, i9);
            }
            if (i4 < Integer.MAX_VALUE) {
                dVar.g(gVarL4, gVarL3, i4, i9);
            }
        } else {
            dVar.d(gVarL4, gVarL3, iMin, i9);
        }
        c2 = 3;
        z13 = z4;
        i11 = i33;
        if (!z11) {
            i12 = 0;
            i13 = 1;
            c3 = 2;
        } else {
            if (!z8) {
                if (zG) {
                    if (!zG) {
                        gVar3 = gVarL6;
                        i14 = 0;
                        if (zG) {
                            i22 = i14;
                            gVar4 = gVar3;
                            gVar5 = gVarL4;
                            z13 = z13;
                            z22 = z2;
                        } else {
                            i22 = i14;
                            gVar4 = gVar3;
                            gVar5 = gVarL4;
                            z13 = z13;
                            z22 = z2;
                        }
                    } else {
                        gVar3 = gVarL6;
                        i14 = 0;
                        if (zG) {
                            i22 = i14;
                            gVar4 = gVar3;
                            gVar5 = gVarL4;
                            z13 = z13;
                            z22 = z2;
                        } else {
                            i22 = i14;
                            gVar4 = gVar3;
                            gVar5 = gVarL4;
                            z13 = z13;
                            z22 = z2;
                        }
                    }
                } else if (!zG) {
                    gVar3 = gVarL6;
                    i14 = 0;
                    if (zG) {
                        i22 = i14;
                        gVar4 = gVar3;
                        gVar5 = gVarL4;
                        z13 = z13;
                        z22 = z2;
                    } else {
                        i22 = i14;
                        gVar4 = gVar3;
                        gVar5 = gVarL4;
                        z13 = z13;
                        z22 = z2;
                    }
                } else {
                    gVar3 = gVarL6;
                    i14 = 0;
                    if (zG) {
                        i22 = i14;
                        gVar4 = gVar3;
                        gVar5 = gVarL4;
                        z13 = z13;
                        z22 = z2;
                    } else {
                        i22 = i14;
                        gVar4 = gVar3;
                        gVar5 = gVarL4;
                        z13 = z13;
                        z22 = z2;
                    }
                }
                if (z22) {
                    return;
                } else {
                    return;
                }
            }
            i12 = 0;
            c3 = 2;
            i13 = 1;
        }
        if (i36 >= c3) {
        }
    }

    public void g(b.g.b.d dVar) {
        dVar.l(this.D);
        dVar.l(this.E);
        dVar.l(this.F);
        dVar.l(this.G);
        if (this.W > 0) {
            dVar.l(this.H);
        }
    }

    public void h() {
        if (this.f1235d == null) {
            this.f1235d = new b.g.b.h.l.k(this);
        }
        if (this.f1236e == null) {
            this.f1236e = new m(this);
        }
    }

    public c i(c.a aVar) {
        switch (aVar) {
            case NONE:
                return null;
            case LEFT:
                return this.D;
            case TOP:
                return this.E;
            case RIGHT:
                return this.F;
            case BOTTOM:
                return this.G;
            case BASELINE:
                return this.H;
            case CENTER:
                return this.K;
            case CENTER_X:
                return this.I;
            case CENTER_Y:
                return this.J;
            default:
                throw new AssertionError(aVar.name());
        }
    }

    public int j() {
        return t() + this.R;
    }

    public a k(int i) {
        if (i == 0) {
            return m();
        }
        if (i == 1) {
            return q();
        }
        return null;
    }

    public int l() {
        if (this.c0 == 8) {
            return 0;
        }
        return this.R;
    }

    public a m() {
        return this.O[0];
    }

    public d n(int i) {
        c cVar;
        c cVar2;
        if (i != 0) {
            if (i == 1 && (cVar2 = (cVar = this.G).f) != null && cVar2.f == cVar) {
                return cVar2.f1226d;
            }
            return null;
        }
        c cVar3 = this.F;
        c cVar4 = cVar3.f;
        if (cVar4 == null || cVar4.f != cVar3) {
            return null;
        }
        return cVar4.f1226d;
    }

    public d o(int i) {
        c cVar;
        c cVar2;
        if (i != 0) {
            if (i == 1 && (cVar2 = (cVar = this.E).f) != null && cVar2.f == cVar) {
                return cVar2.f1226d;
            }
            return null;
        }
        c cVar3 = this.D;
        c cVar4 = cVar3.f;
        if (cVar4 == null || cVar4.f != cVar3) {
            return null;
        }
        return cVar4.f1226d;
    }

    public int p() {
        return s() + this.Q;
    }

    public a q() {
        return this.O[1];
    }

    public int r() {
        if (this.c0 == 8) {
            return 0;
        }
        return this.Q;
    }

    public int s() {
        d dVar = this.P;
        return (dVar == null || !(dVar instanceof e)) ? this.U : ((e) dVar).r0 + this.U;
    }

    public int t() {
        d dVar = this.P;
        return (dVar == null || !(dVar instanceof e)) ? this.V : ((e) dVar).s0 + this.V;
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("");
        sbJ.append(this.d0 != null ? c.a.a.a.a.f(c.a.a.a.a.j("id: "), this.d0, " ") : "");
        sbJ.append("(");
        sbJ.append(this.U);
        sbJ.append(", ");
        sbJ.append(this.V);
        sbJ.append(") - (");
        sbJ.append(this.Q);
        sbJ.append(" x ");
        sbJ.append(this.R);
        sbJ.append(")");
        return sbJ.toString();
    }

    public boolean u(int i) {
        if (i == 0) {
            return (this.D.f != null ? 1 : 0) + (this.F.f != null ? 1 : 0) < 2;
        }
        return ((this.E.f != null ? 1 : 0) + (this.G.f != null ? 1 : 0)) + (this.H.f != null ? 1 : 0) < 2;
    }

    public final boolean v(int i) {
        int i2 = i * 2;
        c[] cVarArr = this.L;
        if (cVarArr[i2].f != null && cVarArr[i2].f.f != cVarArr[i2]) {
            int i3 = i2 + 1;
            if (cVarArr[i3].f != null && cVarArr[i3].f.f == cVarArr[i3]) {
                return true;
            }
        }
        return false;
    }

    public boolean w() {
        c cVar = this.D;
        c cVar2 = cVar.f;
        if (cVar2 != null && cVar2.f == cVar) {
            return true;
        }
        c cVar3 = this.F;
        c cVar4 = cVar3.f;
        return cVar4 != null && cVar4.f == cVar3;
    }

    public boolean x() {
        c cVar = this.E;
        c cVar2 = cVar.f;
        if (cVar2 != null && cVar2.f == cVar) {
            return true;
        }
        c cVar3 = this.G;
        c cVar4 = cVar3.f;
        return cVar4 != null && cVar4.f == cVar3;
    }

    public boolean y() {
        return this.g && this.c0 != 8;
    }

    public boolean z() {
        return this.h || (this.D.f1225c && this.F.f1225c);
    }
}
