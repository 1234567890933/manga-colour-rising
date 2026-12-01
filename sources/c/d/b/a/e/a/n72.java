package c.d.b.a.e.a;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class n72 extends p72 {
    public n72(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // c.d.b.a.e.a.p72
    public final byte a(Object obj, long j) {
        return q72.i ? q72.e(obj, j) : q72.f(obj, j);
    }

    @Override // c.d.b.a.e.a.p72
    public final void b(Object obj, long j, byte b2) {
        if (q72.i) {
            q72.g(obj, j, b2);
        } else {
            q72.h(obj, j, b2);
        }
    }

    @Override // c.d.b.a.e.a.p72
    public final boolean c(Object obj, long j) {
        if (q72.i) {
            return q72.e(obj, j) != 0;
        }
        return q72.f(obj, j) != 0;
    }

    @Override // c.d.b.a.e.a.p72
    public final void d(Object obj, long j, boolean z) {
        if (q72.i) {
            q72.g(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            q72.h(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // c.d.b.a.e.a.p72
    public final float e(Object obj, long j) {
        return Float.intBitsToFloat(n(obj, j));
    }

    @Override // c.d.b.a.e.a.p72
    public final void f(Object obj, long j, float f) {
        o(obj, j, Float.floatToIntBits(f));
    }

    @Override // c.d.b.a.e.a.p72
    public final double g(Object obj, long j) {
        return Double.longBitsToDouble(p(obj, j));
    }

    @Override // c.d.b.a.e.a.p72
    public final void h(Object obj, long j, double d2) {
        q(obj, j, Double.doubleToLongBits(d2));
    }
}
