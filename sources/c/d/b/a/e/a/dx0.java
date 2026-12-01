package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class dx0 implements q92<cx0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<vz> f4212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<jw0> f4213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<t40> f4214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<ScheduledExecutorService> f4215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<dt1> f4216e;

    public dx0(w92<vz> w92Var, w92<jw0> w92Var2, w92<t40> w92Var3, w92<ScheduledExecutorService> w92Var4, w92<dt1> w92Var5) {
        this.f4212a = w92Var;
        this.f4213b = w92Var2;
        this.f4214c = w92Var3;
        this.f4215d = w92Var4;
        this.f4216e = w92Var5;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final cx0 a() {
        vz vzVarA = this.f4212a.a();
        jw0 jw0VarA = ((kw0) this.f4213b).a();
        t40 t40VarA = this.f4214c.a();
        ScheduledExecutorService scheduledExecutorServiceA = this.f4215d.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new cx0(vzVarA, jw0VarA, t40VarA, scheduledExecutorServiceA, dt1Var);
    }
}
