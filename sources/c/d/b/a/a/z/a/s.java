package c.d.b.a.a.z.a;

import android.content.Context;
import c.d.b.a.e.a.ah1;
import c.d.b.a.e.a.ct;
import c.d.b.a.e.a.dt1;
import c.d.b.a.e.a.ej0;
import c.d.b.a.e.a.ga2;
import c.d.b.a.e.a.gt;
import c.d.b.a.e.a.pt;
import c.d.b.a.e.a.q92;
import c.d.b.a.e.a.tm;
import c.d.b.a.e.a.w92;
import c.d.b.a.e.a.zm;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class s implements q92<r> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<ct> f3236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Context> f3237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<ga2> f3238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<tm> f3239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<ah1<ej0>> f3240e;
    public final w92<ScheduledExecutorService> f;

    public s(w92<ct> w92Var, w92<Context> w92Var2, w92<ga2> w92Var3, w92<tm> w92Var4, w92<ah1<ej0>> w92Var5, w92<dt1> w92Var6, w92<ScheduledExecutorService> w92Var7) {
        this.f3236a = w92Var;
        this.f3237b = w92Var2;
        this.f3238c = w92Var3;
        this.f3239d = w92Var4;
        this.f3240e = w92Var5;
        this.f = w92Var7;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        ct ctVarA = this.f3236a.a();
        Context contextB = ((gt) this.f3237b).b();
        ga2 ga2VarA = this.f3238c.a();
        tm tmVarB = ((pt) this.f3239d).b();
        ah1<ej0> ah1VarA = this.f3240e.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new r(ctVarA, contextB, ga2VarA, tmVarB, ah1VarA, dt1Var, this.f.a());
    }
}
