package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class w71 implements q92<u71> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<ScheduledExecutorService> f8095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<String> f8096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<k11> f8097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<Context> f8098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<mg1> f8099e;
    public final w92<f11> f;

    public w71(w92<dt1> w92Var, w92<ScheduledExecutorService> w92Var2, w92<String> w92Var3, w92<k11> w92Var4, w92<Context> w92Var5, w92<mg1> w92Var6, w92<f11> w92Var7) {
        this.f8095a = w92Var2;
        this.f8096b = w92Var3;
        this.f8097c = w92Var4;
        this.f8098d = w92Var5;
        this.f8099e = w92Var6;
        this.f = w92Var7;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new u71(dt1Var, this.f8095a.a(), this.f8096b.a(), this.f8097c.a(), this.f8098d.a(), ((i40) this.f8099e).b(), this.f.a());
    }
}
