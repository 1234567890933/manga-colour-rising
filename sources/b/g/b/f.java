package b.g.b;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class f extends b.g.b.b {
    public int f;
    public g[] g;
    public g[] h;
    public int i;
    public b j;

    public class a implements Comparator<g> {
        public a(f fVar) {
        }

        @Override // java.util.Comparator
        public int compare(g gVar, g gVar2) {
            return gVar.f1210b - gVar2.f1210b;
        }
    }

    public class b implements Comparable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g f1207b;

        public b(f fVar) {
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f1207b.f1210b - ((g) obj).f1210b;
        }

        public String toString() {
            String string = "[ ";
            if (this.f1207b != null) {
                for (int i = 0; i < 9; i++) {
                    StringBuilder sbJ = c.a.a.a.a.j(string);
                    sbJ.append(this.f1207b.h[i]);
                    sbJ.append(" ");
                    string = sbJ.toString();
                }
            }
            return string + "] " + this.f1207b;
        }
    }

    public f(c cVar) {
        super(cVar);
        this.f = 128;
        this.g = new g[128];
        this.h = new g[128];
        this.i = 0;
        this.j = new b(this);
    }

    @Override // b.g.b.b, b.g.b.d.a
    public void a(g gVar) {
        this.j.f1207b = gVar;
        Arrays.fill(gVar.h, 0.0f);
        gVar.h[gVar.f1212d] = 1.0f;
        m(gVar);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    @Override // b.g.b.b, b.g.b.d.a
    public g b(d dVar, boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.i; i2++) {
            g[] gVarArr = this.g;
            g gVar = gVarArr[i2];
            if (!zArr[gVar.f1210b]) {
                b bVar = this.j;
                bVar.f1207b = gVar;
                int i3 = 8;
                boolean z = true;
                if (i == -1) {
                    Objects.requireNonNull(bVar);
                    while (true) {
                        if (i3 >= 0) {
                            float f = bVar.f1207b.h[i3];
                            if (f <= 0.0f) {
                                if (f < 0.0f) {
                                    break;
                                }
                                i3--;
                            }
                        }
                        z = false;
                        break;
                    }
                    if (z) {
                        i = i2;
                    }
                } else {
                    g gVar2 = gVarArr[i];
                    Objects.requireNonNull(bVar);
                    while (true) {
                        if (i3 >= 0) {
                            float f2 = gVar2.h[i3];
                            float f3 = bVar.f1207b.h[i3];
                            if (f3 != f2) {
                                if (f3 < f2) {
                                    break;
                                }
                                break;
                            }
                            i3--;
                        }
                        z = false;
                        break;
                    }
                    if (z) {
                        i = i2;
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.g[i];
    }

    @Override // b.g.b.b, b.g.b.d.a
    public void clear() {
        this.i = 0;
        this.f1192b = 0.0f;
    }

    @Override // b.g.b.b, b.g.b.d.a
    public boolean isEmpty() {
        return this.i == 0;
    }

    @Override // b.g.b.b
    public void l(d dVar, b.g.b.b bVar, boolean z) {
        g gVar = bVar.f1191a;
        if (gVar == null) {
            return;
        }
        b.g.b.b.a aVar = bVar.f1194d;
        int iE = aVar.e();
        for (int i = 0; i < iE; i++) {
            g gVarI = aVar.i(i);
            float fA = aVar.a(i);
            b bVar2 = this.j;
            bVar2.f1207b = gVarI;
            boolean z2 = true;
            if (gVarI.f1209a) {
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr = bVar2.f1207b.h;
                    fArr[i2] = (gVar.h[i2] * fA) + fArr[i2];
                    if (Math.abs(fArr[i2]) < 1.0E-4f) {
                        bVar2.f1207b.h[i2] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    f.this.n(bVar2.f1207b);
                }
                z2 = false;
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f = gVar.h[i3];
                    if (f != 0.0f) {
                        float f2 = f * fA;
                        if (Math.abs(f2) < 1.0E-4f) {
                            f2 = 0.0f;
                        }
                        bVar2.f1207b.h[i3] = f2;
                    } else {
                        bVar2.f1207b.h[i3] = 0.0f;
                    }
                }
            }
            if (z2) {
                m(gVarI);
            }
            this.f1192b = (bVar.f1192b * fA) + this.f1192b;
        }
        n(gVar);
    }

    public final void m(g gVar) {
        int i;
        int i2 = this.i + 1;
        g[] gVarArr = this.g;
        if (i2 > gVarArr.length) {
            g[] gVarArr2 = (g[]) Arrays.copyOf(gVarArr, gVarArr.length * 2);
            this.g = gVarArr2;
            this.h = (g[]) Arrays.copyOf(gVarArr2, gVarArr2.length * 2);
        }
        g[] gVarArr3 = this.g;
        int i3 = this.i;
        gVarArr3[i3] = gVar;
        int i4 = i3 + 1;
        this.i = i4;
        if (i4 > 1 && gVarArr3[i4 - 1].f1210b > gVar.f1210b) {
            int i5 = 0;
            while (true) {
                i = this.i;
                if (i5 >= i) {
                    break;
                }
                this.h[i5] = this.g[i5];
                i5++;
            }
            Arrays.sort(this.h, 0, i, new a(this));
            for (int i6 = 0; i6 < this.i; i6++) {
                this.g[i6] = this.h[i6];
            }
        }
        gVar.f1209a = true;
        gVar.a(this);
    }

    public final void n(g gVar) {
        int i = 0;
        while (i < this.i) {
            if (this.g[i] == gVar) {
                while (true) {
                    int i2 = this.i;
                    if (i >= i2 - 1) {
                        this.i = i2 - 1;
                        gVar.f1209a = false;
                        return;
                    } else {
                        g[] gVarArr = this.g;
                        int i3 = i + 1;
                        gVarArr[i] = gVarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // b.g.b.b
    public String toString() {
        String string = " goal -> (" + this.f1192b + ") : ";
        for (int i = 0; i < this.i; i++) {
            this.j.f1207b = this.g[i];
            StringBuilder sbJ = c.a.a.a.a.j(string);
            sbJ.append(this.j);
            sbJ.append(" ");
            string = sbJ.toString();
        }
        return string;
    }
}
