package c.d.b.a.e.d;

import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g4 implements x7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e4 f8973a;

    public g4(e4 e4Var) {
        Charset charset = w4.f9221a;
        this.f8973a = e4Var;
        e4Var.f8933a = this;
    }

    public final void a(int i, double d2) {
        e4 e4Var = this.f8973a;
        Objects.requireNonNull(e4Var);
        e4Var.z(i, Double.doubleToRawLongBits(d2));
    }

    public final void b(int i, float f) {
        e4 e4Var = this.f8973a;
        Objects.requireNonNull(e4Var);
        e4Var.G(i, Float.floatToRawIntBits(f));
    }

    public final void c(int i, Object obj) {
        if (obj instanceof t3) {
            this.f8973a.t(i, (t3) obj);
        } else {
            this.f8973a.i(i, (e6) obj);
        }
    }

    public final void d(int i, Object obj, s6 s6Var) {
        this.f8973a.j(i, (e6) obj, s6Var);
    }

    public final void e(int i, Object obj, s6 s6Var) {
        e4 e4Var = this.f8973a;
        e4Var.f(i, 3);
        s6Var.e((e6) obj, e4Var.f8933a);
        e4Var.f(i, 4);
    }

    public final void f(int i, long j) {
        this.f8973a.g(i, e4.R(j));
    }

    public final void g(int i, int i2) {
        this.f8973a.y(i, e4.V(i2));
    }
}
