package c.d.b.a.e.a;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class rk0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    public final Map<String, qk0> f7111a = new HashMap();

    @Nullable
    public final qk0 a(List<String> list) {
        qk0 qk0Var;
        for (String str : list) {
            synchronized (this) {
                qk0Var = this.f7111a.get(str);
            }
            if (qk0Var != null) {
                return qk0Var;
            }
        }
        return null;
    }
}
