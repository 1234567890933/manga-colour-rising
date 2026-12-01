package c.d.b.a.e.a;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ol0 implements q92<Set<la0<ck1>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<hm0> f6499a;

    public ol0(w92<Executor> w92Var, w92<hm0> w92Var2) {
        this.f6499a = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        Set setSingleton = ((Boolean) ct2.j.f.a(w2.I2)).booleanValue() ? Collections.singleton(new la0(((im0) this.f6499a).a(), dt1Var)) : Collections.emptySet();
        Objects.requireNonNull(setSingleton, "Cannot return null from a non-@Nullable @Provides method");
        return setSingleton;
    }
}
