package c.d.b.a.e.a;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class mb0 implements q92<Set<la0<g50>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<r30> f6016a;

    public mb0(lb0 lb0Var, w92<r30> w92Var) {
        this.f6016a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        Set setSingleton = Collections.singleton(new la0(this.f6016a.a(), zm.f));
        Objects.requireNonNull(setSingleton, "Cannot return null from a non-@Nullable @Provides method");
        return setSingleton;
    }
}
