package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class ze implements c.d.b.a.a.x.d<Object, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ he f8735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ed f8736b;

    public ze(he heVar, ed edVar) {
        this.f8735a = heVar;
        this.f8736b = edVar;
    }

    @Override // c.d.b.a.a.x.d
    public final void a(c.d.b.a.a.a aVar) {
        try {
            this.f8735a.s(aVar.a());
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
    }
}
