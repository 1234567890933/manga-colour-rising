package c.d.b.a.e.a;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class mc2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, AtomicReference<T>> f6028a = new HashMap();

    public final AtomicReference<T> a(String str) {
        synchronized (this) {
            if (!this.f6028a.containsKey(str)) {
                this.f6028a.put(str, new AtomicReference<>());
            }
        }
        return this.f6028a.get(str);
    }
}
