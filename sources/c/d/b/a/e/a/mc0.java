package c.d.b.a.e.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class mc0 implements e60, c.d.b.a.a.v.a.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ir f6020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wf1 f6021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final tm f6022e;
    public final fo2 f;
    public c.d.b.a.c.a g;

    public mc0(Context context, ir irVar, wf1 wf1Var, tm tmVar, fo2 fo2Var) {
        this.f6019b = context;
        this.f6020c = irVar;
        this.f6021d = wf1Var;
        this.f6022e = tmVar;
        this.f = fo2Var;
    }

    @Override // c.d.b.a.a.v.a.r
    public final void R2() {
    }

    @Override // c.d.b.a.a.v.a.r
    public final void f3(int i) {
        this.g = null;
    }

    @Override // c.d.b.a.a.v.a.r
    public final void h0() {
        ir irVar;
        if (this.g == null || (irVar = this.f6020c) == null) {
            return;
        }
        irVar.c("onSdkImpression", new b.f.a());
    }

    @Override // c.d.b.a.e.a.e60
    public final void m() {
        c.d.b.a.c.a aVarC0;
        kg kgVar;
        jg jgVar;
        fo2 fo2Var = this.f;
        if ((fo2Var == fo2.REWARD_BASED_VIDEO_AD || fo2Var == fo2.INTERSTITIAL || fo2Var == fo2.APP_OPEN) && this.f6021d.N && this.f6020c != null) {
            c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
            if (uVar.v.h0(this.f6019b)) {
                tm tmVar = this.f6022e;
                int i = tmVar.f7520c;
                int i2 = tmVar.f7521d;
                StringBuilder sb = new StringBuilder(23);
                sb.append(i);
                sb.append(".");
                sb.append(i2);
                String string = sb.toString();
                String str = this.f6021d.P.a() + (-1) != 1 ? "javascript" : null;
                o2<Boolean> o2Var = w2.R2;
                ct2 ct2Var = ct2.j;
                if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                    if (this.f6021d.P.a() == 1) {
                        jgVar = jg.VIDEO;
                        kgVar = kg.DEFINED_BY_JAVASCRIPT;
                    } else {
                        kgVar = this.f6021d.S == 2 ? kg.UNSPECIFIED : kg.BEGIN_TO_RENDER;
                        jgVar = jg.HTML_DISPLAY;
                    }
                    aVarC0 = uVar.v.a0(string, this.f6020c.c0(), "", "javascript", str, kgVar, jgVar, this.f6021d.g0);
                } else {
                    aVarC0 = uVar.v.c0(string, this.f6020c.c0(), "", "javascript", str);
                }
                this.g = aVarC0;
                if (aVarC0 != null) {
                    this.f6020c.J();
                    uVar.v.g0(this.g, this.f6020c.J());
                    this.f6020c.H(this.g);
                    uVar.v.Z(this.g);
                    if (((Boolean) ct2Var.f.a(w2.U2)).booleanValue()) {
                        this.f6020c.c("onSdkLoaded", new b.f.a());
                    }
                }
            }
        }
    }

    @Override // c.d.b.a.a.v.a.r
    public final void n3() {
    }

    @Override // c.d.b.a.a.v.a.r
    public final void p2() {
    }
}
