package c.d.b.a.e.a;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class f42 extends n32 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f4485b = Logger.getLogger(f42.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f4486c = q72.g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g42 f4487a;

    public f42() {
    }

    public /* synthetic */ f42(c42 c42Var) {
    }

    public static int a(x32 x32Var) {
        int iM = x32Var.m();
        return u(iM) + iM;
    }

    public static int b(b62 b62Var, r62 r62Var) {
        h32 h32Var = (h32) b62Var;
        int iF = h32Var.f();
        if (iF == -1) {
            iF = r62Var.e(h32Var);
            h32Var.g(iF);
        }
        return u(iF) + iF;
    }

    @Deprecated
    public static int c(int i, b62 b62Var, r62 r62Var) {
        int iU = u(i << 3);
        int i2 = iU + iU;
        h32 h32Var = (h32) b62Var;
        int iF = h32Var.f();
        if (iF == -1) {
            iF = r62Var.e(h32Var);
            h32Var.g(iF);
        }
        return i2 + iF;
    }

    public static int s(int i) {
        return u(i << 3);
    }

    public static int t(int i) {
        if (i >= 0) {
            return u(i);
        }
        return 10;
    }

    public static int u(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int v(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static int w(String str) {
        int length;
        try {
            length = v72.b(str);
        } catch (t72 unused) {
            length = str.getBytes(h52.f4926a).length;
        }
        return u(length) + length;
    }

    public abstract void d(int i, int i2);

    public abstract void e(int i, int i2);

    public abstract void f(int i, int i2);

    public abstract void g(int i, int i2);

    public abstract void h(int i, long j);

    public abstract void i(int i, long j);

    public abstract void j(int i, boolean z);

    public abstract void k(int i, String str);

    public abstract void l(int i, x32 x32Var);

    public abstract void m(byte b2);

    public abstract void n(int i);

    public abstract void o(int i);

    public abstract void p(int i);

    public abstract void q(long j);

    public abstract void r(long j);
}
