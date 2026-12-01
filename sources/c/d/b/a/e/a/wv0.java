package c.d.b.a.e.a;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;

/* JADX INFO: loaded from: classes.dex */
public final class wv0 implements lc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final tm f8252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ct1<ky> f8253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wf1 f8254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ir f8255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mg1 f8256e;
    public final i8 f;
    public final boolean g;

    public wv0(tm tmVar, ct1<ky> ct1Var, wf1 wf1Var, ir irVar, mg1 mg1Var, boolean z, i8 i8Var) {
        this.f8252a = tmVar;
        this.f8253b = ct1Var;
        this.f8254c = wf1Var;
        this.f8255d = irVar;
        this.f8256e = mg1Var;
        this.g = z;
        this.f = i8Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    @Override // c.d.b.a.e.a.lc0
    public final void a(boolean z, Context context) {
        ky kyVar = (ky) hu0.y(this.f8253b);
        this.f8255d.C0(true);
        c.d.b.a.a.v.l lVar = new c.d.b.a.a.v.l(this.g ? this.f.a(true) : true, true, this.g ? this.f.b() : false, this.g ? this.f.c() : 0.0f, z, this.f8254c.J, false);
        c.d.b.a.a.v.a.p pVar = c.d.b.a.a.v.u.B.f3183b;
        bc0 bc0VarJ = kyVar.j();
        ir irVar = this.f8255d;
        int i = this.f8254c.L;
        if (i == -1) {
            os2 os2Var = this.f8256e.j;
            if (os2Var == null) {
                b.v.c.h1("Error setting app open orientation; no targeting orientation available.");
                i = this.f8254c.L;
            } else {
                int i2 = os2Var.f6543b;
                if (i2 == 1) {
                    i = 7;
                } else if (i2 == 2) {
                    i = 6;
                } else {
                    b.v.c.h1("Error setting app open orientation; no targeting orientation available.");
                    i = this.f8254c.L;
                }
            }
        }
        int i3 = i;
        tm tmVar = this.f8252a;
        wf1 wf1Var = this.f8254c;
        String str = wf1Var.A;
        bg1 bg1Var = wf1Var.r;
        c.d.b.a.a.v.a.p.a(context, new AdOverlayInfoParcel(bc0VarJ, irVar, i3, tmVar, str, lVar, bg1Var.f3707b, bg1Var.f3706a, this.f8256e.f), true);
    }
}
