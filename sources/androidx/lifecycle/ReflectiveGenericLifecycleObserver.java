package androidx.lifecycle;

import b.p.a;
import b.p.d;
import b.p.e;
import b.p.g;

/* JADX INFO: loaded from: classes.dex */
public class ReflectiveGenericLifecycleObserver implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a.C0038a f181b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f180a = obj;
        this.f181b = a.f1867c.b(obj.getClass());
    }

    @Override // b.p.e
    public void d(g gVar, d.a aVar) {
        a.C0038a c0038a = this.f181b;
        Object obj = this.f180a;
        a.C0038a.a(c0038a.f1870a.get(aVar), gVar, aVar, obj);
        a.C0038a.a(c0038a.f1870a.get(d.a.ON_ANY), gVar, aVar, obj);
    }
}
