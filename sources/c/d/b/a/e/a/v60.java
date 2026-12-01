package c.d.b.a.e.a;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class v60 extends q80<c.d.b.a.a.v.a.r> implements c.d.b.a.a.v.a.r {
    public v60(Set<la0<c.d.b.a.a.v.a.r>> set) {
        super(set);
    }

    @Override // c.d.b.a.a.v.a.r
    public final synchronized void R2() {
        K0(t60.f7416a);
    }

    @Override // c.d.b.a.a.v.a.r
    public final synchronized void f3(final int i) {
        K0(new p80(i) { // from class: c.d.b.a.e.a.q60

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f6819a;

            {
                this.f6819a = i;
            }

            @Override // c.d.b.a.e.a.p80
            public final void a(Object obj) {
                ((c.d.b.a.a.v.a.r) obj).f3(this.f6819a);
            }
        });
    }

    @Override // c.d.b.a.a.v.a.r
    public final synchronized void h0() {
        K0(u60.f7632a);
    }

    @Override // c.d.b.a.a.v.a.r
    public final synchronized void n3() {
        K0(s60.f7220a);
    }

    @Override // c.d.b.a.a.v.a.r
    public final synchronized void p2() {
        K0(r60.f7019a);
    }
}
