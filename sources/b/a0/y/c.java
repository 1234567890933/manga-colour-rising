package b.a0.y;

import androidx.lifecycle.LiveData;
import b.a0.p;

/* JADX INFO: loaded from: classes.dex */
public class c implements p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b.p.m<p.b> f440c = new b.p.m<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b.a0.y.t.s.c<p.b.c> f441d = new b.a0.y.t.s.c<>();

    public c() {
        a(p.f423b);
    }

    public void a(p.b bVar) {
        boolean z;
        b.p.m<p.b> mVar = this.f440c;
        synchronized (mVar.f169a) {
            z = mVar.f == LiveData.k;
            mVar.f = bVar;
        }
        if (z) {
            b.c.a.a.a.d().f1112a.c(mVar.j);
        }
        if (bVar instanceof p.b.c) {
            this.f441d.k((p.b.c) bVar);
        } else if (bVar instanceof p.b.a) {
            this.f441d.l(((p.b.a) bVar).f424a);
        }
    }
}
