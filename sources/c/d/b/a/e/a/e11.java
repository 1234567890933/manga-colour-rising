package c.d.b.a.e.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class e11 implements q92<d11> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f4235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<dc0> f4236b;

    public e11(w92<Context> w92Var, w92<dc0> w92Var2) {
        this.f4235a = w92Var;
        this.f4236b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final d11 a() {
        return new d11(this.f4235a.a(), this.f4236b.a());
    }
}
