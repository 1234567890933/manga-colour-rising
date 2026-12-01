package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class jf0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.b.a.a.v.b.v0 f5389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mg1 f5390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pe0 f5391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ke0 f5392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final uf0 f5393e;
    public final cg0 f;
    public final Executor g;
    public final Executor h;
    public final b5 i;
    public final he0 j;

    public jf0(c.d.b.a.a.v.b.v0 v0Var, mg1 mg1Var, pe0 pe0Var, ke0 ke0Var, uf0 uf0Var, cg0 cg0Var, Executor executor, Executor executor2, he0 he0Var) {
        this.f5389a = v0Var;
        this.f5390b = mg1Var;
        this.i = mg1Var.i;
        this.f5391c = pe0Var;
        this.f5392d = ke0Var;
        this.f5393e = uf0Var;
        this.f = cg0Var;
        this.g = executor;
        this.h = executor2;
        this.j = he0Var;
    }

    public static void c(RelativeLayout.LayoutParams layoutParams, int i) {
        if (i == 0) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else if (i == 2) {
            layoutParams.addRule(12);
            layoutParams.addRule(11);
        } else if (i != 3) {
            layoutParams.addRule(10);
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
    }

    public final void a(eg0 eg0Var) {
        if (eg0Var == null) {
            return;
        }
        Context context = eg0Var.T1().getContext();
        if (b.v.c.u1(context, this.f5391c.f6653a)) {
            if (!(context instanceof Activity)) {
                b.v.c.h1("Activity context is needed for policy validator.");
                return;
            }
            if (this.f == null || eg0Var.X() == null) {
                return;
            }
            try {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                windowManager.addView(this.f.a(eg0Var.X(), windowManager), b.v.c.v1());
            } catch (tr e2) {
                b.v.c.O0("web view can not be obtained", e2);
            }
        }
    }

    public final boolean b(ViewGroup viewGroup) {
        View viewF = this.f5392d.f();
        if (viewF == null) {
            return false;
        }
        viewGroup.removeAllViews();
        if (viewF.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewF.getParent()).removeView(viewF);
        }
        viewGroup.addView(viewF, ((Boolean) ct2.j.f.a(w2.Q1)).booleanValue() ? new FrameLayout.LayoutParams(-1, -1, 17) : new FrameLayout.LayoutParams(-2, -2, 17));
        return true;
    }
}
