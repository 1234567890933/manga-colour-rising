package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class ry0 extends my0<mj0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ct f7174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c40 f7175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s80 f7176c;

    public ry0(ct ctVar, c40 c40Var, s80 s80Var) {
        this.f7174a = ctVar;
        this.f7175b = c40Var;
        this.f7176c = s80Var;
    }

    @Override // c.d.b.a.e.a.my0
    public final ct1<mj0> c(mg1 mg1Var, Bundle bundle) {
        dv dvVarT = this.f7174a.t();
        c40 c40Var = this.f7175b;
        c40Var.f3839b = mg1Var;
        c40Var.f3840c = bundle;
        dvVarT.f4198b = new d40(c40Var);
        dvVarT.f4197a = this.f7176c;
        b20<mj0> b20VarB = dvVarT.d().b();
        return b20VarB.c(b20VarB.b());
    }
}
