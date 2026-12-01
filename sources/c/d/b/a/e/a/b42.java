package c.d.b.a.e.a;

import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b42 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a42 f3631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3634d = 0;

    public b42(a42 a42Var) {
        Charset charset = h52.f4926a;
        this.f3631a = a42Var;
        a42Var.f3415b = this;
    }

    public static final void t(int i) throws j52 {
        if ((i & 3) != 0) {
            throw j52.f();
        }
    }

    public static final void u(int i) throws j52 {
        if ((i & 7) != 0) {
            throw j52.f();
        }
    }

    public final x32 A() throws i52 {
        p(2);
        return this.f3631a.s();
    }

    public final int B() throws i52 {
        p(0);
        return this.f3631a.t();
    }

    public final void C(List<Double> list) throws j52 {
        int iF;
        int iF2;
        if (!(list instanceof h42)) {
            int i = this.f3632b & 7;
            if (i == 1) {
                do {
                    list.add(Double.valueOf(this.f3631a.i()));
                    if (this.f3631a.b()) {
                        return;
                    } else {
                        iF = this.f3631a.f();
                    }
                } while (iF == this.f3632b);
                this.f3634d = iF;
                return;
            }
            if (i != 2) {
                int i2 = j52.f5329b;
                throw new i52();
            }
            int iT = this.f3631a.t();
            u(iT);
            int iC = this.f3631a.c() + iT;
            do {
                list.add(Double.valueOf(this.f3631a.i()));
            } while (this.f3631a.c() < iC);
            return;
        }
        h42 h42Var = (h42) list;
        int i3 = this.f3632b & 7;
        if (i3 == 1) {
            do {
                h42Var.g(this.f3631a.i());
                if (this.f3631a.b()) {
                    return;
                } else {
                    iF2 = this.f3631a.f();
                }
            } while (iF2 == this.f3632b);
            this.f3634d = iF2;
            return;
        }
        if (i3 != 2) {
            int i4 = j52.f5329b;
            throw new i52();
        }
        int iT2 = this.f3631a.t();
        u(iT2);
        int iC2 = this.f3631a.c() + iT2;
        do {
            h42Var.g(this.f3631a.i());
        } while (this.f3631a.c() < iC2);
    }

    public final void D(List<Float> list) throws j52 {
        int iF;
        int iF2;
        if (!(list instanceof r42)) {
            int i = this.f3632b & 7;
            if (i == 2) {
                int iT = this.f3631a.t();
                t(iT);
                int iC = this.f3631a.c() + iT;
                do {
                    list.add(Float.valueOf(this.f3631a.j()));
                } while (this.f3631a.c() < iC);
                return;
            }
            if (i != 5) {
                int i2 = j52.f5329b;
                throw new i52();
            }
            do {
                list.add(Float.valueOf(this.f3631a.j()));
                if (this.f3631a.b()) {
                    return;
                } else {
                    iF = this.f3631a.f();
                }
            } while (iF == this.f3632b);
            this.f3634d = iF;
            return;
        }
        r42 r42Var = (r42) list;
        int i3 = this.f3632b & 7;
        if (i3 == 2) {
            int iT2 = this.f3631a.t();
            t(iT2);
            int iC2 = this.f3631a.c() + iT2;
            do {
                r42Var.g(this.f3631a.j());
            } while (this.f3631a.c() < iC2);
            return;
        }
        if (i3 != 5) {
            int i4 = j52.f5329b;
            throw new i52();
        }
        do {
            r42Var.g(this.f3631a.j());
            if (this.f3631a.b()) {
                return;
            } else {
                iF2 = this.f3631a.f();
            }
        } while (iF2 == this.f3632b);
        this.f3634d = iF2;
    }

    public final void E(List<Long> list) throws j52 {
        int iF;
        int iF2;
        if (!(list instanceof r52)) {
            int i = this.f3632b & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.f3631a.k()));
                    if (this.f3631a.b()) {
                        return;
                    } else {
                        iF = this.f3631a.f();
                    }
                } while (iF == this.f3632b);
                this.f3634d = iF;
                return;
            }
            if (i != 2) {
                int i2 = j52.f5329b;
                throw new i52();
            }
            int iC = this.f3631a.c() + this.f3631a.t();
            do {
                list.add(Long.valueOf(this.f3631a.k()));
            } while (this.f3631a.c() < iC);
            s(iC);
            return;
        }
        r52 r52Var = (r52) list;
        int i3 = this.f3632b & 7;
        if (i3 == 0) {
            do {
                r52Var.k(this.f3631a.k());
                if (this.f3631a.b()) {
                    return;
                } else {
                    iF2 = this.f3631a.f();
                }
            } while (iF2 == this.f3632b);
            this.f3634d = iF2;
            return;
        }
        if (i3 != 2) {
            int i4 = j52.f5329b;
            throw new i52();
        }
        int iC2 = this.f3631a.c() + this.f3631a.t();
        do {
            r52Var.k(this.f3631a.k());
        } while (this.f3631a.c() < iC2);
        s(iC2);
    }

    public final void a(List<Long> list) throws j52 {
        int iF;
        int iF2;
        if (!(list instanceof r52)) {
            int i = this.f3632b & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.f3631a.l()));
                    if (this.f3631a.b()) {
                        return;
                    } else {
                        iF = this.f3631a.f();
                    }
                } while (iF == this.f3632b);
                this.f3634d = iF;
                return;
            }
            if (i != 2) {
                int i2 = j52.f5329b;
                throw new i52();
            }
            int iC = this.f3631a.c() + this.f3631a.t();
            do {
                list.add(Long.valueOf(this.f3631a.l()));
            } while (this.f3631a.c() < iC);
            s(iC);
            return;
        }
        r52 r52Var = (r52) list;
        int i3 = this.f3632b & 7;
        if (i3 == 0) {
            do {
                r52Var.k(this.f3631a.l());
                if (this.f3631a.b()) {
                    return;
                } else {
                    iF2 = this.f3631a.f();
                }
            } while (iF2 == this.f3632b);
            this.f3634d = iF2;
            return;
        }
        if (i3 != 2) {
            int i4 = j52.f5329b;
            throw new i52();
        }
        int iC2 = this.f3631a.c() + this.f3631a.t();
        do {
            r52Var.k(this.f3631a.l());
        } while (this.f3631a.c() < iC2);
        s(iC2);
    }

    public final void b(List<Integer> list) throws j52 {
        int iF;
        int iF2;
        if (!(list instanceof y42)) {
            int i = this.f3632b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.f3631a.m()));
                    if (this.f3631a.b()) {
                        return;
                    } else {
                        iF = this.f3631a.f();
                    }
                } while (iF == this.f3632b);
                this.f3634d = iF;
                return;
            }
            if (i != 2) {
                int i2 = j52.f5329b;
                throw new i52();
            }
            int iC = this.f3631a.c() + this.f3631a.t();
            do {
                list.add(Integer.valueOf(this.f3631a.m()));
            } while (this.f3631a.c() < iC);
            s(iC);
            return;
        }
        y42 y42Var = (y42) list;
        int i3 = this.f3632b & 7;
        if (i3 == 0) {
            do {
                y42Var.k(this.f3631a.m());
                if (this.f3631a.b()) {
                    return;
                } else {
                    iF2 = this.f3631a.f();
                }
            } while (iF2 == this.f3632b);
            this.f3634d = iF2;
            return;
        }
        if (i3 != 2) {
            int i4 = j52.f5329b;
            throw new i52();
        }
        int iC2 = this.f3631a.c() + this.f3631a.t();
        do {
            y42Var.k(this.f3631a.m());
        } while (this.f3631a.c() < iC2);
        s(iC2);
    }

    public final void c(List<Long> list) throws j52 {
        int iF;
        int iF2;
        if (!(list instanceof r52)) {
            int i = this.f3632b & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(this.f3631a.n()));
                    if (this.f3631a.b()) {
                        return;
                    } else {
                        iF = this.f3631a.f();
                    }
                } while (iF == this.f3632b);
                this.f3634d = iF;
                return;
            }
            if (i != 2) {
                int i2 = j52.f5329b;
                throw new i52();
            }
            int iT = this.f3631a.t();
            u(iT);
            int iC = this.f3631a.c() + iT;
            do {
                list.add(Long.valueOf(this.f3631a.n()));
            } while (this.f3631a.c() < iC);
            return;
        }
        r52 r52Var = (r52) list;
        int i3 = this.f3632b & 7;
        if (i3 == 1) {
            do {
                r52Var.k(this.f3631a.n());
                if (this.f3631a.b()) {
                    return;
                } else {
                    iF2 = this.f3631a.f();
                }
            } while (iF2 == this.f3632b);
            this.f3634d = iF2;
            return;
        }
        if (i3 != 2) {
            int i4 = j52.f5329b;
            throw new i52();
        }
        int iT2 = this.f3631a.t();
        u(iT2);
        int iC2 = this.f3631a.c() + iT2;
        do {
            r52Var.k(this.f3631a.n());
        } while (this.f3631a.c() < iC2);
    }

    public final void d(List<Integer> list) throws j52 {
        int iF;
        int iF2;
        if (!(list instanceof y42)) {
            int i = this.f3632b & 7;
            if (i == 2) {
                int iT = this.f3631a.t();
                t(iT);
                int iC = this.f3631a.c() + iT;
                do {
                    list.add(Integer.valueOf(this.f3631a.o()));
                } while (this.f3631a.c() < iC);
                return;
            }
            if (i != 5) {
                int i2 = j52.f5329b;
                throw new i52();
            }
            do {
                list.add(Integer.valueOf(this.f3631a.o()));
                if (this.f3631a.b()) {
                    return;
                } else {
                    iF = this.f3631a.f();
                }
            } while (iF == this.f3632b);
            this.f3634d = iF;
            return;
        }
        y42 y42Var = (y42) list;
        int i3 = this.f3632b & 7;
        if (i3 == 2) {
            int iT2 = this.f3631a.t();
            t(iT2);
            int iC2 = this.f3631a.c() + iT2;
            do {
                y42Var.k(this.f3631a.o());
            } while (this.f3631a.c() < iC2);
            return;
        }
        if (i3 != 5) {
            int i4 = j52.f5329b;
            throw new i52();
        }
        do {
            y42Var.k(this.f3631a.o());
            if (this.f3631a.b()) {
                return;
            } else {
                iF2 = this.f3631a.f();
            }
        } while (iF2 == this.f3632b);
        this.f3634d = iF2;
    }

    public final void e(List<Boolean> list) throws j52 {
        int iF;
        int iF2;
        if (!(list instanceof m32)) {
            int i = this.f3632b & 7;
            if (i == 0) {
                do {
                    list.add(Boolean.valueOf(this.f3631a.p()));
                    if (this.f3631a.b()) {
                        return;
                    } else {
                        iF = this.f3631a.f();
                    }
                } while (iF == this.f3632b);
                this.f3634d = iF;
                return;
            }
            if (i != 2) {
                int i2 = j52.f5329b;
                throw new i52();
            }
            int iC = this.f3631a.c() + this.f3631a.t();
            do {
                list.add(Boolean.valueOf(this.f3631a.p()));
            } while (this.f3631a.c() < iC);
            s(iC);
            return;
        }
        m32 m32Var = (m32) list;
        int i3 = this.f3632b & 7;
        if (i3 == 0) {
            do {
                m32Var.g(this.f3631a.p());
                if (this.f3631a.b()) {
                    return;
                } else {
                    iF2 = this.f3631a.f();
                }
            } while (iF2 == this.f3632b);
            this.f3634d = iF2;
            return;
        }
        if (i3 != 2) {
            int i4 = j52.f5329b;
            throw new i52();
        }
        int iC2 = this.f3631a.c() + this.f3631a.t();
        do {
            m32Var.g(this.f3631a.p());
        } while (this.f3631a.c() < iC2);
        s(iC2);
    }

    public final void f(List<String> list, boolean z) throws i52 {
        String strQ;
        int iF;
        int iF2;
        if ((this.f3632b & 7) != 2) {
            int i = j52.f5329b;
            throw new i52();
        }
        if ((list instanceof n52) && !z) {
            n52 n52Var = (n52) list;
            do {
                n52Var.e(A());
                if (this.f3631a.b()) {
                    return;
                } else {
                    iF2 = this.f3631a.f();
                }
            } while (iF2 == this.f3632b);
            this.f3634d = iF2;
            return;
        }
        do {
            if (z) {
                p(2);
                strQ = this.f3631a.r();
            } else {
                p(2);
                strQ = this.f3631a.q();
            }
            list.add(strQ);
            if (this.f3631a.b()) {
                return;
            } else {
                iF = this.f3631a.f();
            }
        } while (iF == this.f3632b);
        this.f3634d = iF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void g(List<T> list, r62<T> r62Var, k42 k42Var) throws i52 {
        int iF;
        int i = this.f3632b;
        if ((i & 7) != 2) {
            int i2 = j52.f5329b;
            throw new i52();
        }
        do {
            list.add(q(r62Var, k42Var));
            if (this.f3631a.b() || this.f3634d != 0) {
                return;
            } else {
                iF = this.f3631a.f();
            }
        } while (iF == i);
        this.f3634d = iF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void h(List<T> list, r62<T> r62Var, k42 k42Var) throws i52 {
        int iF;
        int i = this.f3632b;
        if ((i & 7) != 3) {
            int i2 = j52.f5329b;
            throw new i52();
        }
        do {
            list.add(r(r62Var, k42Var));
            if (this.f3631a.b() || this.f3634d != 0) {
                return;
            } else {
                iF = this.f3631a.f();
            }
        } while (iF == i);
        this.f3634d = iF;
    }

    public final void i(List<x32> list) throws i52 {
        int iF;
        if ((this.f3632b & 7) != 2) {
            int i = j52.f5329b;
            throw new i52();
        }
        do {
            list.add(A());
            if (this.f3631a.b()) {
                return;
            } else {
                iF = this.f3631a.f();
            }
        } while (iF == this.f3632b);
        this.f3634d = iF;
    }

    public final void j(List<Integer> list) throws j52 {
        int iF;
        int iF2;
        if (!(list instanceof y42)) {
            int i = this.f3632b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.f3631a.t()));
                    if (this.f3631a.b()) {
                        return;
                    } else {
                        iF = this.f3631a.f();
                    }
                } while (iF == this.f3632b);
                this.f3634d = iF;
                return;
            }
            if (i != 2) {
                int i2 = j52.f5329b;
                throw new i52();
            }
            int iC = this.f3631a.c() + this.f3631a.t();
            do {
                list.add(Integer.valueOf(this.f3631a.t()));
            } while (this.f3631a.c() < iC);
            s(iC);
            return;
        }
        y42 y42Var = (y42) list;
        int i3 = this.f3632b & 7;
        if (i3 == 0) {
            do {
                y42Var.k(this.f3631a.t());
                if (this.f3631a.b()) {
                    return;
                } else {
                    iF2 = this.f3631a.f();
                }
            } while (iF2 == this.f3632b);
            this.f3634d = iF2;
            return;
        }
        if (i3 != 2) {
            int i4 = j52.f5329b;
            throw new i52();
        }
        int iC2 = this.f3631a.c() + this.f3631a.t();
        do {
            y42Var.k(this.f3631a.t());
        } while (this.f3631a.c() < iC2);
        s(iC2);
    }

    public final void k(List<Integer> list) throws j52 {
        int iF;
        int iF2;
        if (!(list instanceof y42)) {
            int i = this.f3632b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.f3631a.u()));
                    if (this.f3631a.b()) {
                        return;
                    } else {
                        iF = this.f3631a.f();
                    }
                } while (iF == this.f3632b);
                this.f3634d = iF;
                return;
            }
            if (i != 2) {
                int i2 = j52.f5329b;
                throw new i52();
            }
            int iC = this.f3631a.c() + this.f3631a.t();
            do {
                list.add(Integer.valueOf(this.f3631a.u()));
            } while (this.f3631a.c() < iC);
            s(iC);
            return;
        }
        y42 y42Var = (y42) list;
        int i3 = this.f3632b & 7;
        if (i3 == 0) {
            do {
                y42Var.k(this.f3631a.u());
                if (this.f3631a.b()) {
                    return;
                } else {
                    iF2 = this.f3631a.f();
                }
            } while (iF2 == this.f3632b);
            this.f3634d = iF2;
            return;
        }
        if (i3 != 2) {
            int i4 = j52.f5329b;
            throw new i52();
        }
        int iC2 = this.f3631a.c() + this.f3631a.t();
        do {
            y42Var.k(this.f3631a.u());
        } while (this.f3631a.c() < iC2);
        s(iC2);
    }

    public final void l(List<Integer> list) throws j52 {
        int iF;
        int iF2;
        if (!(list instanceof y42)) {
            int i = this.f3632b & 7;
            if (i == 2) {
                int iT = this.f3631a.t();
                t(iT);
                int iC = this.f3631a.c() + iT;
                do {
                    list.add(Integer.valueOf(this.f3631a.v()));
                } while (this.f3631a.c() < iC);
                return;
            }
            if (i != 5) {
                int i2 = j52.f5329b;
                throw new i52();
            }
            do {
                list.add(Integer.valueOf(this.f3631a.v()));
                if (this.f3631a.b()) {
                    return;
                } else {
                    iF = this.f3631a.f();
                }
            } while (iF == this.f3632b);
            this.f3634d = iF;
            return;
        }
        y42 y42Var = (y42) list;
        int i3 = this.f3632b & 7;
        if (i3 == 2) {
            int iT2 = this.f3631a.t();
            t(iT2);
            int iC2 = this.f3631a.c() + iT2;
            do {
                y42Var.k(this.f3631a.v());
            } while (this.f3631a.c() < iC2);
            return;
        }
        if (i3 != 5) {
            int i4 = j52.f5329b;
            throw new i52();
        }
        do {
            y42Var.k(this.f3631a.v());
            if (this.f3631a.b()) {
                return;
            } else {
                iF2 = this.f3631a.f();
            }
        } while (iF2 == this.f3632b);
        this.f3634d = iF2;
    }

    public final void m(List<Long> list) throws j52 {
        int iF;
        int iF2;
        if (!(list instanceof r52)) {
            int i = this.f3632b & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(this.f3631a.w()));
                    if (this.f3631a.b()) {
                        return;
                    } else {
                        iF = this.f3631a.f();
                    }
                } while (iF == this.f3632b);
                this.f3634d = iF;
                return;
            }
            if (i != 2) {
                int i2 = j52.f5329b;
                throw new i52();
            }
            int iT = this.f3631a.t();
            u(iT);
            int iC = this.f3631a.c() + iT;
            do {
                list.add(Long.valueOf(this.f3631a.w()));
            } while (this.f3631a.c() < iC);
            return;
        }
        r52 r52Var = (r52) list;
        int i3 = this.f3632b & 7;
        if (i3 == 1) {
            do {
                r52Var.k(this.f3631a.w());
                if (this.f3631a.b()) {
                    return;
                } else {
                    iF2 = this.f3631a.f();
                }
            } while (iF2 == this.f3632b);
            this.f3634d = iF2;
            return;
        }
        if (i3 != 2) {
            int i4 = j52.f5329b;
            throw new i52();
        }
        int iT2 = this.f3631a.t();
        u(iT2);
        int iC2 = this.f3631a.c() + iT2;
        do {
            r52Var.k(this.f3631a.w());
        } while (this.f3631a.c() < iC2);
    }

    public final void n(List<Integer> list) throws j52 {
        int iF;
        int iF2;
        if (!(list instanceof y42)) {
            int i = this.f3632b & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.f3631a.x()));
                    if (this.f3631a.b()) {
                        return;
                    } else {
                        iF = this.f3631a.f();
                    }
                } while (iF == this.f3632b);
                this.f3634d = iF;
                return;
            }
            if (i != 2) {
                int i2 = j52.f5329b;
                throw new i52();
            }
            int iC = this.f3631a.c() + this.f3631a.t();
            do {
                list.add(Integer.valueOf(this.f3631a.x()));
            } while (this.f3631a.c() < iC);
            s(iC);
            return;
        }
        y42 y42Var = (y42) list;
        int i3 = this.f3632b & 7;
        if (i3 == 0) {
            do {
                y42Var.k(this.f3631a.x());
                if (this.f3631a.b()) {
                    return;
                } else {
                    iF2 = this.f3631a.f();
                }
            } while (iF2 == this.f3632b);
            this.f3634d = iF2;
            return;
        }
        if (i3 != 2) {
            int i4 = j52.f5329b;
            throw new i52();
        }
        int iC2 = this.f3631a.c() + this.f3631a.t();
        do {
            y42Var.k(this.f3631a.x());
        } while (this.f3631a.c() < iC2);
        s(iC2);
    }

    public final void o(List<Long> list) throws j52 {
        int iF;
        int iF2;
        if (!(list instanceof r52)) {
            int i = this.f3632b & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.f3631a.y()));
                    if (this.f3631a.b()) {
                        return;
                    } else {
                        iF = this.f3631a.f();
                    }
                } while (iF == this.f3632b);
                this.f3634d = iF;
                return;
            }
            if (i != 2) {
                int i2 = j52.f5329b;
                throw new i52();
            }
            int iC = this.f3631a.c() + this.f3631a.t();
            do {
                list.add(Long.valueOf(this.f3631a.y()));
            } while (this.f3631a.c() < iC);
            s(iC);
            return;
        }
        r52 r52Var = (r52) list;
        int i3 = this.f3632b & 7;
        if (i3 == 0) {
            do {
                r52Var.k(this.f3631a.y());
                if (this.f3631a.b()) {
                    return;
                } else {
                    iF2 = this.f3631a.f();
                }
            } while (iF2 == this.f3632b);
            this.f3634d = iF2;
            return;
        }
        if (i3 != 2) {
            int i4 = j52.f5329b;
            throw new i52();
        }
        int iC2 = this.f3631a.c() + this.f3631a.t();
        do {
            r52Var.k(this.f3631a.y());
        } while (this.f3631a.c() < iC2);
        s(iC2);
    }

    public final void p(int i) throws i52 {
        if ((this.f3632b & 7) == i) {
            return;
        }
        int i2 = j52.f5329b;
        throw new i52();
    }

    public final <T> T q(r62<T> r62Var, k42 k42Var) throws j52 {
        int iT = this.f3631a.t();
        a42 a42Var = this.f3631a;
        if (a42Var.f3414a >= 100) {
            throw new j52("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iZ = a42Var.z(iT);
        T tZza = r62Var.zza();
        this.f3631a.f3414a++;
        r62Var.i(tZza, this, k42Var);
        r62Var.h(tZza);
        this.f3631a.g(0);
        a42 a42Var2 = this.f3631a;
        a42Var2.f3414a--;
        a42Var2.a(iZ);
        return tZza;
    }

    public final <T> T r(r62<T> r62Var, k42 k42Var) {
        int i = this.f3633c;
        this.f3633c = ((this.f3632b >>> 3) << 3) | 4;
        try {
            T tZza = r62Var.zza();
            r62Var.i(tZza, this, k42Var);
            r62Var.h(tZza);
            if (this.f3632b != this.f3633c) {
                throw j52.f();
            }
            this.f3633c = i;
            return tZza;
        } catch (Throwable th) {
            this.f3633c = i;
            throw th;
        }
    }

    public final void s(int i) throws j52 {
        if (this.f3631a.c() != i) {
            throw j52.a();
        }
    }

    public final int v() {
        int iF = this.f3634d;
        if (iF != 0) {
            this.f3632b = iF;
            this.f3634d = 0;
        } else {
            iF = this.f3631a.f();
            this.f3632b = iF;
        }
        if (iF == 0 || iF == this.f3633c) {
            return Integer.MAX_VALUE;
        }
        return iF >>> 3;
    }

    public final boolean w() {
        int i;
        if (this.f3631a.b() || (i = this.f3632b) == this.f3633c) {
            return false;
        }
        return this.f3631a.h(i);
    }

    public final long x() throws i52 {
        p(0);
        return this.f3631a.l();
    }

    public final long y() throws i52 {
        p(1);
        return this.f3631a.n();
    }

    public final int z() throws i52 {
        p(5);
        return this.f3631a.o();
    }
}
