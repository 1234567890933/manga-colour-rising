package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class af implements c.d.b.a.a.x.d<Object, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ he f3468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ed f3469b;

    public af(he heVar, ed edVar) {
        this.f3468a = heVar;
        this.f3469b = edVar;
    }

    @Override // c.d.b.a.a.x.d
    public final void a(c.d.b.a.a.a aVar) {
        try {
            this.f3468a.s(aVar.a());
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
    }
}
