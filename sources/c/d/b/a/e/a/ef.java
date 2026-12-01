package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class ef implements c.d.b.a.a.x.d<Object, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ re f4316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ed f4317b;

    public ef(ff ffVar, re reVar, ed edVar) {
        this.f4316a = reVar;
        this.f4317b = edVar;
    }

    @Override // c.d.b.a.a.x.d
    public final void a(c.d.b.a.a.a aVar) {
        try {
            this.f4316a.s(aVar.a());
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
    }
}
