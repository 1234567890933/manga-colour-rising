package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class ky0 extends my0<e10> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ct f5746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uc0 f5747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c40 f5748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s80 f5749d;

    public ky0(ct ctVar, uc0 uc0Var, c40 c40Var, s80 s80Var) {
        this.f5746a = ctVar;
        this.f5747b = uc0Var;
        this.f5748c = c40Var;
        this.f5749d = s80Var;
    }

    @Override // c.d.b.a.e.a.my0
    public final ct1<e10> c(mg1 mg1Var, Bundle bundle) {
        zt ztVarS = this.f5746a.s();
        c40 c40Var = this.f5748c;
        c40Var.f3839b = mg1Var;
        c40Var.f3840c = bundle;
        ztVarS.f8842b = new d40(c40Var);
        ztVarS.f8841a = this.f5749d;
        ztVarS.f8843c = this.f5747b;
        ztVarS.f8844d = new vy(null);
        b20<e10> b20VarA = ztVarS.d().a();
        return b20VarA.c(b20VarA.b());
    }
}
