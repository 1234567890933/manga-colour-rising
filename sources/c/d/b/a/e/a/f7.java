package c.d.b.a.e.a;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class f7 extends k6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g7 f4497b;

    @Override // c.d.b.a.e.a.l6
    public final void V1(z5 z5Var) {
        String strF;
        g7 g7Var = this.f4497b;
        c.d.b.a.a.t.e.b bVar = g7Var.f4711a;
        c.d.b.a.a.t.e eVarA = g7.a(g7Var, z5Var);
        wd wdVar = (wd) ((c.d.a.d.l) bVar).f2949c;
        Objects.requireNonNull(wdVar);
        b.v.c.e("#008 Must be called on the main UI thread.");
        try {
            strF = ((b6) eVarA).f3641a.f();
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
            strF = null;
        }
        String strValueOf = String.valueOf(strF);
        b.v.c.h1(strValueOf.length() != 0 ? "Adapter called onAdLoaded with template id ".concat(strValueOf) : new String("Adapter called onAdLoaded with template id "));
        wdVar.f8128c = eVarA;
        try {
            wdVar.f8126a.h();
        } catch (RemoteException e3) {
            b.v.c.z1("#007 Could not call remote method.", e3);
        }
    }
}
