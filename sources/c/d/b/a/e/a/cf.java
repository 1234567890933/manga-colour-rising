package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class cf implements c.d.b.a.a.x.d<c.d.a.d.h, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ne f3877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ed f3878b;

    public cf(ne neVar, ed edVar) {
        this.f3877a = neVar;
        this.f3878b = edVar;
    }

    @Override // c.d.b.a.a.x.d
    public final void a(c.d.b.a.a.a aVar) {
        try {
            this.f3877a.s(aVar.a());
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
    }
}
