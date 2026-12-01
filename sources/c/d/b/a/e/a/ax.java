package c.d.b.a.e.a;

import android.content.Context;
import android.view.View;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class ax implements q92<zw> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f3598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<ScheduledExecutorService> f3599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<hg1> f3600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<wf1> f3601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<bl1> f3602e;
    public final w92<ug1> f;
    public final w92<View> g;
    public final w92<ga2> h;
    public final w92<r3> i;
    public final w92<u3> j;

    public ax(w92<Context> w92Var, w92<Executor> w92Var2, w92<ScheduledExecutorService> w92Var3, w92<hg1> w92Var4, w92<wf1> w92Var5, w92<bl1> w92Var6, w92<ug1> w92Var7, w92<View> w92Var8, w92<ga2> w92Var9, w92<r3> w92Var10, w92<u3> w92Var11) {
        this.f3598a = w92Var;
        this.f3599b = w92Var3;
        this.f3600c = w92Var4;
        this.f3601d = w92Var5;
        this.f3602e = w92Var6;
        this.f = w92Var7;
        this.g = w92Var8;
        this.h = w92Var9;
        this.i = w92Var10;
        this.j = w92Var11;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        Context contextB = ((kh1) this.f3598a).b();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new zw(contextB, dt1Var, this.f3599b.a(), ((q10) this.f3600c).b(), ((n10) this.f3601d).b(), this.f3602e.a(), this.f.a(), this.g.a(), this.h.a(), this.i.a(), new u3());
    }
}
