package c.d.b.a.a.w;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.RecentlyNonNull;
import b.v.c;
import c.d.b.a.a.e;
import c.d.b.a.a.k;
import c.d.b.a.a.l;
import c.d.b.a.e.a.as2;
import c.d.b.a.e.a.ea;
import c.d.b.a.e.a.h1;
import c.d.b.a.e.a.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static void a(@RecentlyNonNull Context context, @RecentlyNonNull String str, @RecentlyNonNull e eVar, @RecentlyNonNull b bVar) {
        c.h(context, "Context cannot be null.");
        c.h(str, "AdUnitId cannot be null.");
        c.h(eVar, "AdRequest cannot be null.");
        c.h(bVar, "LoadCallback cannot be null.");
        ea eaVar = new ea(context, str);
        h1 h1Var = eVar.f2964a;
        try {
            t tVar = eaVar.f4286c;
            if (tVar != null) {
                eaVar.f4287d.f7658b = h1Var.g;
                tVar.H1(eaVar.f4285b.a(eaVar.f4284a, h1Var), new as2(bVar, eaVar));
            }
        } catch (RemoteException e2) {
            c.z1("#007 Could not call remote method.", e2);
            bVar.a(new l(0, "Internal Error.", "com.google.android.gms.ads", null, null));
        }
    }

    public abstract void b(k kVar);

    public abstract void c(boolean z);

    public abstract void d(@RecentlyNonNull Activity activity);
}
