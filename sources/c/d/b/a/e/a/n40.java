package c.d.b.a.e.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class n40 implements q92<yj> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f6192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<tm> f6193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<wf1> f6194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<vj> f6195d;

    public n40(m40 m40Var, w92<Context> w92Var, w92<tm> w92Var2, w92<wf1> w92Var3, w92<vj> w92Var4) {
        this.f6192a = w92Var;
        this.f6193b = w92Var2;
        this.f6194c = w92Var3;
        this.f6195d = w92Var4;
    }

    @Override // c.d.b.a.e.a.w92
    public final /* bridge */ /* synthetic */ Object a() {
        Context contextA = this.f6192a.a();
        tm tmVarB = ((pt) this.f6193b).b();
        wf1 wf1VarB = ((n10) this.f6194c).b();
        vj vjVar = new vj();
        wj wjVar = wf1VarB.z;
        if (wjVar != null) {
            return new tj(contextA, tmVarB, wjVar, wf1VarB.r.f3707b, vjVar, null);
        }
        return null;
    }
}
