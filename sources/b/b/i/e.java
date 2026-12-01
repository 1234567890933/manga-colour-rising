package b.b.i;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f962a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y0 f965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y0 f966e;
    public y0 f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f964c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f963b = j.a();

    public e(View view) {
        this.f962a = view;
    }

    public void a() {
        Drawable background = this.f962a.getBackground();
        if (background != null) {
            boolean z = true;
            if (this.f965d != null) {
                if (this.f == null) {
                    this.f = new y0();
                }
                y0 y0Var = this.f;
                y0Var.f1097a = null;
                y0Var.f1100d = false;
                y0Var.f1098b = null;
                y0Var.f1099c = false;
                View view = this.f962a;
                AtomicInteger atomicInteger = b.i.j.p.f1567a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    y0Var.f1100d = true;
                    y0Var.f1097a = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = this.f962a.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    y0Var.f1099c = true;
                    y0Var.f1098b = backgroundTintMode;
                }
                if (y0Var.f1100d || y0Var.f1099c) {
                    j.f(background, y0Var, this.f962a.getDrawableState());
                } else {
                    z = false;
                }
                if (z) {
                    return;
                }
            }
            y0 y0Var2 = this.f966e;
            if (y0Var2 != null) {
                j.f(background, y0Var2, this.f962a.getDrawableState());
                return;
            }
            y0 y0Var3 = this.f965d;
            if (y0Var3 != null) {
                j.f(background, y0Var3, this.f962a.getDrawableState());
            }
        }
    }

    public ColorStateList b() {
        y0 y0Var = this.f966e;
        if (y0Var != null) {
            return y0Var.f1097a;
        }
        return null;
    }

    public PorterDuff.Mode c() {
        y0 y0Var = this.f966e;
        if (y0Var != null) {
            return y0Var.f1098b;
        }
        return null;
    }

    public void d(AttributeSet attributeSet, int i) {
        Context context = this.f962a.getContext();
        int[] iArr = b.b.b.z;
        a1 a1VarR = a1.r(context, attributeSet, iArr, i, 0);
        View view = this.f962a;
        b.i.j.p.o(view, view.getContext(), iArr, attributeSet, a1VarR.f923b, i, 0);
        try {
            if (a1VarR.p(0)) {
                this.f964c = a1VarR.m(0, -1);
                ColorStateList colorStateListD = this.f963b.d(this.f962a.getContext(), this.f964c);
                if (colorStateListD != null) {
                    g(colorStateListD);
                }
            }
            if (a1VarR.p(1)) {
                this.f962a.setBackgroundTintList(a1VarR.c(1));
            }
            if (a1VarR.p(2)) {
                this.f962a.setBackgroundTintMode(g0.c(a1VarR.j(2, -1), null));
            }
        } finally {
            a1VarR.f923b.recycle();
        }
    }

    public void e() {
        this.f964c = -1;
        g(null);
        a();
    }

    public void f(int i) {
        this.f964c = i;
        j jVar = this.f963b;
        g(jVar != null ? jVar.d(this.f962a.getContext(), i) : null);
        a();
    }

    public void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f965d == null) {
                this.f965d = new y0();
            }
            y0 y0Var = this.f965d;
            y0Var.f1097a = colorStateList;
            y0Var.f1100d = true;
        } else {
            this.f965d = null;
        }
        a();
    }

    public void h(ColorStateList colorStateList) {
        if (this.f966e == null) {
            this.f966e = new y0();
        }
        y0 y0Var = this.f966e;
        y0Var.f1097a = colorStateList;
        y0Var.f1100d = true;
        a();
    }

    public void i(PorterDuff.Mode mode) {
        if (this.f966e == null) {
            this.f966e = new y0();
        }
        y0 y0Var = this.f966e;
        y0Var.f1098b = mode;
        y0Var.f1099c = true;
        a();
    }
}
