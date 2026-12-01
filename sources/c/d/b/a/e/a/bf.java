package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class bf implements c.d.b.a.a.x.d<Object, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ke f3694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ed f3695b;

    public bf(ff ffVar, ke keVar, ed edVar) {
        this.f3694a = keVar;
        this.f3695b = edVar;
    }

    @Override // c.d.b.a.a.x.d
    public final void a(c.d.b.a.a.a aVar) {
        try {
            this.f3694a.s(aVar.a());
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
    }
}
