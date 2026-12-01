package c.d.b.a.e.a;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;

/* JADX INFO: loaded from: classes.dex */
public final class kx0 implements lc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tm f5742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ct1<ib0> f5743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wf1 f5744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ir f5745e;
    public final mg1 f;
    public final i8 g;
    public final boolean h;

    public /* synthetic */ kx0(Context context, tm tmVar, ct1 ct1Var, wf1 wf1Var, ir irVar, mg1 mg1Var, boolean z, i8 i8Var) {
        this.f5741a = context;
        this.f5742b = tmVar;
        this.f5743c = ct1Var;
        this.f5744d = wf1Var;
        this.f5745e = irVar;
        this.f = mg1Var;
        this.g = i8Var;
        this.h = z;
    }

    @Override // c.d.b.a.e.a.lc0
    public final void a(boolean z, Context context) {
        ib0 ib0Var = (ib0) hu0.y(this.f5743c);
        this.f5745e.C0(true);
        boolean zA = this.h ? this.g.a(false) : false;
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        c.d.b.a.a.v.b.g1 g1Var = uVar.f3184c;
        c.d.b.a.a.v.l lVar = new c.d.b.a.a.v.l(zA, c.d.b.a.a.v.b.g1.i(this.f5741a), this.h ? this.g.b() : false, this.h ? this.g.c() : 0.0f, z, this.f5744d.J, false);
        c.d.b.a.a.v.a.p pVar = uVar.f3183b;
        bc0 bc0VarJ = ib0Var.j();
        ir irVar = this.f5745e;
        wf1 wf1Var = this.f5744d;
        int i = wf1Var.L;
        tm tmVar = this.f5742b;
        String str = wf1Var.A;
        bg1 bg1Var = wf1Var.r;
        c.d.b.a.a.v.a.p.a(context, new AdOverlayInfoParcel(bc0VarJ, irVar, i, tmVar, str, lVar, bg1Var.f3707b, bg1Var.f3706a, this.f.f), true);
    }
}
