package c.d.b.a.e.a;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class g42 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f42 f4699a;

    public g42(f42 f42Var) {
        Charset charset = h52.f4926a;
        this.f4699a = f42Var;
        f42Var.f4487a = this;
    }

    public final void a(int i, float f) {
        this.f4699a.g(i, Float.floatToRawIntBits(f));
    }

    public final void b(int i, double d2) {
        this.f4699a.i(i, Double.doubleToRawLongBits(d2));
    }

    public final void c(int i, int i2) {
        this.f4699a.f(i, (i2 >> 31) ^ (i2 + i2));
    }

    public final void d(int i, long j) {
        this.f4699a.h(i, (j >> 63) ^ (j + j));
    }

    public final void e(int i, Object obj, r62 r62Var) throws e42 {
        b62 b62Var = (b62) obj;
        d42 d42Var = (d42) this.f4699a;
        d42Var.o((i << 3) | 2);
        h32 h32Var = (h32) b62Var;
        int iF = h32Var.f();
        if (iF == -1) {
            iF = r62Var.e(h32Var);
            h32Var.g(iF);
        }
        d42Var.o(iF);
        r62Var.k(b62Var, d42Var.f4487a);
    }

    public final void f(int i, Object obj, r62 r62Var) {
        f42 f42Var = this.f4699a;
        f42Var.d(i, 3);
        r62Var.k((b62) obj, f42Var.f4487a);
        f42Var.d(i, 4);
    }
}
