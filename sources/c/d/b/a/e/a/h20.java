package c.d.b.a.e.a;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public final class h20 implements q92<vl> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<c.d.b.a.b.k.b> f4909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<em> f4910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<mg1> f4911c;

    public h20(w92<c.d.b.a.b.k.b> w92Var, w92<em> w92Var2, w92<mg1> w92Var3) {
        this.f4909a = w92Var;
        this.f4910b = w92Var2;
        this.f4911c = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        String string;
        c.d.b.a.b.k.b bVarA = this.f4909a.a();
        em emVarA = ((lh1) this.f4910b).a();
        String str = ((i40) this.f4911c).b().f;
        cm cmVar = emVarA.f4360c;
        synchronized (cmVar) {
            string = cmVar.f3934a.toString();
            cmVar.f3934a = cmVar.f3934a.add(BigInteger.ONE);
            cmVar.f3935b = string;
        }
        return new vl(bVarA, emVarA, string, str);
    }
}
