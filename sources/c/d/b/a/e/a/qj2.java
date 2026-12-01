package c.d.b.a.e.a;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class qj2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, String> f6893a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<String, String> f6894b;

    public final synchronized Map<String, String> a() {
        if (this.f6894b == null) {
            this.f6894b = Collections.unmodifiableMap(new HashMap(this.f6893a));
        }
        return this.f6894b;
    }
}
