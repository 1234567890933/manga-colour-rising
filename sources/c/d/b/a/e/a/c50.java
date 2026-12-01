package c.d.b.a.e.a;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c50 extends q80<g50> implements w40 {
    public c50(Set<la0<g50>> set) {
        super(set);
    }

    @Override // c.d.b.a.e.a.w40
    public final void e() {
        K0(b50.f3639a);
    }

    @Override // c.d.b.a.e.a.w40
    public final void p(kc0 kc0Var) {
    }

    @Override // c.d.b.a.e.a.w40
    public final void y(final xr2 xr2Var) {
        K0(new p80(xr2Var) { // from class: c.d.b.a.e.a.a50

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final xr2 f3416a;

            {
                this.f3416a = xr2Var;
            }

            @Override // c.d.b.a.e.a.p80
            public final void a(Object obj) {
                ((g50) obj).b0(this.f3416a);
            }
        });
    }
}
