package c.d.a.d;

import android.os.RemoteException;
import c.d.b.a.e.a.tr2;
import c.d.b.a.e.a.wd;
import com.google.ads.mediation.AbstractAdViewAdapter;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class i extends c.d.b.a.a.c implements c.d.b.a.a.s.c, tr2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractAdViewAdapter f2942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.d.b.a.a.x.h f2943c;

    public i(AbstractAdViewAdapter abstractAdViewAdapter, c.d.b.a.a.x.h hVar) {
        this.f2942b = abstractAdViewAdapter;
        this.f2943c = hVar;
    }

    @Override // c.d.b.a.a.s.c
    public final void a(String str, String str2) {
        wd wdVar = (wd) this.f2943c;
        Objects.requireNonNull(wdVar);
        b.v.c.e("#008 Must be called on the main UI thread.");
        b.v.c.h1("Adapter called onAppEvent.");
        try {
            wdVar.f8126a.D2(str, str2);
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    @Override // c.d.b.a.a.c
    public final void b() {
        wd wdVar = (wd) this.f2943c;
        Objects.requireNonNull(wdVar);
        b.v.c.e("#008 Must be called on the main UI thread.");
        b.v.c.h1("Adapter called onAdClosed.");
        try {
            wdVar.f8126a.d();
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    @Override // c.d.b.a.a.c
    public final void c(c.d.b.a.a.l lVar) {
        ((wd) this.f2943c).b(this.f2942b, lVar);
    }

    @Override // c.d.b.a.a.c
    public final void e() {
        wd wdVar = (wd) this.f2943c;
        Objects.requireNonNull(wdVar);
        b.v.c.e("#008 Must be called on the main UI thread.");
        b.v.c.h1("Adapter called onAdLoaded.");
        try {
            wdVar.f8126a.h();
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    @Override // c.d.b.a.a.c
    public final void g() {
        wd wdVar = (wd) this.f2943c;
        Objects.requireNonNull(wdVar);
        b.v.c.e("#008 Must be called on the main UI thread.");
        b.v.c.h1("Adapter called onAdOpened.");
        try {
            wdVar.f8126a.i();
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    @Override // c.d.b.a.a.c, c.d.b.a.e.a.tr2
    public final void z() {
        wd wdVar = (wd) this.f2943c;
        Objects.requireNonNull(wdVar);
        b.v.c.e("#008 Must be called on the main UI thread.");
        b.v.c.h1("Adapter called onAdClicked.");
        try {
            wdVar.f8126a.c();
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }
}
