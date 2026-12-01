package c.d.b.a.e.a;

import c.d.b.a.e.a.b40;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ld1<R extends b40<? extends x00>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rh1 f5821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final nd1 f5822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final od1<R> f5823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f5824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public kd1 f5825e;

    public ld1(rh1 rh1Var, nd1 nd1Var, od1<R> od1Var, Executor executor) {
        this.f5821a = rh1Var;
        this.f5822b = nd1Var;
        this.f5823c = od1Var;
        this.f5824d = executor;
    }

    @Deprecated
    public final ai1 a() {
        mg1 mg1VarZza = this.f5823c.a(this.f5822b).d().zza();
        ds2 ds2Var = mg1VarZza.f6045d;
        String str = mg1VarZza.f;
        os2 os2Var = mg1VarZza.j;
        sh1 sh1Var = (sh1) this.f5821a;
        return new bi1(ds2Var, str, new bi(sh1Var.f7290b.f8380c).a().j, sh1Var.f7290b.i, os2Var);
    }
}
