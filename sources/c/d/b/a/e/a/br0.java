package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class br0 implements q92<ar0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<mg1> f3778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<aq0> f3779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<ScheduledExecutorService> f3780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<yt0> f3781d;

    public br0(w92<mg1> w92Var, w92<aq0> w92Var2, w92<dt1> w92Var3, w92<ScheduledExecutorService> w92Var4, w92<yt0> w92Var5) {
        this.f3778a = w92Var;
        this.f3779b = w92Var2;
        this.f3780c = w92Var4;
        this.f3781d = w92Var5;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        mg1 mg1VarB = ((i40) this.f3778a).b();
        aq0 aq0VarA = ((bq0) this.f3779b).a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new ar0(mg1VarB, aq0VarA, dt1Var, this.f3780c.a(), this.f3781d.a());
    }
}
