package c.d.b.a.e.a;

import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class fi0 extends x9 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, x4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f4560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a1 f4561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public fe0 f4562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4563e = false;
    public boolean f = false;

    public fi0(fe0 fe0Var, ke0 ke0Var) {
        this.f4560b = ke0Var.f();
        this.f4561c = ke0Var.s();
        this.f4562d = fe0Var;
        if (ke0Var.i() != null) {
            ke0Var.i().I(this);
        }
    }

    public static final void E3(aa aaVar, int i) {
        try {
            aaVar.G(i);
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    public final void D3(c.d.b.a.c.a aVar, aa aaVar) {
        b.v.c.e("#008 Must be called on the main UI thread.");
        if (this.f4563e) {
            b.v.c.n1("Instream ad can not be shown after destroy().");
            E3(aaVar, 2);
            return;
        }
        View view = this.f4560b;
        if (view == null || this.f4561c == null) {
            String str = view == null ? "can not get video view." : "can not get video controller.";
            b.v.c.n1(str.length() != 0 ? "Instream internal error: ".concat(str) : new String("Instream internal error: "));
            E3(aaVar, 0);
            return;
        }
        if (this.f) {
            b.v.c.n1("Instream ad should not be used again.");
            E3(aaVar, 1);
            return;
        }
        this.f = true;
        g();
        ((ViewGroup) c.d.b.a.c.b.J1(aVar)).addView(this.f4560b, new ViewGroup.LayoutParams(-1, -1));
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        ln lnVar = uVar.A;
        ln.a(this.f4560b, this);
        ln lnVar2 = uVar.A;
        ln.b(this.f4560b, this);
        f();
        try {
            aaVar.c();
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    public final void b() {
        b.v.c.e("#008 Must be called on the main UI thread.");
        g();
        fe0 fe0Var = this.f4562d;
        if (fe0Var != null) {
            fe0Var.b();
        }
        this.f4562d = null;
        this.f4560b = null;
        this.f4561c = null;
        this.f4563e = true;
    }

    public final void f() {
        View view;
        fe0 fe0Var = this.f4562d;
        if (fe0Var == null || (view = this.f4560b) == null) {
            return;
        }
        fe0Var.m(view, Collections.emptyMap(), Collections.emptyMap(), fe0.n(this.f4560b));
    }

    public final void g() {
        View view = this.f4560b;
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f4560b);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        f();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        f();
    }
}
