package c.d.b.a.e.a;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ay implements q92<Set<la0<e60>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<o00> f3606a;

    public ay(yx yxVar, w92<o00> w92Var) {
        this.f3606a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        Set setSingleton = Collections.singleton(new la0(this.f3606a.a(), zm.f));
        Objects.requireNonNull(setSingleton, "Cannot return null from a non-@Nullable @Provides method");
        return setSingleton;
    }
}
