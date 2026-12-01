package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class ih0 implements q92<hh0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f5190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<sg0> f5191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<ga2> f5192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<tm> f5193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<c.d.b.a.a.v.c> f5194e;
    public final w92<yn2> f;
    public final w92<Executor> g;
    public final w92<mg1> h;
    public final w92<ai0> i;
    public final w92<ScheduledExecutorService> j;

    public ih0(w92<Context> w92Var, w92<sg0> w92Var2, w92<ga2> w92Var3, w92<tm> w92Var4, w92<c.d.b.a.a.v.c> w92Var5, w92<yn2> w92Var6, w92<Executor> w92Var7, w92<mg1> w92Var8, w92<ai0> w92Var9, w92<ScheduledExecutorService> w92Var10) {
        this.f5190a = w92Var;
        this.f5191b = w92Var2;
        this.f5192c = w92Var3;
        this.f5193d = w92Var4;
        this.f5194e = w92Var5;
        this.f = w92Var6;
        this.g = w92Var7;
        this.h = w92Var8;
        this.i = w92Var9;
        this.j = w92Var10;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final hh0 a() {
        Context contextA = this.f5190a.a();
        sg0 sg0VarA = this.f5191b.a();
        ga2 ga2VarA = this.f5192c.a();
        tm tmVarB = ((pt) this.f5193d).b();
        c.d.b.a.a.v.c cVarA = iv.a();
        yn2 yn2VarA = this.f.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new hh0(contextA, sg0VarA, ga2VarA, tmVarB, cVarA, yn2VarA, dt1Var, ((i40) this.h).b(), this.i.a(), this.j.a());
    }
}
