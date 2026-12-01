package c.d.b.a.e.a;

import android.os.Bundle;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class ny0 extends my0<yy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ct f6369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c40 f6370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v01 f6371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s80 f6372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final uc0 f6373e;
    public final e70 f;
    public final ViewGroup g;

    public ny0(ct ctVar, c40 c40Var, v01 v01Var, s80 s80Var, uc0 uc0Var, e70 e70Var, ViewGroup viewGroup) {
        this.f6369a = ctVar;
        this.f6370b = c40Var;
        this.f6371c = v01Var;
        this.f6372d = s80Var;
        this.f6373e = uc0Var;
        this.f = e70Var;
        this.g = viewGroup;
    }

    @Override // c.d.b.a.e.a.my0
    public final ct1<yy> c(mg1 mg1Var, Bundle bundle) {
        mu muVarL = this.f6369a.l();
        c40 c40Var = this.f6370b;
        c40Var.f3839b = mg1Var;
        c40Var.f3840c = bundle;
        muVarL.f6144b = new d40(c40Var);
        muVarL.f6143a = this.f6372d;
        muVarL.f6145c = this.f6371c;
        muVarL.f = this.f6373e;
        muVarL.f6146d = new q00(this.f);
        muVarL.f6147e = new vy(this.g);
        b20<yy> b20VarB = muVarL.d().b();
        return b20VarB.c(b20VarB.b());
    }
}
