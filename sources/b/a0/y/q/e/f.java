package b.a0.y.q.e;

import android.content.Context;
import android.os.Build;
import b.a0.m;
import b.a0.n;
import b.a0.y.s.p;

/* JADX INFO: loaded from: classes.dex */
public class f extends c<b.a0.y.q.b> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f537e = m.e("NetworkNotRoamingCtrlr");

    public f(Context context, b.a0.y.t.t.a aVar) {
        super(b.a0.y.q.f.g.a(context, aVar).f551c);
    }

    @Override // b.a0.y.q.e.c
    public boolean b(p pVar) {
        return pVar.j.f394a == n.NOT_ROAMING;
    }

    @Override // b.a0.y.q.e.c
    public boolean c(b.a0.y.q.b bVar) {
        b.a0.y.q.b bVar2 = bVar;
        boolean z = true;
        if (Build.VERSION.SDK_INT < 24) {
            m.c().a(f537e, "Not-roaming network constraint is not supported before API 24, only checking for connected state.", new Throwable[0]);
            return !bVar2.f524a;
        }
        if (bVar2.f524a && bVar2.f527d) {
            z = false;
        }
        return z;
    }
}
