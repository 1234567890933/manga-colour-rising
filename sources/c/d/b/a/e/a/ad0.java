package c.d.b.a.e.a;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ad0 implements q92<Set<String>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<ue0> f3456a;

    public ad0(w92<ue0> w92Var) {
        this.f3456a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        Set setSingleton = ((yc0) this.f3456a).b().f7671d != null ? Collections.singleton("banner") : Collections.emptySet();
        Objects.requireNonNull(setSingleton, "Cannot return null from a non-@Nullable @Provides method");
        return setSingleton;
    }
}
