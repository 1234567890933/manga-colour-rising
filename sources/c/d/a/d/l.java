package c.d.a.d;

import android.os.RemoteException;
import c.d.b.a.a.t.g;
import c.d.b.a.a.x.m;
import c.d.b.a.e.a.wd;
import com.google.ads.mediation.AbstractAdViewAdapter;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class l extends c.d.b.a.a.c implements g.a, c.d.b.a.a.t.e.b, c.d.b.a.a.t.e.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractAdViewAdapter f2948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f2949c;

    public l(AbstractAdViewAdapter abstractAdViewAdapter, m mVar) {
        this.f2948b = abstractAdViewAdapter;
        this.f2949c = mVar;
    }

    @Override // c.d.b.a.a.c
    public final void b() {
        wd wdVar = (wd) this.f2949c;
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
        ((wd) this.f2949c).e(this.f2948b, lVar);
    }

    @Override // c.d.b.a.a.c
    public final void d() {
        wd wdVar = (wd) this.f2949c;
        Objects.requireNonNull(wdVar);
        b.v.c.e("#008 Must be called on the main UI thread.");
        h hVar = wdVar.f8127b;
        if (wdVar.f8128c != null) {
            b.v.c.h1("Adapter called onAdImpression.");
            try {
                wdVar.f8126a.j();
                return;
            } catch (RemoteException e2) {
                e = e2;
            }
        } else {
            if (hVar != null) {
                if (!hVar.m) {
                    b.v.c.h1("Could not call onAdImpression since setOverrideImpressionRecording is not set to true");
                    return;
                }
                b.v.c.h1("Adapter called onAdImpression.");
                wdVar.f8126a.j();
                return;
            }
            e = null;
        }
        b.v.c.z1("#007 Could not call remote method.", e);
    }

    @Override // c.d.b.a.a.c
    public final void e() {
    }

    @Override // c.d.b.a.a.c
    public final void g() {
        wd wdVar = (wd) this.f2949c;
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
        wd wdVar = (wd) this.f2949c;
        Objects.requireNonNull(wdVar);
        b.v.c.e("#008 Must be called on the main UI thread.");
        h hVar = wdVar.f8127b;
        if (wdVar.f8128c != null) {
            b.v.c.h1("Adapter called onAdClicked.");
            try {
                wdVar.f8126a.c();
                return;
            } catch (RemoteException e2) {
                e = e2;
            }
        } else {
            if (hVar != null) {
                if (!hVar.n) {
                    b.v.c.h1("Could not call onAdClicked since setOverrideClickHandling is not set to true");
                    return;
                }
                b.v.c.h1("Adapter called onAdClicked.");
                wdVar.f8126a.c();
                return;
            }
            e = null;
        }
        b.v.c.z1("#007 Could not call remote method.", e);
    }
}
