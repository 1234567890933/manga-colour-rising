package androidx.lifecycle;

import b.p.b;
import b.p.d;
import b.p.e;
import b.p.g;

/* JADX INFO: loaded from: classes.dex */
public class FullLifecycleObserverAdapter implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f168b;

    public FullLifecycleObserverAdapter(b bVar, e eVar) {
        this.f167a = bVar;
        this.f168b = eVar;
    }

    @Override // b.p.e
    public void d(g gVar, d.a aVar) {
        switch (aVar) {
            case ON_CREATE:
                this.f167a.c(gVar);
                break;
            case ON_START:
                this.f167a.f(gVar);
                break;
            case ON_RESUME:
                this.f167a.a(gVar);
                break;
            case ON_PAUSE:
                this.f167a.e(gVar);
                break;
            case ON_STOP:
                this.f167a.g(gVar);
                break;
            case ON_DESTROY:
                this.f167a.b(gVar);
                break;
            case ON_ANY:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        e eVar = this.f168b;
        if (eVar != null) {
            eVar.d(gVar, aVar);
        }
    }
}
