package c.d.b.a.e.a;

import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class lc1 implements us1<yy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c31 f5811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ vz f5812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ mc1 f5813c;

    public lc1(mc1 mc1Var, c31 c31Var, vz vzVar) {
        this.f5813c = mc1Var;
        this.f5811a = c31Var;
        this.f5812b = vzVar;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        final xr2 xr2VarH0 = b.v.c.H0(th, this.f5812b.b().l);
        synchronized (this.f5813c) {
            this.f5813c.j = null;
            this.f5812b.a().K0(new s40(xr2VarH0));
            if (((Boolean) ct2.j.f.a(w2.F4)).booleanValue()) {
                this.f5813c.f6024b.execute(new Runnable(this, xr2VarH0) { // from class: c.d.b.a.e.a.kc1

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final lc1 f5594b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final xr2 f5595c;

                    {
                        this.f5594b = this;
                        this.f5595c = xr2VarH0;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        lc1 lc1Var = this.f5594b;
                        lc1Var.f5813c.f6026d.Q(this.f5595c);
                    }
                });
            }
            this.f5813c.h.M0(60);
            hu0.c(xr2VarH0.f8422b, th, "BannerAdLoader.onFailure");
            this.f5811a.zza();
        }
    }

    @Override // c.d.b.a.e.a.us1
    public final void b(yy yyVar) {
        yy yyVar2 = yyVar;
        synchronized (this.f5813c) {
            mc1 mc1Var = this.f5813c;
            mc1Var.j = null;
            mc1Var.f.removeAllViews();
            if (yyVar2.c() != null) {
                ViewParent parent = yyVar2.c().getParent();
                if (parent instanceof ViewGroup) {
                    k40 k40Var = yyVar2.f;
                    String str = k40Var != null ? k40Var.f5547b : "";
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 78);
                    sb.append("Banner view provided from ");
                    sb.append(str);
                    sb.append(" already has a parent view. Removing its old parent.");
                    b.v.c.t1(sb.toString());
                    ((ViewGroup) parent).removeView(yyVar2.c());
                }
            }
            o2<Boolean> o2Var = w2.F4;
            ct2 ct2Var = ct2.j;
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                n70 n70Var = yyVar2.g.f6618b;
                mc1 mc1Var2 = this.f5813c;
                m21 m21Var = mc1Var2.f6026d;
                p70 p70Var = n70Var.f6207a;
                p70Var.f6619c = m21Var;
                p70Var.f6620d = mc1Var2.f6027e;
            }
            this.f5813c.f.addView(yyVar2.c());
            this.f5811a.b(yyVar2);
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                mc1 mc1Var3 = this.f5813c;
                Executor executor = mc1Var3.f6024b;
                final m21 m21Var2 = mc1Var3.f6026d;
                m21Var2.getClass();
                executor.execute(new Runnable(m21Var2) { // from class: c.d.b.a.e.a.jc1

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final m21 f5369b;

                    {
                        this.f5369b = m21Var2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f5369b.m();
                    }
                });
            }
            this.f5813c.h.M0(yyVar2.h());
        }
    }
}
