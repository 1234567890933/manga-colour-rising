package c.d.b.a.e.a;

import com.google.android.gms.internal.ads.zzasu;

/* JADX INFO: renamed from: c.d.b.a.e.a.if, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class Cif implements c.d.b.a.a.v.a.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zzasu f5167b;

    public Cif(zzasu zzasuVar) {
        this.f5167b = zzasuVar;
    }

    @Override // c.d.b.a.a.v.a.r
    public final void R2() {
        b.v.c.h1("AdMobCustomTabsAdapter overlay is resumed.");
    }

    @Override // c.d.b.a.a.v.a.r
    public final void f3(int i) {
        b.v.c.h1("AdMobCustomTabsAdapter overlay is closed.");
        zzasu zzasuVar = this.f5167b;
        ((wd) zzasuVar.f10658b).a(zzasuVar);
    }

    @Override // c.d.b.a.a.v.a.r
    public final void h0() {
        b.v.c.h1("Opening AdMobCustomTabsAdapter overlay.");
        zzasu zzasuVar = this.f5167b;
        ((wd) zzasuVar.f10658b).g(zzasuVar);
    }

    @Override // c.d.b.a.a.v.a.r
    public final void n3() {
        b.v.c.h1("AdMobCustomTabsAdapter overlay is paused.");
    }

    @Override // c.d.b.a.a.v.a.r
    public final void p2() {
    }
}
