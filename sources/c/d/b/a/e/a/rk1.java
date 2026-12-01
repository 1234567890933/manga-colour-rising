package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class rk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.b.a.b.k.b f7112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, List<String>> f7113b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, Long> f7114c = new HashMap();

    public rk1(c.d.b.a.b.k.b bVar) {
        this.f7112a = bVar;
    }

    public final void a(String str, String str2) {
        if (!this.f7113b.containsKey(str)) {
            this.f7113b.put(str, new ArrayList());
        }
        this.f7113b.get(str).add(str2);
    }
}
