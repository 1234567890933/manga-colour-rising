package c.d.b.a.e.a;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class of extends uf {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6465e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final Object k;
    public final ir l;
    public final Activity m;
    public ws n;
    public ImageView o;
    public LinearLayout p;
    public final fk0 q;
    public PopupWindow r;
    public RelativeLayout s;
    public ViewGroup t;

    static {
        Set setS0 = b.v.c.s0(7, false);
        Collections.addAll(setS0, "top-left", "top-right", "top-center", "center", "bottom-left", "bottom-right", "bottom-center");
        Collections.unmodifiableSet(setS0);
    }

    public of(ir irVar, fk0 fk0Var) {
        super(irVar, "resize");
        this.f6463c = "top-right";
        this.f6464d = true;
        this.f6465e = 0;
        this.f = 0;
        this.g = -1;
        this.h = 0;
        this.i = 0;
        this.j = -1;
        this.k = new Object();
        this.l = irVar;
        this.m = irVar.h();
        this.q = fk0Var;
    }

    public final void f(boolean z) {
        synchronized (this.k) {
            try {
                PopupWindow popupWindow = this.r;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                    this.s.removeView((View) this.l);
                    ViewGroup viewGroup = this.t;
                    if (viewGroup != null) {
                        viewGroup.removeView(this.o);
                        this.t.addView((View) this.l);
                        this.l.a0(this.n);
                    }
                    if (z) {
                        d("default");
                        fk0 fk0Var = this.q;
                        if (fk0Var != null) {
                            fk0Var.f4579a.f4799b.K0(r50.f7014a);
                        }
                    }
                    this.r = null;
                    this.s = null;
                    this.t = null;
                    this.p = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
