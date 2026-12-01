package c.d.b.a.e.a;

import android.content.Context;
import android.view.View;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class m00 implements e60, k50 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ir f5950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wf1 f5951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final tm f5952e;

    @GuardedBy("this")
    public c.d.b.a.c.a f;

    @GuardedBy("this")
    public boolean g;

    public m00(Context context, ir irVar, wf1 wf1Var, tm tmVar) {
        this.f5949b = context;
        this.f5950c = irVar;
        this.f5951d = wf1Var;
        this.f5952e = tmVar;
    }

    public final synchronized void a() {
        c.d.b.a.c.a aVarC0;
        jg jgVar;
        kg kgVar;
        if (this.f5951d.N) {
            if (this.f5950c == null) {
                return;
            }
            c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
            if (uVar.v.h0(this.f5949b)) {
                tm tmVar = this.f5952e;
                int i = tmVar.f7520c;
                int i2 = tmVar.f7521d;
                StringBuilder sb = new StringBuilder(23);
                sb.append(i);
                sb.append(".");
                sb.append(i2);
                String string = sb.toString();
                String str = this.f5951d.P.a() + (-1) != 1 ? "javascript" : null;
                o2<Boolean> o2Var = w2.R2;
                ct2 ct2Var = ct2.j;
                if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                    if (this.f5951d.P.a() == 1) {
                        jgVar = jg.VIDEO;
                        kgVar = kg.DEFINED_BY_JAVASCRIPT;
                    } else {
                        jgVar = jg.HTML_DISPLAY;
                        kgVar = this.f5951d.f8147e == 1 ? kg.ONE_PIXEL : kg.BEGIN_TO_RENDER;
                    }
                    aVarC0 = uVar.v.a0(string, this.f5950c.c0(), "", "javascript", str, kgVar, jgVar, this.f5951d.g0);
                } else {
                    aVarC0 = uVar.v.c0(string, this.f5950c.c0(), "", "javascript", str);
                }
                this.f = aVarC0;
                View viewJ = this.f5950c.J();
                c.d.b.a.c.a aVar = this.f;
                if (aVar != null) {
                    uVar.v.g0(aVar, viewJ);
                    this.f5950c.H(this.f);
                    uVar.v.Z(this.f);
                    this.g = true;
                    if (((Boolean) ct2Var.f.a(w2.U2)).booleanValue()) {
                        this.f5950c.c("onSdkLoaded", new b.f.a());
                    }
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.k50
    public final synchronized void i() {
        ir irVar;
        if (!this.g) {
            a();
        }
        if (!this.f5951d.N || this.f == null || (irVar = this.f5950c) == null) {
            return;
        }
        irVar.c("onSdkImpression", new b.f.a());
    }

    @Override // c.d.b.a.e.a.e60
    public final synchronized void m() {
        if (this.g) {
            return;
        }
        a();
    }
}
