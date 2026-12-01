package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class py0 extends my0<hb0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ct f6777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c40 f6778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v01 f6779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s80 f6780d;

    public py0(ct ctVar, c40 c40Var, v01 v01Var, s80 s80Var) {
        this.f6777a = ctVar;
        this.f6778b = c40Var;
        this.f6779c = v01Var;
        this.f6780d = s80Var;
    }

    @Override // c.d.b.a.e.a.my0
    public final ct1<hb0> c(mg1 mg1Var, Bundle bundle) {
        vu vuVarQ = this.f6777a.q();
        c40 c40Var = this.f6778b;
        c40Var.f3839b = mg1Var;
        c40Var.f3840c = bundle;
        vuVarQ.f8029b = new d40(c40Var);
        vuVarQ.f8028a = this.f6780d;
        vuVarQ.f8030c = this.f6779c;
        b20<hb0> b20VarB = vuVarQ.d().b();
        return b20VarB.c(b20VarB.b());
    }
}
