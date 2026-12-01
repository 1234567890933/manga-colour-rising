package b.g.b;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static boolean p = false;
    public static int q = 1000;
    public static long r;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f1202c;
    public b[] f;
    public final c l;
    public a o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1200a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1201b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1203d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1204e = 32;
    public boolean g = false;
    public boolean[] h = new boolean[32];
    public int i = 1;
    public int j = 0;
    public int k = 32;
    public g[] m = new g[q];
    public int n = 0;

    public interface a {
        void a(g gVar);

        g b(d dVar, boolean[] zArr);

        void clear();

        boolean isEmpty();
    }

    public d() {
        this.f = null;
        this.f = new b[32];
        t();
        c cVar = new c();
        this.l = cVar;
        this.f1202c = new f(cVar);
        this.o = new b(cVar);
    }

    public final g a(g.a aVar, String str) {
        g gVarA = this.l.f1198c.a();
        if (gVarA == null) {
            gVarA = new g(aVar);
        } else {
            gVarA.c();
        }
        gVarA.i = aVar;
        int i = this.n;
        int i2 = q;
        if (i >= i2) {
            int i3 = i2 * 2;
            q = i3;
            this.m = (g[]) Arrays.copyOf(this.m, i3);
        }
        g[] gVarArr = this.m;
        int i4 = this.n;
        this.n = i4 + 1;
        gVarArr[i4] = gVarA;
        return gVarA;
    }

    public void b(g gVar, g gVar2, int i, float f, g gVar3, g gVar4, int i2, int i3) {
        int i4;
        float f2;
        b bVarM = m();
        if (gVar2 == gVar3) {
            bVarM.f1194d.g(gVar, 1.0f);
            bVarM.f1194d.g(gVar4, 1.0f);
            bVarM.f1194d.g(gVar2, -2.0f);
        } else if (f == 0.5f) {
            bVarM.f1194d.g(gVar, 1.0f);
            bVarM.f1194d.g(gVar2, -1.0f);
            bVarM.f1194d.g(gVar3, -1.0f);
            bVarM.f1194d.g(gVar4, 1.0f);
            if (i > 0 || i2 > 0) {
                i4 = (-i) + i2;
                f2 = i4;
                bVarM.f1192b = f2;
            }
        } else if (f <= 0.0f) {
            bVarM.f1194d.g(gVar, -1.0f);
            bVarM.f1194d.g(gVar2, 1.0f);
            f2 = i;
            bVarM.f1192b = f2;
        } else if (f >= 1.0f) {
            bVarM.f1194d.g(gVar4, -1.0f);
            bVarM.f1194d.g(gVar3, 1.0f);
            i4 = -i2;
            f2 = i4;
            bVarM.f1192b = f2;
        } else {
            float f3 = 1.0f - f;
            bVarM.f1194d.g(gVar, f3 * 1.0f);
            bVarM.f1194d.g(gVar2, f3 * (-1.0f));
            bVarM.f1194d.g(gVar3, (-1.0f) * f);
            bVarM.f1194d.g(gVar4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                bVarM.f1192b = (i2 * f) + ((-i) * f3);
            }
        }
        if (i3 != 8) {
            bVarM.c(this, i3);
        }
        c(bVarM);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0199  */
    public void c(b bVar) {
        boolean z;
        boolean z2;
        boolean z3;
        g gVarI;
        g.a aVar = g.a.UNRESTRICTED;
        boolean z4 = true;
        if (this.j + 1 >= this.k || this.i + 1 >= this.f1204e) {
            p();
        }
        if (bVar.f1195e) {
            z = false;
        } else {
            if (this.f.length != 0) {
                boolean z5 = false;
                while (!z5) {
                    int iE = bVar.f1194d.e();
                    for (int i = 0; i < iE; i++) {
                        g gVarI2 = bVar.f1194d.i(i);
                        if (gVarI2.f1211c != -1 || gVarI2.f) {
                            bVar.f1193c.add(gVarI2);
                        }
                    }
                    int size = bVar.f1193c.size();
                    if (size > 0) {
                        for (int i2 = 0; i2 < size; i2++) {
                            g gVar = bVar.f1193c.get(i2);
                            if (gVar.f) {
                                bVar.k(this, gVar, true);
                            } else {
                                bVar.l(this, this.f[gVar.f1211c], true);
                            }
                        }
                        bVar.f1193c.clear();
                    } else {
                        z5 = true;
                    }
                }
                if (bVar.f1191a != null && bVar.f1194d.e() == 0) {
                    bVar.f1195e = true;
                    this.f1200a = true;
                }
            }
            if (bVar.isEmpty()) {
                return;
            }
            float f = bVar.f1192b;
            if (f < 0.0f) {
                bVar.f1192b = f * (-1.0f);
                bVar.f1194d.k();
            }
            int iE2 = bVar.f1194d.e();
            float f2 = 0.0f;
            float f3 = 0.0f;
            g gVar2 = null;
            g gVar3 = null;
            boolean zH = false;
            boolean zH2 = false;
            for (int i3 = 0; i3 < iE2; i3++) {
                float fA = bVar.f1194d.a(i3);
                g gVarI3 = bVar.f1194d.i(i3);
                if (gVarI3.i == aVar) {
                    if (gVar2 == null || f2 > fA) {
                        zH = bVar.h(gVarI3);
                    } else if (!zH && bVar.h(gVarI3)) {
                        zH = true;
                    }
                    f2 = fA;
                    gVar2 = gVarI3;
                } else if (gVar2 == null && fA < 0.0f) {
                    if (gVar3 == null || f3 > fA) {
                        zH2 = bVar.h(gVarI3);
                    } else if (!zH2 && bVar.h(gVarI3)) {
                        zH2 = true;
                    }
                    f3 = fA;
                    gVar3 = gVarI3;
                }
            }
            if (gVar2 == null) {
                gVar2 = gVar3;
            }
            if (gVar2 == null) {
                z2 = true;
            } else {
                bVar.j(gVar2);
                z2 = false;
            }
            if (bVar.f1194d.e() == 0) {
                bVar.f1195e = true;
            }
            if (z2) {
                if (this.i + 1 >= this.f1204e) {
                    p();
                }
                g gVarA = a(g.a.SLACK, null);
                int i4 = this.f1201b + 1;
                this.f1201b = i4;
                this.i++;
                gVarA.f1210b = i4;
                this.l.f1199d[i4] = gVarA;
                bVar.f1191a = gVarA;
                int i5 = this.j;
                i(bVar);
                if (this.j == i5 + 1) {
                    b bVar2 = (b) this.o;
                    Objects.requireNonNull(bVar2);
                    bVar2.f1191a = null;
                    bVar2.f1194d.clear();
                    for (int i6 = 0; i6 < bVar.f1194d.e(); i6++) {
                        bVar2.f1194d.b(bVar.f1194d.i(i6), bVar.f1194d.a(i6), true);
                    }
                    s(this.o);
                    if (gVarA.f1211c == -1) {
                        if (bVar.f1191a == gVarA && (gVarI = bVar.i(null, gVarA)) != null) {
                            bVar.j(gVarI);
                        }
                        if (!bVar.f1195e) {
                            bVar.f1191a.e(this, bVar);
                        }
                        this.l.f1197b.b(bVar);
                        this.j--;
                    }
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            g gVar4 = bVar.f1191a;
            if (gVar4 == null || (gVar4.i != aVar && bVar.f1192b < 0.0f)) {
                z4 = false;
            }
            if (!z4) {
                return;
            } else {
                z = z3;
            }
        }
        if (z) {
            return;
        }
        i(bVar);
    }

    public b d(g gVar, g gVar2, int i, int i2) {
        if (i2 == 8 && gVar2.f && gVar.f1211c == -1) {
            gVar.d(this, gVar2.f1213e + i);
            return null;
        }
        b bVarM = m();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            bVarM.f1192b = i;
        }
        if (z) {
            bVarM.f1194d.g(gVar, 1.0f);
            bVarM.f1194d.g(gVar2, -1.0f);
        } else {
            bVarM.f1194d.g(gVar, -1.0f);
            bVarM.f1194d.g(gVar2, 1.0f);
        }
        if (i2 != 8) {
            bVarM.c(this, i2);
        }
        c(bVarM);
        return bVarM;
    }

    public void e(g gVar, int i) {
        b bVarM;
        b.a aVar;
        float f;
        int i2 = gVar.f1211c;
        if (i2 == -1) {
            gVar.d(this, i);
            for (int i3 = 0; i3 < this.f1201b + 1; i3++) {
                g gVar2 = this.l.f1199d[i3];
            }
            return;
        }
        if (i2 != -1) {
            b bVar = this.f[i2];
            if (!bVar.f1195e) {
                if (bVar.f1194d.e() == 0) {
                    bVar.f1195e = true;
                } else {
                    bVarM = m();
                    if (i < 0) {
                        bVarM.f1192b = i * (-1);
                        aVar = bVarM.f1194d;
                        f = 1.0f;
                    } else {
                        bVarM.f1192b = i;
                        aVar = bVarM.f1194d;
                        f = -1.0f;
                    }
                    aVar.g(gVar, f);
                }
            }
            bVar.f1192b = i;
            return;
        }
        bVarM = m();
        bVarM.f1191a = gVar;
        float f2 = i;
        gVar.f1213e = f2;
        bVarM.f1192b = f2;
        bVarM.f1195e = true;
        c(bVarM);
    }

    public void f(g gVar, g gVar2, int i, int i2) {
        b bVarM = m();
        g gVarN = n();
        gVarN.f1212d = 0;
        bVarM.e(gVar, gVar2, gVarN, i);
        if (i2 != 8) {
            bVarM.f1194d.g(k(i2, null), (int) (bVarM.f1194d.c(gVarN) * (-1.0f)));
        }
        c(bVarM);
    }

    public void g(g gVar, g gVar2, int i, int i2) {
        b bVarM = m();
        g gVarN = n();
        gVarN.f1212d = 0;
        bVarM.f(gVar, gVar2, gVarN, i);
        if (i2 != 8) {
            bVarM.f1194d.g(k(i2, null), (int) (bVarM.f1194d.c(gVarN) * (-1.0f)));
        }
        c(bVarM);
    }

    public void h(g gVar, g gVar2, g gVar3, g gVar4, float f, int i) {
        b bVarM = m();
        bVarM.d(gVar, gVar2, gVar3, gVar4, f);
        if (i != 8) {
            bVarM.c(this, i);
        }
        c(bVarM);
    }

    public final void i(b bVar) {
        int i;
        if (bVar.f1195e) {
            bVar.f1191a.d(this, bVar.f1192b);
        } else {
            b[] bVarArr = this.f;
            int i2 = this.j;
            bVarArr[i2] = bVar;
            g gVar = bVar.f1191a;
            gVar.f1211c = i2;
            this.j = i2 + 1;
            gVar.e(this, bVar);
        }
        if (this.f1200a) {
            int i3 = 0;
            while (i3 < this.j) {
                if (this.f[i3] == null) {
                    System.out.println("WTF");
                }
                b[] bVarArr2 = this.f;
                if (bVarArr2[i3] != null && bVarArr2[i3].f1195e) {
                    b bVar2 = bVarArr2[i3];
                    bVar2.f1191a.d(this, bVar2.f1192b);
                    this.l.f1197b.b(bVar2);
                    this.f[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.j;
                        if (i4 >= i) {
                            break;
                        }
                        b[] bVarArr3 = this.f;
                        int i6 = i4 - 1;
                        bVarArr3[i6] = bVarArr3[i4];
                        if (bVarArr3[i6].f1191a.f1211c == i4) {
                            bVarArr3[i6].f1191a.f1211c = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.f[i5] = null;
                    }
                    this.j = i - 1;
                    i3--;
                }
                i3++;
            }
            this.f1200a = false;
        }
    }

    public final void j() {
        for (int i = 0; i < this.j; i++) {
            b bVar = this.f[i];
            bVar.f1191a.f1213e = bVar.f1192b;
        }
    }

    public g k(int i, String str) {
        if (this.i + 1 >= this.f1204e) {
            p();
        }
        g gVarA = a(g.a.ERROR, str);
        int i2 = this.f1201b + 1;
        this.f1201b = i2;
        this.i++;
        gVarA.f1210b = i2;
        gVarA.f1212d = i;
        this.l.f1199d[i2] = gVarA;
        this.f1202c.a(gVarA);
        return gVarA;
    }

    public g l(Object obj) {
        g gVar = null;
        if (obj == null) {
            return null;
        }
        if (this.i + 1 >= this.f1204e) {
            p();
        }
        if (obj instanceof b.g.b.h.c) {
            b.g.b.h.c cVar = (b.g.b.h.c) obj;
            gVar = cVar.i;
            if (gVar == null) {
                cVar.i();
                gVar = cVar.i;
            }
            int i = gVar.f1210b;
            if (i == -1 || i > this.f1201b || this.l.f1199d[i] == null) {
                if (i != -1) {
                    gVar.c();
                }
                int i2 = this.f1201b + 1;
                this.f1201b = i2;
                this.i++;
                gVar.f1210b = i2;
                gVar.i = g.a.UNRESTRICTED;
                this.l.f1199d[i2] = gVar;
            }
        }
        return gVar;
    }

    public b m() {
        b bVarA = this.l.f1197b.a();
        if (bVarA == null) {
            bVarA = new b(this.l);
            r++;
        } else {
            bVarA.f1191a = null;
            bVarA.f1194d.clear();
            bVarA.f1192b = 0.0f;
            bVarA.f1195e = false;
        }
        g.n++;
        return bVarA;
    }

    public g n() {
        if (this.i + 1 >= this.f1204e) {
            p();
        }
        g gVarA = a(g.a.SLACK, null);
        int i = this.f1201b + 1;
        this.f1201b = i;
        this.i++;
        gVarA.f1210b = i;
        this.l.f1199d[i] = gVarA;
        return gVarA;
    }

    public int o(Object obj) {
        g gVar = ((b.g.b.h.c) obj).i;
        if (gVar != null) {
            return (int) (gVar.f1213e + 0.5f);
        }
        return 0;
    }

    public final void p() {
        int i = this.f1203d * 2;
        this.f1203d = i;
        this.f = (b[]) Arrays.copyOf(this.f, i);
        c cVar = this.l;
        cVar.f1199d = (g[]) Arrays.copyOf(cVar.f1199d, this.f1203d);
        int i2 = this.f1203d;
        this.h = new boolean[i2];
        this.f1204e = i2;
        this.k = i2;
    }

    public void q() {
        if (this.f1202c.isEmpty()) {
            j();
            return;
        }
        if (this.g) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= this.j) {
                    z = true;
                    break;
                } else if (!this.f[i].f1195e) {
                    break;
                } else {
                    i++;
                }
            }
            if (z) {
                j();
                return;
            }
        }
        r(this.f1202c);
    }

    public void r(a aVar) {
        float f;
        int i;
        boolean z;
        g.a aVar2 = g.a.UNRESTRICTED;
        int i2 = 0;
        while (true) {
            f = 0.0f;
            i = 1;
            if (i2 >= this.j) {
                z = false;
                break;
            }
            b[] bVarArr = this.f;
            if (bVarArr[i2].f1191a.i != aVar2 && bVarArr[i2].f1192b < 0.0f) {
                z = true;
                break;
            }
            i2++;
        }
        if (z) {
            boolean z2 = false;
            int i3 = 0;
            while (!z2) {
                i3 += i;
                float f2 = Float.MAX_VALUE;
                int i4 = 0;
                int i5 = -1;
                int i6 = -1;
                int i7 = 0;
                while (i4 < this.j) {
                    b bVar = this.f[i4];
                    if (bVar.f1191a.i != aVar2 && !bVar.f1195e && bVar.f1192b < f) {
                        int iE = bVar.f1194d.e();
                        int i8 = 0;
                        while (i8 < iE) {
                            g gVarI = bVar.f1194d.i(i8);
                            float fC = bVar.f1194d.c(gVarI);
                            if (fC > f) {
                                for (int i9 = 0; i9 < 9; i9++) {
                                    float f3 = gVarI.g[i9] / fC;
                                    if ((f3 < f2 && i9 == i7) || i9 > i7) {
                                        i6 = gVarI.f1210b;
                                        i7 = i9;
                                        f2 = f3;
                                        i5 = i4;
                                    }
                                }
                            }
                            i8++;
                            f = 0.0f;
                        }
                    }
                    i4++;
                    f = 0.0f;
                }
                if (i5 != -1) {
                    b bVar2 = this.f[i5];
                    bVar2.f1191a.f1211c = -1;
                    bVar2.j(this.l.f1199d[i6]);
                    g gVar = bVar2.f1191a;
                    gVar.f1211c = i5;
                    gVar.e(this, bVar2);
                } else {
                    z2 = true;
                }
                if (i3 > this.i / 2) {
                    z2 = true;
                }
                f = 0.0f;
                i = 1;
            }
        }
        s(aVar);
        j();
    }

    public final int s(a aVar) {
        for (int i = 0; i < this.i; i++) {
            this.h[i] = false;
        }
        boolean z = false;
        int i2 = 0;
        while (!z) {
            i2++;
            if (i2 >= this.i * 2) {
                return i2;
            }
            g gVar = ((b) aVar).f1191a;
            if (gVar != null) {
                this.h[gVar.f1210b] = true;
            }
            g gVarB = aVar.b(this, this.h);
            if (gVarB != null) {
                boolean[] zArr = this.h;
                int i3 = gVarB.f1210b;
                if (zArr[i3]) {
                    return i2;
                }
                zArr[i3] = true;
            }
            if (gVarB != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.j; i5++) {
                    b bVar = this.f[i5];
                    if (bVar.f1191a.i != g.a.UNRESTRICTED && !bVar.f1195e && bVar.f1194d.d(gVarB)) {
                        float fC = bVar.f1194d.c(gVarB);
                        if (fC < 0.0f) {
                            float f2 = (-bVar.f1192b) / fC;
                            if (f2 < f) {
                                i4 = i5;
                                f = f2;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    b bVar2 = this.f[i4];
                    bVar2.f1191a.f1211c = -1;
                    bVar2.j(gVarB);
                    g gVar2 = bVar2.f1191a;
                    gVar2.f1211c = i4;
                    gVar2.e(this, bVar2);
                }
            } else {
                z = true;
            }
        }
        return i2;
    }

    public final void t() {
        for (int i = 0; i < this.j; i++) {
            b bVar = this.f[i];
            if (bVar != null) {
                this.l.f1197b.b(bVar);
            }
            this.f[i] = null;
        }
    }

    public void u() {
        c cVar;
        int i = 0;
        while (true) {
            cVar = this.l;
            g[] gVarArr = cVar.f1199d;
            if (i >= gVarArr.length) {
                break;
            }
            g gVar = gVarArr[i];
            if (gVar != null) {
                gVar.c();
            }
            i++;
        }
        e<g> eVar = cVar.f1198c;
        g[] gVarArr2 = this.m;
        int length = this.n;
        Objects.requireNonNull(eVar);
        if (length > gVarArr2.length) {
            length = gVarArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            g gVar2 = gVarArr2[i2];
            int i3 = eVar.f1206b;
            Object[] objArr = eVar.f1205a;
            if (i3 < objArr.length) {
                objArr[i3] = gVar2;
                eVar.f1206b = i3 + 1;
            }
        }
        this.n = 0;
        Arrays.fill(this.l.f1199d, (Object) null);
        this.f1201b = 0;
        this.f1202c.clear();
        this.i = 1;
        for (int i4 = 0; i4 < this.j; i4++) {
            b[] bVarArr = this.f;
            if (bVarArr[i4] != null) {
                Objects.requireNonNull(bVarArr[i4]);
            }
        }
        t();
        this.j = 0;
        this.o = new b(this.l);
    }
}
