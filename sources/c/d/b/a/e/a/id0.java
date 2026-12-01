package c.d.b.a.e.a;

import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class id0 implements f8<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<jd0> f5159a;

    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map<String, String> map) {
        jd0 jd0Var = this.f5159a.get();
        if (jd0Var == null) {
            return;
        }
        jd0Var.g.zza();
    }
}
