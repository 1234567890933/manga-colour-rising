package c.d.b.a.e.a;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class s81<T> implements q92<r81<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Executor> f7232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Set<o81<? extends n81<T>>>> f7233b;

    public s81(w92<Executor> w92Var, w92<Set<o81<? extends n81<T>>>> w92Var2) {
        this.f7232a = w92Var;
        this.f7233b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new r81(dt1Var, ((u92) this.f7233b).a());
    }
}
