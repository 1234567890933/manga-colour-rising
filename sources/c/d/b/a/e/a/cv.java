package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class cv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f3983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<pd1<pj0, mj0>> f3984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<bf1> f3985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<ig1> f3986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<kf1> f3987e;
    public final w92<sf1> f;
    public final w92<String> g;
    public final w92<of1> h;
    public final /* synthetic */ hv i;

    public cv(hv hvVar, Context context, String str) {
        this.i = hvVar;
        Objects.requireNonNull(context, "instance cannot be null");
        r92 r92Var = new r92(context);
        this.f3983a = r92Var;
        w92<nh1> w92Var = hvVar.r0;
        td1 td1Var = new td1(r92Var, w92Var, hvVar.s0);
        this.f3984b = td1Var;
        cf1 cf1Var = new cf1(w92Var);
        Object obj = p92.f6633c;
        w92<bf1> p92Var = cf1Var instanceof p92 ? cf1Var : new p92<>(cf1Var);
        this.f3985c = p92Var;
        kg1 kg1Var = jg1.f5402a;
        w92<ig1> p92Var2 = kg1Var instanceof p92 ? kg1Var : new p92(kg1Var);
        this.f3986d = p92Var2;
        lf1 lf1Var = new lf1(r92Var, hvVar.o, hvVar.M, td1Var, p92Var, ng1.f6258a, p92Var2);
        w92<kf1> p92Var3 = lf1Var instanceof p92 ? lf1Var : new p92(lf1Var);
        this.f3987e = p92Var3;
        w92<sf1> uf1Var = new uf1(p92Var3, p92Var, p92Var2);
        this.f = uf1Var instanceof p92 ? uf1Var : new p92(uf1Var);
        q92 q92VarC = r92.c(str);
        this.g = q92VarC;
        w92<of1> pf1Var = new pf1(q92VarC, p92Var3, r92Var, p92Var, p92Var2);
        this.h = pf1Var instanceof p92 ? pf1Var : new p92(pf1Var);
    }
}
