package c.d.b.a.e.a;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class z60 extends q80<b70> implements k50, p60 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wf1 f8692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f8693d;

    public z60(Set<la0<b70>> set, wf1 wf1Var) {
        super(set);
        this.f8693d = new AtomicBoolean();
        this.f8692c = wf1Var;
    }

    @Override // c.d.b.a.e.a.p60
    public final void F() {
        if (this.f8692c.f8144b == 1) {
            b();
        }
    }

    public final void b() {
        js2 js2Var;
        if (((Boolean) ct2.j.f.a(w2.t4)).booleanValue() && this.f8693d.compareAndSet(false, true) && (js2Var = this.f8692c.Z) != null && js2Var.f5481b == 3) {
            K0(new p80(this) { // from class: c.d.b.a.e.a.y60

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final z60 f8505a;

                {
                    this.f8505a = this;
                }

                @Override // c.d.b.a.e.a.p80
                public final void a(Object obj) {
                    ((b70) obj).k(this.f8505a.f8692c.Z);
                }
            });
        }
    }

    @Override // c.d.b.a.e.a.k50
    public final void i() {
        int i = this.f8692c.f8144b;
        if (i == 2 || i == 5 || i == 4 || i == 6) {
            b();
        }
    }
}
