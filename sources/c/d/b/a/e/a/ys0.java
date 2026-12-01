package c.d.b.a.e.a;

import android.content.Context;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ys0 implements q92<xs0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f8619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Executor> f8620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<hw> f8621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<ii> f8622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<HashMap<String, us0>> f8623e;

    public ys0(w92<Context> w92Var, w92<Executor> w92Var2, w92<ji> w92Var3, w92<hw> w92Var4, w92<ii> w92Var5, w92<HashMap<String, us0>> w92Var6) {
        this.f8619a = w92Var;
        this.f8620b = w92Var2;
        this.f8621c = w92Var4;
        this.f8622d = w92Var5;
        this.f8623e = w92Var6;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        Context contextB = ((gt) this.f8619a).b();
        Executor executorA = this.f8620b.a();
        ji jiVar = new ji();
        ct ctVarA = ((mt) this.f8621c).f6140a.a();
        Objects.requireNonNull(ctVarA, "Cannot return null from a non-@Nullable @Provides method");
        return new xs0(contextB, executorA, jiVar, ctVarA, ((vt) this.f8622d).a(), this.f8623e.a());
    }
}
