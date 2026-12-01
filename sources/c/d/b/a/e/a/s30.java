package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class s30 implements q92<r30> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<i50> f7207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<wf1> f7208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<ScheduledExecutorService> f7209c;

    public s30(w92<i50> w92Var, w92<wf1> w92Var2, w92<ScheduledExecutorService> w92Var3, w92<Executor> w92Var4) {
        this.f7207a = w92Var;
        this.f7208b = w92Var2;
        this.f7209c = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        i50 i50VarA = this.f7207a.a();
        wf1 wf1VarB = ((n10) this.f7208b).b();
        ScheduledExecutorService scheduledExecutorServiceA = this.f7209c.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new r30(i50VarA, wf1VarB, scheduledExecutorServiceA, dt1Var);
    }
}
