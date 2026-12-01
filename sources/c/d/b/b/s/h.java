package c.d.b.b.s;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import c.d.b.b.y.j;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.Objects;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class h extends e {

    public static class a extends c.d.b.b.y.g {
        public a(j jVar) {
            super(jVar);
        }

        @Override // c.d.b.b.y.g, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    public h(FloatingActionButton floatingActionButton, c.d.b.b.x.b bVar) {
        super(floatingActionButton, bVar);
    }

    @Override // c.d.b.b.s.e
    public float d() {
        return this.y.getElevation();
    }

    @Override // c.d.b.b.s.e
    public void e(Rect rect) {
        if (FloatingActionButton.this.m) {
            super.e(rect);
        } else {
            int sizeDimension = !u() ? (this.k - this.y.getSizeDimension()) / 2 : 0;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // c.d.b.b.s.e
    public void f(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable layerDrawable;
        j jVar = this.f10185a;
        Objects.requireNonNull(jVar);
        a aVar = new a(jVar);
        this.f10186b = aVar;
        aVar.setTintList(colorStateList);
        if (mode != null) {
            this.f10186b.setTintMode(mode);
        }
        this.f10186b.n(this.y.getContext());
        if (i > 0) {
            Context context = this.y.getContext();
            j jVar2 = this.f10185a;
            Objects.requireNonNull(jVar2);
            c.d.b.b.s.a aVar2 = new c.d.b.b.s.a(jVar2);
            Object obj = b.i.c.a.f1379a;
            int iA = b.i.c.a.d.a(context, R.color.design_fab_stroke_top_outer_color);
            int iA2 = b.i.c.a.d.a(context, R.color.design_fab_stroke_top_inner_color);
            int iA3 = b.i.c.a.d.a(context, R.color.design_fab_stroke_end_inner_color);
            int iA4 = b.i.c.a.d.a(context, R.color.design_fab_stroke_end_outer_color);
            aVar2.i = iA;
            aVar2.j = iA2;
            aVar2.k = iA3;
            aVar2.l = iA4;
            float f = i;
            if (aVar2.h != f) {
                aVar2.h = f;
                aVar2.f10171b.setStrokeWidth(f * 1.3333f);
                aVar2.n = true;
                aVar2.invalidateSelf();
            }
            aVar2.b(colorStateList);
            this.f10188d = aVar2;
            c.d.b.b.s.a aVar3 = this.f10188d;
            Objects.requireNonNull(aVar3);
            c.d.b.b.y.g gVar = this.f10186b;
            Objects.requireNonNull(gVar);
            layerDrawable = new LayerDrawable(new Drawable[]{aVar3, gVar});
        } else {
            this.f10188d = null;
            layerDrawable = this.f10186b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(c.d.b.b.w.a.b(colorStateList2), layerDrawable, null);
        this.f10187c = rippleDrawable;
        this.f10189e = rippleDrawable;
    }

    @Override // c.d.b.b.s.e
    public void i() {
    }

    @Override // c.d.b.b.s.e
    public void j() {
        w();
    }

    @Override // c.d.b.b.s.e
    public void k(int[] iArr) {
    }

    @Override // c.d.b.b.s.e
    public void l(float f, float f2, float f3) {
        int i = Build.VERSION.SDK_INT;
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(e.G, y(f, f3));
        stateListAnimator.addState(e.H, y(f, f2));
        stateListAnimator.addState(e.I, y(f, f2));
        stateListAnimator.addState(e.J, y(f, f2));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.y, "elevation", f).setDuration(0L));
        if (i <= 24) {
            FloatingActionButton floatingActionButton = this.y;
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
        }
        arrayList.add(ObjectAnimator.ofFloat(this.y, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(e.F);
        stateListAnimator.addState(e.K, animatorSet);
        stateListAnimator.addState(e.L, y(0.0f, 0.0f));
        this.y.setStateListAnimator(stateListAnimator);
        if (s()) {
            w();
        }
    }

    @Override // c.d.b.b.s.e
    public boolean o() {
        return false;
    }

    @Override // c.d.b.b.s.e
    public void q(ColorStateList colorStateList) {
        Drawable drawable = this.f10187c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(c.d.b.b.w.a.b(colorStateList));
        } else if (drawable != null) {
            drawable.setTintList(c.d.b.b.w.a.b(colorStateList));
        }
    }

    @Override // c.d.b.b.s.e
    public boolean s() {
        return FloatingActionButton.this.m || !u();
    }

    @Override // c.d.b.b.s.e
    public void v() {
    }

    public final Animator y(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.y, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.y, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(e.F);
        return animatorSet;
    }
}
