package c.d.b.a.e.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class o30 implements q92<tp1<wf1, c.d.b.a.a.v.b.l>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f6398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<tm> f6399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<mg1> f6400c;

    public o30(w92<Context> w92Var, w92<tm> w92Var2, w92<mg1> w92Var3) {
        this.f6398a = w92Var;
        this.f6399b = w92Var2;
        this.f6400c = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final /* bridge */ /* synthetic */ Object a() {
        final Context contextA = this.f6398a.a();
        final tm tmVarB = ((pt) this.f6399b).b();
        final mg1 mg1VarB = ((i40) this.f6400c).b();
        return new tp1(contextA, tmVarB, mg1VarB) { // from class: c.d.b.a.e.a.n30

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Context f6181a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final tm f6182b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final mg1 f6183c;

            {
                this.f6181a = contextA;
                this.f6182b = tmVarB;
                this.f6183c = mg1VarB;
            }

            @Override // c.d.b.a.e.a.tp1
            public final Object a(Object obj) {
                Context context = this.f6181a;
                tm tmVar = this.f6182b;
                mg1 mg1Var = this.f6183c;
                wf1 wf1Var = (wf1) obj;
                c.d.b.a.a.v.b.l lVar = new c.d.b.a.a.v.b.l(context);
                lVar.f3083b = wf1Var.A;
                lVar.f3086e = wf1Var.B.toString();
                lVar.f3085d = tmVar.f7519b;
                lVar.f3084c = mg1Var.f;
                return lVar;
            }
        };
    }
}
