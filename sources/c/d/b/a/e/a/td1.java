package c.d.b.a.e.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class td1 implements q92<pd1<pj0, mj0>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f7463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<nh1> f7464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<ei1> f7465c;

    public td1(w92<Context> w92Var, w92<nh1> w92Var2, w92<ei1> w92Var3) {
        this.f7463a = w92Var;
        this.f7464b = w92Var2;
        this.f7465c = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final pd1<pj0, mj0> a() {
        Context contextA = this.f7463a.a();
        nh1 nh1VarA = this.f7464b.a();
        ei1 ei1VarA = this.f7465c.a();
        if (((Integer) ct2.j.f.a(w2.O3)).intValue() <= 0) {
            return new fd1();
        }
        di1 di1VarA = ei1VarA.a(vh1.Rewarded, contextA, nh1VarA, new uc1(new qc1()));
        gd1 gd1Var = new gd1(new fd1());
        rh1 rh1Var = di1VarA.f4115a;
        dt1 dt1Var = zm.f8791a;
        return new xc1(gd1Var, new dd1(rh1Var, dt1Var), di1VarA.f4116b, dt1Var);
    }
}
