package c.d.b.a.e.a;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class rc0 implements q92<qc0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<gk> f7059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Context> f7060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<yk> f7061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<View> f7062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<fo2> f7063e;

    public rc0(w92<gk> w92Var, w92<Context> w92Var2, w92<yk> w92Var3, w92<View> w92Var4, w92<fo2> w92Var5) {
        this.f7059a = w92Var;
        this.f7060b = w92Var2;
        this.f7061c = w92Var3;
        this.f7062d = w92Var4;
        this.f7063e = w92Var5;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        gk gkVarA = ((ub0) this.f7059a).a();
        Context contextB = ((kh1) this.f7060b).b();
        yk ykVarA = this.f7061c.a();
        ir irVar = ((nb0) this.f7062d).f6227a.f5804b;
        return new qc0(gkVarA, contextB, ykVarA, irVar == null ? null : irVar.c0(), this.f7063e.a());
    }
}
