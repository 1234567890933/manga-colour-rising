package b.g.b;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f1194d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f1191a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1192b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<g> f1193c = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1195e = false;

    public interface a {
        float a(int i);

        void b(g gVar, float f, boolean z);

        float c(g gVar);

        void clear();

        boolean d(g gVar);

        int e();

        float f(b bVar, boolean z);

        void g(g gVar, float f);

        float h(g gVar, boolean z);

        g i(int i);

        void j(float f);

        void k();
    }

    public b() {
    }

    public b(c cVar) {
        this.f1194d = new b.g.b.a(this, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0021  */
    @Override // b.g.b.d.a
    public void a(g gVar) {
        float f;
        int i = gVar.f1212d;
        if (i == 1) {
            f = 1.0f;
        } else if (i == 2) {
            f = 1000.0f;
        } else if (i == 3) {
            f = 1000000.0f;
        } else if (i == 4) {
            f = 1.0E9f;
        } else if (i == 5) {
            f = 1.0E12f;
        } else {
            f = 1.0f;
        }
        this.f1194d.g(gVar, f);
    }

    @Override // b.g.b.d.a
    public g b(d dVar, boolean[] zArr) {
        return i(zArr, null);
    }

    public b c(d dVar, int i) {
        this.f1194d.g(dVar.k(i, "ep"), 1.0f);
        this.f1194d.g(dVar.k(i, "em"), -1.0f);
        return this;
    }

    @Override // b.g.b.d.a
    public void clear() {
        this.f1194d.clear();
        this.f1191a = null;
        this.f1192b = 0.0f;
    }

    public b d(g gVar, g gVar2, g gVar3, g gVar4, float f) {
        this.f1194d.g(gVar, -1.0f);
        this.f1194d.g(gVar2, 1.0f);
        this.f1194d.g(gVar3, f);
        this.f1194d.g(gVar4, -f);
        return this;
    }

    public b e(g gVar, g gVar2, g gVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f1192b = i;
        }
        if (z) {
            this.f1194d.g(gVar, 1.0f);
            this.f1194d.g(gVar2, -1.0f);
            this.f1194d.g(gVar3, -1.0f);
        } else {
            this.f1194d.g(gVar, -1.0f);
            this.f1194d.g(gVar2, 1.0f);
            this.f1194d.g(gVar3, 1.0f);
        }
        return this;
    }

    public b f(g gVar, g gVar2, g gVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f1192b = i;
        }
        if (z) {
            this.f1194d.g(gVar, 1.0f);
            this.f1194d.g(gVar2, -1.0f);
            this.f1194d.g(gVar3, 1.0f);
        } else {
            this.f1194d.g(gVar, -1.0f);
            this.f1194d.g(gVar2, 1.0f);
            this.f1194d.g(gVar3, -1.0f);
        }
        return this;
    }

    public b g(g gVar, g gVar2, g gVar3, g gVar4, float f) {
        this.f1194d.g(gVar3, 0.5f);
        this.f1194d.g(gVar4, 0.5f);
        this.f1194d.g(gVar, -0.5f);
        this.f1194d.g(gVar2, -0.5f);
        this.f1192b = -f;
        return this;
    }

    public final boolean h(g gVar) {
        return gVar.l <= 1;
    }

    public final g i(boolean[] zArr, g gVar) {
        g.a aVar;
        int iE = this.f1194d.e();
        g gVar2 = null;
        float f = 0.0f;
        for (int i = 0; i < iE; i++) {
            float fA = this.f1194d.a(i);
            if (fA < 0.0f) {
                g gVarI = this.f1194d.i(i);
                if ((zArr == null || !zArr[gVarI.f1210b]) && gVarI != gVar && (((aVar = gVarI.i) == g.a.SLACK || aVar == g.a.ERROR) && fA < f)) {
                    f = fA;
                    gVar2 = gVarI;
                }
            }
        }
        return gVar2;
    }

    @Override // b.g.b.d.a
    public boolean isEmpty() {
        return this.f1191a == null && this.f1192b == 0.0f && this.f1194d.e() == 0;
    }

    public void j(g gVar) {
        g gVar2 = this.f1191a;
        if (gVar2 != null) {
            this.f1194d.g(gVar2, -1.0f);
            this.f1191a.f1211c = -1;
            this.f1191a = null;
        }
        float fH = this.f1194d.h(gVar, true) * (-1.0f);
        this.f1191a = gVar;
        if (fH == 1.0f) {
            return;
        }
        this.f1192b /= fH;
        this.f1194d.j(fH);
    }

    public void k(d dVar, g gVar, boolean z) {
        if (gVar.f) {
            float fC = this.f1194d.c(gVar);
            this.f1192b = (gVar.f1213e * fC) + this.f1192b;
            this.f1194d.h(gVar, z);
            if (z) {
                gVar.b(this);
            }
            if (this.f1194d.e() == 0) {
                this.f1195e = true;
                dVar.f1200a = true;
            }
        }
    }

    public void l(d dVar, b bVar, boolean z) {
        float f = this.f1194d.f(bVar, z);
        this.f1192b = (bVar.f1192b * f) + this.f1192b;
        if (z) {
            bVar.f1191a.b(this);
        }
        if (this.f1191a == null || this.f1194d.e() != 0) {
            return;
        }
        this.f1195e = true;
        dVar.f1200a = true;
    }

    public String toString() {
        String string;
        boolean z;
        StringBuilder sbJ;
        String str;
        StringBuilder sb;
        if (this.f1191a == null) {
            string = "0";
        } else {
            StringBuilder sbJ2 = c.a.a.a.a.j("");
            sbJ2.append(this.f1191a);
            string = sbJ2.toString();
        }
        String strD = c.a.a.a.a.d(string, " = ");
        if (this.f1192b != 0.0f) {
            StringBuilder sbJ3 = c.a.a.a.a.j(strD);
            sbJ3.append(this.f1192b);
            strD = sbJ3.toString();
            z = true;
        } else {
            z = false;
        }
        int iE = this.f1194d.e();
        for (int i = 0; i < iE; i++) {
            g gVarI = this.f1194d.i(i);
            if (gVarI != null) {
                float fA = this.f1194d.a(i);
                if (fA != 0.0f) {
                    String string2 = gVarI.toString();
                    if (z) {
                        sbJ = c.a.a.a.a.j(strD);
                        if (fA > 0.0f) {
                            sbJ.append(" + ");
                            strD = sbJ.toString();
                        } else {
                            str = " - ";
                            sbJ.append(str);
                            strD = sbJ.toString();
                            fA *= -1.0f;
                        }
                    } else if (fA < 0.0f) {
                        sbJ = c.a.a.a.a.j(strD);
                        str = "- ";
                        sbJ.append(str);
                        strD = sbJ.toString();
                        fA *= -1.0f;
                    }
                    if (fA == 1.0f) {
                        sb = new StringBuilder();
                    } else {
                        sb = new StringBuilder();
                        sb.append(strD);
                        sb.append(fA);
                        strD = " ";
                    }
                    strD = c.a.a.a.a.f(sb, strD, string2);
                    z = true;
                }
            }
        }
        return !z ? c.a.a.a.a.d(strD, "0.0") : strD;
    }
}
