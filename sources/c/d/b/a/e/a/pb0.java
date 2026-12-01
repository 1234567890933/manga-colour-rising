package c.d.b.a.e.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class pb0 implements q92<la0<e60>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f6642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<tm> f6643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<wf1> f6644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<mg1> f6645d;

    public pb0(lb0 lb0Var, w92<Context> w92Var, w92<tm> w92Var2, w92<wf1> w92Var3, w92<mg1> w92Var4) {
        this.f6642a = w92Var;
        this.f6643b = w92Var2;
        this.f6644c = w92Var3;
        this.f6645d = w92Var4;
    }

    @Override // c.d.b.a.e.a.w92
    public final /* bridge */ /* synthetic */ Object a() {
        final Context contextA = this.f6642a.a();
        final tm tmVarB = ((pt) this.f6643b).b();
        final wf1 wf1VarB = ((n10) this.f6644c).b();
        final mg1 mg1VarB = ((i40) this.f6645d).b();
        return new la0(new e60(contextA, tmVarB, wf1VarB, mg1VarB) { // from class: c.d.b.a.e.a.jb0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Context f5355b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final tm f5356c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final wf1 f5357d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final mg1 f5358e;

            {
                this.f5355b = contextA;
                this.f5356c = tmVarB;
                this.f5357d = wf1VarB;
                this.f5358e = mg1VarB;
            }

            @Override // c.d.b.a.e.a.e60
            public final void m() {
                c.d.b.a.a.v.u.B.m.a(this.f5355b, this.f5356c.f7519b, this.f5357d.B.toString(), this.f5358e.f);
            }
        }, zm.f);
    }
}
