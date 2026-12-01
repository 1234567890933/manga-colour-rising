package c.d.b.a.e.a;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class o01 implements c.d.b.a.a.v.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p40 f6382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i50 f6383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qa0 f6384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final na0 f6385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kx f6386e;
    public final AtomicBoolean f = new AtomicBoolean(false);

    public o01(p40 p40Var, i50 i50Var, qa0 qa0Var, na0 na0Var, kx kxVar) {
        this.f6382a = p40Var;
        this.f6383b = i50Var;
        this.f6384c = qa0Var;
        this.f6385d = na0Var;
        this.f6386e = kxVar;
    }

    @Override // c.d.b.a.a.v.h
    public final void a() {
        if (this.f.get()) {
            this.f6382a.K0(o40.f6409a);
        }
    }

    @Override // c.d.b.a.a.v.h
    public final void b() {
        if (this.f.get()) {
            this.f6383b.zza();
            this.f6384c.zza();
        }
    }

    @Override // c.d.b.a.a.v.h
    public final synchronized void c(View view) {
        if (this.f.compareAndSet(false, true)) {
            this.f6386e.i();
            this.f6385d.M0(view);
        }
    }
}
