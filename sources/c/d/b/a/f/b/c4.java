package c.d.b.a.f.b;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c4 {
    public long A;
    public long B;
    public long C;
    public String D;
    public boolean E;
    public long F;
    public long G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w4 f9329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f9333e;
    public String f;
    public long g;
    public long h;
    public long i;
    public String j;
    public long k;
    public String l;
    public long m;
    public long n;
    public boolean o;
    public long p;
    public boolean q;
    public boolean r;
    public String s;
    public Boolean t;
    public long u;
    public List<String> v;
    public String w;
    public long x;
    public long y;
    public long z;

    public c4(w4 w4Var, String str) {
        Objects.requireNonNull(w4Var, "null reference");
        b.v.c.f(str);
        this.f9329a = w4Var;
        this.f9330b = str;
        w4Var.n().b();
    }

    public final void A(String str) {
        this.f9329a.n().b();
        this.E |= !w9.q0(this.f, str);
        this.f = str;
    }

    public final String B() {
        this.f9329a.n().b();
        return this.w;
    }

    public final void C(long j) {
        b.v.c.b(j >= 0);
        this.f9329a.n().b();
        this.E |= this.g != j;
        this.g = j;
    }

    public final void D(String str) {
        this.f9329a.n().b();
        this.E |= !w9.q0(this.j, str);
        this.j = str;
    }

    public final String E() {
        this.f9329a.n().b();
        return this.f9333e;
    }

    public final void F(long j) {
        this.f9329a.n().b();
        this.E |= this.F != j;
        this.F = j;
    }

    public final void G(String str) {
        this.f9329a.n().b();
        this.E |= !w9.q0(this.l, str);
        this.l = str;
    }

    public final String H() {
        this.f9329a.n().b();
        return this.f;
    }

    public final void I(long j) {
        this.f9329a.n().b();
        this.E |= this.G != j;
        this.G = j;
    }

    public final void J(String str) {
        this.f9329a.n().b();
        this.E |= !w9.q0(this.D, str);
        this.D = str;
    }

    public final long K() {
        this.f9329a.n().b();
        return this.h;
    }

    public final long L() {
        this.f9329a.n().b();
        return this.i;
    }

    public final String M() {
        this.f9329a.n().b();
        return this.j;
    }

    public final long N() {
        this.f9329a.n().b();
        return this.k;
    }

    public final String O() {
        this.f9329a.n().b();
        return this.l;
    }

    public final long P() {
        this.f9329a.n().b();
        return this.m;
    }

    public final long Q() {
        this.f9329a.n().b();
        return this.n;
    }

    public final void R(long j) {
        this.f9329a.n().b();
        this.E |= this.p != j;
        this.p = j;
    }

    public final long S() {
        this.f9329a.n().b();
        return this.u;
    }

    public final boolean T() {
        this.f9329a.n().b();
        return this.o;
    }

    public final long U() {
        this.f9329a.n().b();
        return this.g;
    }

    public final long V() {
        this.f9329a.n().b();
        return this.F;
    }

    public final long W() {
        this.f9329a.n().b();
        return this.G;
    }

    public final void X() {
        this.f9329a.n().b();
        long j = this.g + 1;
        if (j > 2147483647L) {
            this.f9329a.l().i.b("Bundle index overflow. appId", s3.s(this.f9330b));
            j = 0;
        }
        this.E = true;
        this.g = j;
    }

    public final void a(long j) {
        this.f9329a.n().b();
        this.E |= this.h != j;
        this.h = j;
    }

    public final void b(Boolean bool) {
        boolean zEquals;
        this.f9329a.n().b();
        boolean z = this.E;
        Boolean bool2 = this.t;
        if (bool2 == null && bool == null) {
            zEquals = true;
        } else {
            zEquals = bool2 == null ? false : bool2.equals(bool);
        }
        this.E = z | (!zEquals);
        this.t = bool;
    }

    public final void c(String str) {
        this.f9329a.n().b();
        this.E |= !w9.q0(this.f9331c, str);
        this.f9331c = str;
    }

    public final void d(List<String> list) {
        boolean zEquals;
        this.f9329a.n().b();
        List<String> list2 = this.v;
        if (list2 == null && list == null) {
            zEquals = true;
        } else {
            zEquals = list2 == null ? false : list2.equals(list);
        }
        if (zEquals) {
            return;
        }
        this.E = true;
        this.v = list != null ? new ArrayList(list) : null;
    }

    public final void e(boolean z) {
        this.f9329a.n().b();
        this.E |= this.o != z;
        this.o = z;
    }

    public final String f() {
        this.f9329a.n().b();
        String str = this.D;
        J(null);
        return str;
    }

    public final long g() {
        this.f9329a.n().b();
        return this.p;
    }

    public final boolean h() {
        this.f9329a.n().b();
        return this.q;
    }

    public final boolean i() {
        this.f9329a.n().b();
        return this.r;
    }

    public final Boolean j() {
        this.f9329a.n().b();
        return this.t;
    }

    public final List<String> k() {
        this.f9329a.n().b();
        return this.v;
    }

    public final void l(long j) {
        this.f9329a.n().b();
        this.E |= this.i != j;
        this.i = j;
    }

    public final void m(String str) {
        this.f9329a.n().b();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.E |= !w9.q0(this.f9332d, str);
        this.f9332d = str;
    }

    public final void n(boolean z) {
        this.f9329a.n().b();
        this.E |= this.q != z;
        this.q = z;
    }

    public final String o() {
        this.f9329a.n().b();
        return this.f9330b;
    }

    public final void p(long j) {
        this.f9329a.n().b();
        this.E |= this.k != j;
        this.k = j;
    }

    public final void q(String str) {
        this.f9329a.n().b();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.E |= !w9.q0(this.s, str);
        this.s = str;
    }

    public final void r(boolean z) {
        this.f9329a.n().b();
        this.E |= this.r != z;
        this.r = z;
    }

    public final String s() {
        this.f9329a.n().b();
        return this.f9331c;
    }

    public final void t(long j) {
        this.f9329a.n().b();
        this.E |= this.m != j;
        this.m = j;
    }

    public final void u(String str) {
        this.f9329a.n().b();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.E |= !w9.q0(this.w, str);
        this.w = str;
    }

    public final String v() {
        this.f9329a.n().b();
        return this.f9332d;
    }

    public final void w(long j) {
        this.f9329a.n().b();
        this.E |= this.n != j;
        this.n = j;
    }

    public final void x(String str) {
        this.f9329a.n().b();
        this.E |= !w9.q0(this.f9333e, str);
        this.f9333e = str;
    }

    public final String y() {
        this.f9329a.n().b();
        return this.s;
    }

    public final void z(long j) {
        this.f9329a.n().b();
        this.E |= this.u != j;
        this.u = j;
    }
}
