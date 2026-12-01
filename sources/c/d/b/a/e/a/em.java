package c.d.b.a.e.a;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class em implements am2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.a.v.b.v0 f4359b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bm f4361d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4358a = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet<vl> f4362e = new HashSet<>();
    public final HashSet<dm> f = new HashSet<>();
    public boolean g = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cm f4360c = new cm();

    public em(String str, c.d.b.a.a.v.b.v0 v0Var) {
        this.f4361d = new bm(str, v0Var);
        this.f4359b = v0Var;
    }

    @Override // c.d.b.a.e.a.am2
    public final void a(boolean z) {
        bm bmVar;
        int iR;
        long jA = c.d.b.a.a.v.u.B.j.a();
        if (!z) {
            this.f4359b.q0(jA);
            this.f4359b.n0(this.f4361d.f3749d);
            return;
        }
        if (jA - this.f4359b.l() > ((Long) ct2.j.f.a(w2.z0)).longValue()) {
            bmVar = this.f4361d;
            iR = -1;
        } else {
            bmVar = this.f4361d;
            iR = this.f4359b.r();
        }
        bmVar.f3749d = iR;
        this.g = true;
    }

    public final void b(vl vlVar) {
        synchronized (this.f4358a) {
            this.f4362e.add(vlVar);
        }
    }
}
