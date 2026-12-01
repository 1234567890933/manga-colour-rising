package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class t91 implements q92<r91> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Integer> f7434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Context> f7435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<am> f7436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<ScheduledExecutorService> f7437d;

    public t91(w92<tl> w92Var, w92<Integer> w92Var2, w92<Context> w92Var3, w92<am> w92Var4, w92<ScheduledExecutorService> w92Var5, w92<Executor> w92Var6) {
        this.f7434a = w92Var2;
        this.f7435b = w92Var3;
        this.f7436c = w92Var4;
        this.f7437d = w92Var5;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        tl tlVar = new tl();
        ((pa1) this.f7434a).a().intValue();
        Context contextB = ((gt) this.f7435b).b();
        am amVarA = this.f7436c.a();
        ScheduledExecutorService scheduledExecutorServiceA = this.f7437d.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new r91(tlVar, contextB, amVarA, scheduledExecutorServiceA, dt1Var);
    }
}
