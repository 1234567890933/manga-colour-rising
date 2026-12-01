package c.d.b.a.e.a;

import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
public final class f11 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<String, ue> f4455a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uk0 f4456b;

    public f11(uk0 uk0Var) {
        this.f4456b = uk0Var;
    }

    @CheckForNull
    public final ue a(String str) {
        if (this.f4455a.containsKey(str)) {
            return this.f4455a.get(str);
        }
        return null;
    }
}
