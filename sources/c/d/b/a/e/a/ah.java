package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class ah extends fl {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.d.b.a.a.z.a.d f3483b;

    public ah(c.d.b.a.a.z.a.d dVar) {
        this.f3483b = dVar;
    }

    @Override // c.d.b.a.e.a.gl
    public final void K(String str, String str2) {
        c.d.b.a.a.a0.a aVar = new c.d.b.a.a.a0.a(new o1(str, null));
        ct2.j.i.put(aVar, str2);
        this.f3483b.b(aVar);
    }

    @Override // c.d.b.a.e.a.gl
    public final void S(String str, String str2, Bundle bundle) {
        c.d.b.a.a.a0.a aVar = new c.d.b.a.a.a0.a(new o1(str, bundle));
        ct2.j.i.put(aVar, str2);
        this.f3483b.b(aVar);
    }

    @Override // c.d.b.a.e.a.gl
    public final void w(String str) {
        this.f3483b.a(str);
    }
}
