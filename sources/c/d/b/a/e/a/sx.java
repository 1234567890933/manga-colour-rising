package c.d.b.a.e.a;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class sx implements q92<Set<la0<c.d.b.a.a.v.a.r>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<kx> f7372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<JSONObject> f7373b;

    public sx(w92<kx> w92Var, w92<Executor> w92Var2, w92<JSONObject> w92Var3) {
        this.f7372a = w92Var;
        this.f7373b = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        kx kxVarA = this.f7372a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        Set setEmptySet = this.f7373b.a() == null ? Collections.emptySet() : Collections.singleton(new la0(kxVarA, dt1Var));
        Objects.requireNonNull(setEmptySet, "Cannot return null from a non-@Nullable @Provides method");
        return setEmptySet;
    }
}
