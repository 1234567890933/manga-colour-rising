package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class f72<T, B> {
    public abstract boolean a(b42 b42Var);

    public abstract void b(B b2, int i, long j);

    public abstract void c(B b2, int i, int i2);

    public abstract void d(B b2, int i, long j);

    public abstract void e(B b2, int i, x32 x32Var);

    public abstract void f(B b2, int i, T t);

    public abstract B g();

    public abstract T h(B b2);

    public abstract void i(Object obj, T t);

    public abstract T j(Object obj);

    public abstract B k(Object obj);

    public abstract void l(Object obj, B b2);

    public abstract void m(Object obj);

    public final boolean n(B b2, b42 b42Var) throws j52 {
        int i = b42Var.f3632b;
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            b(b2, i2, b42Var.x());
            return true;
        }
        if (i3 == 1) {
            d(b2, i2, b42Var.y());
            return true;
        }
        if (i3 == 2) {
            e(b2, i2, b42Var.A());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 == 5) {
                c(b2, i2, b42Var.z());
                return true;
            }
            int i4 = j52.f5329b;
            throw new i52();
        }
        B bG = g();
        int i5 = 4 | (i2 << 3);
        while (b42Var.v() != Integer.MAX_VALUE && n(bG, b42Var)) {
        }
        if (i5 != b42Var.f3632b) {
            throw j52.e();
        }
        h(bG);
        f(b2, i2, bG);
        return true;
    }

    public abstract T o(T t, T t2);

    public abstract int p(T t);

    public abstract int q(T t);

    public abstract void r(T t, g42 g42Var);
}
