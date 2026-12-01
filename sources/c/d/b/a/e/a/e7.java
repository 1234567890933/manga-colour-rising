package c.d.b.a.e.a;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e7 extends h6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g7 f4263b;

    @Override // c.d.b.a.e.a.i6
    public final void v0(z5 z5Var, String str) {
        g7 g7Var = this.f4263b;
        c.d.b.a.a.t.e.a aVar = g7Var.f4712b;
        if (aVar == null) {
            return;
        }
        c.d.b.a.a.t.e eVarA = g7.a(g7Var, z5Var);
        wd wdVar = (wd) ((c.d.a.d.l) aVar).f2949c;
        Objects.requireNonNull(wdVar);
        if (!(eVarA instanceof b6)) {
            b.v.c.t1("Unexpected native custom template ad type.");
            return;
        }
        try {
            wdVar.f8126a.Q0(((b6) eVarA).f3641a, str);
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }
}
