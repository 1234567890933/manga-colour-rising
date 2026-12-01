package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class wq0 implements q92<vq0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<ScheduledExecutorService> f8219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<dt1> f8220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<lr0> f8221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<xs0> f8222d;

    public wq0(w92<ScheduledExecutorService> w92Var, w92<dt1> w92Var2, w92<lr0> w92Var3, w92<xs0> w92Var4) {
        this.f8219a = w92Var;
        this.f8220b = w92Var2;
        this.f8221c = w92Var3;
        this.f8222d = w92Var4;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final vq0 a() {
        ScheduledExecutorService scheduledExecutorServiceA = this.f8219a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new vq0(scheduledExecutorServiceA, dt1Var, new lr0(((gt) ((mr0) this.f8221c).f6130a).b()), p92.c(this.f8222d));
    }
}
