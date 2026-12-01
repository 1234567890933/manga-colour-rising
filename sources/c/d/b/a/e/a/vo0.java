package c.d.b.a.e.a;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class vo0 implements q92<uo0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Executor> f7985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Context> f7986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<WeakReference<Context>> f7987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<uk0> f7988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<ScheduledExecutorService> f7989e;
    public final w92<gn0> f;
    public final w92<tm> g;
    public final w92<v90> h;

    public vo0(w92<Executor> w92Var, w92<Context> w92Var2, w92<WeakReference<Context>> w92Var3, w92<Executor> w92Var4, w92<uk0> w92Var5, w92<ScheduledExecutorService> w92Var6, w92<gn0> w92Var7, w92<tm> w92Var8, w92<v90> w92Var9) {
        this.f7985a = w92Var;
        this.f7986b = w92Var2;
        this.f7987c = w92Var3;
        this.f7988d = w92Var5;
        this.f7989e = w92Var6;
        this.f = w92Var7;
        this.g = w92Var8;
        this.h = w92Var9;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        Executor executorA = this.f7985a.a();
        Context contextB = ((gt) this.f7986b).b();
        WeakReference<Context> weakReference = ((ht) this.f7987c).f5077a.f4407c;
        Objects.requireNonNull(weakReference, "Cannot return null from a non-@Nullable @Provides method");
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new uo0(executorA, contextB, weakReference, dt1Var, this.f7988d.a(), this.f7989e.a(), this.f.a(), ((pt) this.g).b(), new v90(((u92) ((w90) this.h).f8114a).a()));
    }
}
