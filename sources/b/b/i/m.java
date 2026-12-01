package b.b.i;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f1021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y0 f1022b;

    public m(ImageView imageView) {
        this.f1021a = imageView;
    }

    public void a() {
        y0 y0Var;
        Drawable drawable = this.f1021a.getDrawable();
        if (drawable != null) {
            int[] iArr = g0.f978a;
        }
        if (drawable == null || (y0Var = this.f1022b) == null) {
            return;
        }
        j.f(drawable, y0Var, this.f1021a.getDrawableState());
    }

    public void b(AttributeSet attributeSet, int i) {
        int iM;
        Context context = this.f1021a.getContext();
        int[] iArr = b.b.b.f;
        a1 a1VarR = a1.r(context, attributeSet, iArr, i, 0);
        ImageView imageView = this.f1021a;
        b.i.j.p.o(imageView, imageView.getContext(), iArr, attributeSet, a1VarR.f923b, i, 0);
        try {
            Drawable drawable = this.f1021a.getDrawable();
            if (drawable == null && (iM = a1VarR.m(1, -1)) != -1 && (drawable = b.b.d.a.a.a(this.f1021a.getContext(), iM)) != null) {
                this.f1021a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                int[] iArr2 = g0.f978a;
            }
            if (a1VarR.p(2)) {
                this.f1021a.setImageTintList(a1VarR.c(2));
            }
            if (a1VarR.p(3)) {
                this.f1021a.setImageTintMode(g0.c(a1VarR.j(3, -1), null));
            }
        } finally {
            a1VarR.f923b.recycle();
        }
    }

    public void c(int i) {
        if (i != 0) {
            Drawable drawableA = b.b.d.a.a.a(this.f1021a.getContext(), i);
            if (drawableA != null) {
                int[] iArr = g0.f978a;
            }
            this.f1021a.setImageDrawable(drawableA);
        } else {
            this.f1021a.setImageDrawable(null);
        }
        a();
    }

    public void d(ColorStateList colorStateList) {
        if (this.f1022b == null) {
            this.f1022b = new y0();
        }
        y0 y0Var = this.f1022b;
        y0Var.f1097a = colorStateList;
        y0Var.f1100d = true;
        a();
    }

    public void e(PorterDuff.Mode mode) {
        if (this.f1022b == null) {
            this.f1022b = new y0();
        }
        y0 y0Var = this.f1022b;
        y0Var.f1098b = mode;
        y0Var.f1099c = true;
        a();
    }
}
