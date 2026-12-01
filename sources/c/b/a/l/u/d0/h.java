package c.b.a.l.u.d0;

import c.b.a.l.m;
import c.b.a.l.u.l;
import c.b.a.l.u.w;

/* JADX INFO: loaded from: classes.dex */
public class h extends c.b.a.r.g<m, w<?>> implements i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i.a f2451d;

    public h(long j) {
        super(j);
    }

    @Override // c.b.a.r.g
    public int b(w<?> wVar) {
        w<?> wVar2 = wVar;
        if (wVar2 == null) {
            return 1;
        }
        return wVar2.b();
    }

    @Override // c.b.a.r.g
    public void c(m mVar, w<?> wVar) {
        w<?> wVar2 = wVar;
        i.a aVar = this.f2451d;
        if (aVar == null || wVar2 == null) {
            return;
        }
        ((l) aVar).f2517e.a(wVar2, true);
    }
}
