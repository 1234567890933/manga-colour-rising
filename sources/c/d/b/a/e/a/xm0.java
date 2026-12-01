package c.d.b.a.e.a;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class xm0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cn0 f8395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f8396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, String> f8397c;

    public xm0(cn0 cn0Var, Executor executor) {
        this.f8395a = cn0Var;
        Objects.requireNonNull(cn0Var);
        this.f8397c = new HashMap(cn0Var.f4374a);
        this.f8396b = executor;
    }

    public final wm0 a() {
        wm0 wm0Var = new wm0(this);
        wm0Var.f8189a.putAll(this.f8397c);
        return wm0Var;
    }
}
