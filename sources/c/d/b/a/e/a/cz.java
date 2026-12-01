package c.d.b.a.e.a;

import android.content.Context;
import android.view.View;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class cz implements q92<bz> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<w00> f4009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Context> f4010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<xf1> f4011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<View> f4012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<ir> f4013e;
    public final w92<v00> f;
    public final w92<ue0> g;
    public final w92<qa0> h;
    public final w92<o11> i;
    public final w92<Executor> j;

    public cz(w92<w00> w92Var, w92<Context> w92Var2, w92<xf1> w92Var3, w92<View> w92Var4, w92<ir> w92Var5, w92<v00> w92Var6, w92<ue0> w92Var7, w92<qa0> w92Var8, w92<o11> w92Var9, w92<Executor> w92Var10) {
        this.f4009a = w92Var;
        this.f4010b = w92Var2;
        this.f4011c = w92Var3;
        this.f4012d = w92Var4;
        this.f4013e = w92Var5;
        this.f = w92Var6;
        this.g = w92Var7;
        this.h = w92Var8;
        this.i = w92Var9;
        this.j = w92Var10;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bz a() {
        w00 w00VarA = ((q20) this.f4009a).a();
        Context contextA = this.f4010b.a();
        xf1 xf1Var = ((iz) this.f4011c).f5285a.f4668c;
        Objects.requireNonNull(xf1Var, "Cannot return null from a non-@Nullable @Provides method");
        View view = ((hz) this.f4012d).f5100a.f4667b;
        Objects.requireNonNull(view, "Cannot return null from a non-@Nullable @Provides method");
        ir irVar = ((tz) this.f4013e).f7592a.f4669d;
        v00 v00Var = ((jz) this.f).f5506a.f4666a;
        Objects.requireNonNull(v00Var, "Cannot return null from a non-@Nullable @Provides method");
        return new bz(w00VarA, contextA, xf1Var, view, irVar, v00Var, ((yc0) this.g).b(), this.h.a(), p92.c(this.i), this.j.a());
    }
}
