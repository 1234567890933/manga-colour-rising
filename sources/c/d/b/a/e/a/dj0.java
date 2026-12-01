package c.d.b.a.e.a;

import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class dj0<T> implements f8<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<T> f4117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f8<T> f4119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ej0 f4120d;

    public /* synthetic */ dj0(ej0 ej0Var, WeakReference weakReference, String str, f8 f8Var) {
        this.f4120d = ej0Var;
        this.f4117a = weakReference;
        this.f4118b = str;
        this.f4119c = f8Var;
    }

    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map<String, String> map) {
        T t = this.f4117a.get();
        if (t == null) {
            this.f4120d.c(this.f4118b, this);
        } else {
            this.f4119c.a(t, map);
        }
    }
}
