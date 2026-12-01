package c.d.b.a.e.a;

import android.content.Context;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class mi0 extends y5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ke0 f6062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public jf0 f6063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public fe0 f6064e;

    public mi0(Context context, ke0 ke0Var, jf0 jf0Var, fe0 fe0Var) {
        this.f6061b = context;
        this.f6062c = ke0Var;
        this.f6063d = jf0Var;
        this.f6064e = fe0Var;
    }

    public final void D3(String str) {
        fe0 fe0Var = this.f6064e;
        if (fe0Var != null) {
            synchronized (fe0Var) {
                fe0Var.k.i0(str);
            }
        }
    }

    public final void E3() {
        String str;
        ke0 ke0Var = this.f6062c;
        synchronized (ke0Var) {
            str = ke0Var.u;
        }
        if ("Google".equals(str)) {
            b.v.c.t1("Illegal argument specified for omid partner name.");
            return;
        }
        fe0 fe0Var = this.f6064e;
        if (fe0Var != null) {
            fe0Var.c(str, false);
        }
    }

    @Override // c.d.b.a.e.a.z5
    public final boolean H(c.d.b.a.c.a aVar) {
        jf0 jf0Var;
        Object objJ1 = c.d.b.a.c.b.J1(aVar);
        if (!(objJ1 instanceof ViewGroup) || (jf0Var = this.f6063d) == null || !jf0Var.b((ViewGroup) objJ1)) {
            return false;
        }
        this.f6062c.i().P(new li0(this));
        return true;
    }

    @Override // c.d.b.a.e.a.z5
    public final String f() {
        return this.f6062c.h();
    }

    public final void h() {
        fe0 fe0Var = this.f6064e;
        if (fe0Var != null) {
            synchronized (fe0Var) {
                if (!fe0Var.u) {
                    fe0Var.k.m();
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.z5
    public final c.d.b.a.c.a m() {
        return new c.d.b.a.c.b(this.f6061b);
    }
}
