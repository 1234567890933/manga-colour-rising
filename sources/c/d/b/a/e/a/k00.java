package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class k00 implements q92<g00> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<w00> f5509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<u6> f5510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<Runnable> f5511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<Executor> f5512d;

    public k00(w92<w00> w92Var, w92<u6> w92Var2, w92<Runnable> w92Var3, w92<Executor> w92Var4) {
        this.f5509a = w92Var;
        this.f5510b = w92Var2;
        this.f5511c = w92Var3;
        this.f5512d = w92Var4;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        w00 w00VarA = ((q20) this.f5509a).a();
        u6 u6Var = ((j00) this.f5510b).f5291a.f4890a;
        Objects.requireNonNull(u6Var, "Cannot return null from a non-@Nullable @Provides method");
        return new g00(w00VarA, u6Var, ((i00) this.f5511c).f5101a.f4891b, this.f5512d.a());
    }
}
