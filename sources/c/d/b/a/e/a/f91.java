package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class f91 implements q92<d91> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f4504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<ScheduledExecutorService> f4505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<Integer> f4506c;

    public f91(w92<tl> w92Var, w92<Context> w92Var2, w92<ScheduledExecutorService> w92Var3, w92<Executor> w92Var4, w92<Integer> w92Var5) {
        this.f4504a = w92Var2;
        this.f4505b = w92Var3;
        this.f4506c = w92Var5;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        tl tlVar = new tl();
        Context contextB = ((gt) this.f4504a).b();
        ScheduledExecutorService scheduledExecutorServiceA = this.f4505b.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new d91(tlVar, contextB, scheduledExecutorServiceA, dt1Var, ((pa1) this.f4506c).a().intValue());
    }
}
