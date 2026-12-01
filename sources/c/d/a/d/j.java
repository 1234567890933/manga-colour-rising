package c.d.a.d;

import c.d.b.a.e.a.wd;
import com.google.ads.mediation.AbstractAdViewAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class j extends c.d.b.a.a.w.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractAdViewAdapter f2944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.a.x.k f2945b;

    public j(AbstractAdViewAdapter abstractAdViewAdapter, c.d.b.a.a.x.k kVar) {
        this.f2944a = abstractAdViewAdapter;
        this.f2945b = kVar;
    }

    @Override // c.d.b.a.a.w.b
    public final void a(c.d.b.a.a.l lVar) {
        ((wd) this.f2945b).d(this.f2944a, lVar);
    }

    @Override // c.d.b.a.a.w.b
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        c.d.b.a.a.w.a aVar = (c.d.b.a.a.w.a) obj;
        AbstractAdViewAdapter abstractAdViewAdapter = this.f2944a;
        abstractAdViewAdapter.zzb = aVar;
        aVar.b(new k(abstractAdViewAdapter, this.f2945b));
        ((wd) this.f2945b).f(this.f2944a);
    }
}
