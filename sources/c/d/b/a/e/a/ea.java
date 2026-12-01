package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ea<AdT> extends c.d.b.a.a.s.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gs2 f4285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f4286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final uc f4287d;

    public ea(Context context, String str) {
        uc ucVar = new uc();
        this.f4287d = ucVar;
        this.f4284a = context;
        this.f4285b = gs2.f4851a;
        at2 at2Var = ct2.j.f3977b;
        hs2 hs2Var = new hs2();
        Objects.requireNonNull(at2Var);
        this.f4286c = new xs2(at2Var, context, hs2Var, str, ucVar).d(context, false);
    }

    @Override // c.d.b.a.a.w.a
    public final void b(c.d.b.a.a.k kVar) {
        try {
            t tVar = this.f4286c;
            if (tVar != null) {
                tVar.F2(new b(kVar));
            }
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    @Override // c.d.b.a.a.w.a
    public final void c(boolean z) {
        try {
            t tVar = this.f4286c;
            if (tVar != null) {
                tVar.m0(z);
            }
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    @Override // c.d.b.a.a.w.a
    public final void d(Activity activity) {
        if (activity == null) {
            b.v.c.t1("The activity for show is null, will proceed with show using the context provided when loading the ad.");
        }
        try {
            t tVar = this.f4286c;
            if (tVar != null) {
                tVar.X0(new c.d.b.a.c.b(activity));
            }
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }
}
