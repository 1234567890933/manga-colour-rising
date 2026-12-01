package c.d.b.a.e.a;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class lj1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<ct1<?>> f5868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ tj1 f5869c;

    public /* synthetic */ lj1(tj1 tj1Var, Object obj, List list) {
        this.f5869c = tj1Var;
        this.f5867a = obj;
        this.f5868b = list;
    }

    public final <O> sj1<O> a(Callable<O> callable) {
        ws1 ws1VarV = hu0.v(this.f5868b);
        ct1 ct1VarA = ws1VarV.a(jj1.f5424a, zm.f);
        tj1 tj1Var = this.f5869c;
        return new sj1<>(tj1Var, this.f5867a, ct1VarA, this.f5868b, ws1VarV.a(callable, tj1Var.f7504a));
    }
}
