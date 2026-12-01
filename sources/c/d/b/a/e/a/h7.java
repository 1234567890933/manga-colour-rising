package c.d.b.a.e.a;

import android.os.RemoteException;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h7 extends q6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.a.t.g.a f4932b;

    public h7(c.d.b.a.a.t.g.a aVar) {
        this.f4932b = aVar;
    }

    @Override // c.d.b.a.e.a.r6
    public final void A0(a7 a7Var) {
        c.d.b.a.a.t.g.a aVar = this.f4932b;
        b7 b7Var = new b7(a7Var);
        c.d.a.d.l lVar = (c.d.a.d.l) aVar;
        c.d.b.a.a.x.m mVar = lVar.f2949c;
        AbstractAdViewAdapter abstractAdViewAdapter = lVar.f2948b;
        c.d.a.d.h hVar = new c.d.a.d.h(b7Var);
        wd wdVar = (wd) mVar;
        Objects.requireNonNull(wdVar);
        b.v.c.e("#008 Must be called on the main UI thread.");
        b.v.c.h1("Adapter called onAdLoaded.");
        wdVar.f8127b = hVar;
        if (!(abstractAdViewAdapter instanceof AdMobAdapter)) {
            Object obj = new Object();
            new nd();
            synchronized (obj) {
            }
        }
        try {
            wdVar.f8126a.h();
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }
}
