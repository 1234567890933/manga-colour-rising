package b.g.b;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f1187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f1188c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1186a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1189d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f1190e = new int[8];
    public int[] f = new int[8];
    public float[] g = new float[8];
    public int h = -1;
    public int i = -1;
    public boolean j = false;

    public a(b bVar, c cVar) {
        this.f1187b = bVar;
        this.f1188c = cVar;
    }

    @Override // b.g.b.b.a
    public float a(int i) {
        int i2 = this.h;
        for (int i3 = 0; i2 != -1 && i3 < this.f1186a; i3++) {
            if (i3 == i) {
                return this.g[i2];
            }
            i2 = this.f[i2];
        }
        return 0.0f;
    }

    @Override // b.g.b.b.a
    public void b(g gVar, float f, boolean z) {
        if (f <= -0.001f || f >= 0.001f) {
            int i = this.h;
            if (i == -1) {
                this.h = 0;
                this.g[0] = f;
                this.f1190e[0] = gVar.f1210b;
                this.f[0] = -1;
                gVar.l++;
                gVar.a(this.f1187b);
                this.f1186a++;
                if (this.j) {
                    return;
                }
                int i2 = this.i + 1;
                this.i = i2;
                int[] iArr = this.f1190e;
                if (i2 >= iArr.length) {
                    this.j = true;
                    this.i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.f1186a; i4++) {
                int[] iArr2 = this.f1190e;
                int i5 = iArr2[i];
                int i6 = gVar.f1210b;
                if (i5 == i6) {
                    float[] fArr = this.g;
                    float f2 = fArr[i] + f;
                    if (f2 > -0.001f && f2 < 0.001f) {
                        f2 = 0.0f;
                    }
                    fArr[i] = f2;
                    if (f2 == 0.0f) {
                        if (i == this.h) {
                            this.h = this.f[i];
                        } else {
                            int[] iArr3 = this.f;
                            iArr3[i3] = iArr3[i];
                        }
                        if (z) {
                            gVar.b(this.f1187b);
                        }
                        if (this.j) {
                            this.i = i;
                        }
                        gVar.l--;
                        this.f1186a--;
                        return;
                    }
                    return;
                }
                if (iArr2[i] < i6) {
                    i3 = i;
                }
                i = this.f[i];
            }
            int length = this.i;
            int i7 = length + 1;
            if (this.j) {
                int[] iArr4 = this.f1190e;
                if (iArr4[length] != -1) {
                    length = iArr4.length;
                }
            } else {
                length = i7;
            }
            int[] iArr5 = this.f1190e;
            if (length >= iArr5.length && this.f1186a < iArr5.length) {
                int i8 = 0;
                while (true) {
                    int[] iArr6 = this.f1190e;
                    if (i8 >= iArr6.length) {
                        break;
                    }
                    if (iArr6[i8] == -1) {
                        length = i8;
                        break;
                    }
                    i8++;
                }
            }
            int[] iArr7 = this.f1190e;
            if (length >= iArr7.length) {
                length = iArr7.length;
                int i9 = this.f1189d * 2;
                this.f1189d = i9;
                this.j = false;
                this.i = length - 1;
                this.g = Arrays.copyOf(this.g, i9);
                this.f1190e = Arrays.copyOf(this.f1190e, this.f1189d);
                this.f = Arrays.copyOf(this.f, this.f1189d);
            }
            this.f1190e[length] = gVar.f1210b;
            this.g[length] = f;
            int[] iArr8 = this.f;
            if (i3 != -1) {
                iArr8[length] = iArr8[i3];
                iArr8[i3] = length;
            } else {
                iArr8[length] = this.h;
                this.h = length;
            }
            gVar.l++;
            gVar.a(this.f1187b);
            this.f1186a++;
            if (!this.j) {
                this.i++;
            }
            int i10 = this.i;
            int[] iArr9 = this.f1190e;
            if (i10 >= iArr9.length) {
                this.j = true;
                this.i = iArr9.length - 1;
            }
        }
    }

    @Override // b.g.b.b.a
    public final float c(g gVar) {
        int i = this.h;
        for (int i2 = 0; i != -1 && i2 < this.f1186a; i2++) {
            if (this.f1190e[i] == gVar.f1210b) {
                return this.g[i];
            }
            i = this.f[i];
        }
        return 0.0f;
    }

    @Override // b.g.b.b.a
    public final void clear() {
        int i = this.h;
        for (int i2 = 0; i != -1 && i2 < this.f1186a; i2++) {
            g gVar = this.f1188c.f1199d[this.f1190e[i]];
            if (gVar != null) {
                gVar.b(this.f1187b);
            }
            i = this.f[i];
        }
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.f1186a = 0;
    }

    @Override // b.g.b.b.a
    public boolean d(g gVar) {
        int i = this.h;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.f1186a; i2++) {
            if (this.f1190e[i] == gVar.f1210b) {
                return true;
            }
            i = this.f[i];
        }
        return false;
    }

    @Override // b.g.b.b.a
    public int e() {
        return this.f1186a;
    }

    @Override // b.g.b.b.a
    public float f(b bVar, boolean z) {
        float fC = c(bVar.f1191a);
        h(bVar.f1191a, z);
        b.a aVar = bVar.f1194d;
        int iE = aVar.e();
        for (int i = 0; i < iE; i++) {
            g gVarI = aVar.i(i);
            b(gVarI, aVar.c(gVarI) * fC, z);
        }
        return fC;
    }

    @Override // b.g.b.b.a
    public final void g(g gVar, float f) {
        if (f == 0.0f) {
            h(gVar, true);
            return;
        }
        int i = this.h;
        if (i == -1) {
            this.h = 0;
            this.g[0] = f;
            this.f1190e[0] = gVar.f1210b;
            this.f[0] = -1;
            gVar.l++;
            gVar.a(this.f1187b);
            this.f1186a++;
            if (this.j) {
                return;
            }
            int i2 = this.i + 1;
            this.i = i2;
            int[] iArr = this.f1190e;
            if (i2 >= iArr.length) {
                this.j = true;
                this.i = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f1186a; i4++) {
            int[] iArr2 = this.f1190e;
            int i5 = iArr2[i];
            int i6 = gVar.f1210b;
            if (i5 == i6) {
                this.g[i] = f;
                return;
            }
            if (iArr2[i] < i6) {
                i3 = i;
            }
            i = this.f[i];
        }
        int length = this.i;
        int i7 = length + 1;
        if (this.j) {
            int[] iArr3 = this.f1190e;
            if (iArr3[length] != -1) {
                length = iArr3.length;
            }
        } else {
            length = i7;
        }
        int[] iArr4 = this.f1190e;
        if (length >= iArr4.length && this.f1186a < iArr4.length) {
            int i8 = 0;
            while (true) {
                int[] iArr5 = this.f1190e;
                if (i8 >= iArr5.length) {
                    break;
                }
                if (iArr5[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        int[] iArr6 = this.f1190e;
        if (length >= iArr6.length) {
            length = iArr6.length;
            int i9 = this.f1189d * 2;
            this.f1189d = i9;
            this.j = false;
            this.i = length - 1;
            this.g = Arrays.copyOf(this.g, i9);
            this.f1190e = Arrays.copyOf(this.f1190e, this.f1189d);
            this.f = Arrays.copyOf(this.f, this.f1189d);
        }
        this.f1190e[length] = gVar.f1210b;
        this.g[length] = f;
        int[] iArr7 = this.f;
        if (i3 != -1) {
            iArr7[length] = iArr7[i3];
            iArr7[i3] = length;
        } else {
            iArr7[length] = this.h;
            this.h = length;
        }
        gVar.l++;
        gVar.a(this.f1187b);
        int i10 = this.f1186a + 1;
        this.f1186a = i10;
        if (!this.j) {
            this.i++;
        }
        int[] iArr8 = this.f1190e;
        if (i10 >= iArr8.length) {
            this.j = true;
        }
        if (this.i >= iArr8.length) {
            this.j = true;
            this.i = iArr8.length - 1;
        }
    }

    @Override // b.g.b.b.a
    public final float h(g gVar, boolean z) {
        int i = this.h;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f1186a) {
            if (this.f1190e[i] == gVar.f1210b) {
                if (i == this.h) {
                    this.h = this.f[i];
                } else {
                    int[] iArr = this.f;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    gVar.b(this.f1187b);
                }
                gVar.l--;
                this.f1186a--;
                this.f1190e[i] = -1;
                if (this.j) {
                    this.i = i;
                }
                return this.g[i];
            }
            i2++;
            i3 = i;
            i = this.f[i];
        }
        return 0.0f;
    }

    @Override // b.g.b.b.a
    public g i(int i) {
        int i2 = this.h;
        for (int i3 = 0; i2 != -1 && i3 < this.f1186a; i3++) {
            if (i3 == i) {
                return this.f1188c.f1199d[this.f1190e[i2]];
            }
            i2 = this.f[i2];
        }
        return null;
    }

    @Override // b.g.b.b.a
    public void j(float f) {
        int i = this.h;
        for (int i2 = 0; i != -1 && i2 < this.f1186a; i2++) {
            float[] fArr = this.g;
            fArr[i] = fArr[i] / f;
            i = this.f[i];
        }
    }

    @Override // b.g.b.b.a
    public void k() {
        int i = this.h;
        for (int i2 = 0; i != -1 && i2 < this.f1186a; i2++) {
            float[] fArr = this.g;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.f[i];
        }
    }

    public String toString() {
        int i = this.h;
        String string = "";
        for (int i2 = 0; i != -1 && i2 < this.f1186a; i2++) {
            StringBuilder sbJ = c.a.a.a.a.j(c.a.a.a.a.d(string, " -> "));
            sbJ.append(this.g[i]);
            sbJ.append(" : ");
            StringBuilder sbJ2 = c.a.a.a.a.j(sbJ.toString());
            sbJ2.append(this.f1188c.f1199d[this.f1190e[i]]);
            string = sbJ2.toString();
            i = this.f[i];
        }
        return string;
    }
}
