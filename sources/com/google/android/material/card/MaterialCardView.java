package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import b.i.j.p;
import c.d.b.b.b;
import c.d.b.b.t.m;
import c.d.b.b.y.g;
import c.d.b.b.y.j;
import c.d.b.b.y.n;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, n {
    public static final int[] p = {R.attr.state_checkable};
    public static final int[] q = {R.attr.state_checked};
    public static final int[] r = {tech.maryandrew.mangacolorizer.R.attr.state_dragged};
    public final c.d.b.b.k.a k;
    public boolean l;
    public boolean m;
    public boolean n;
    public a o;

    public interface a {
        void a(MaterialCardView materialCardView, boolean z);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        super(c.d.b.b.c0.a.a.a(context, attributeSet, tech.maryandrew.mangacolorizer.R.attr.materialCardViewStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_CardView), attributeSet, tech.maryandrew.mangacolorizer.R.attr.materialCardViewStyle);
        this.m = false;
        this.n = false;
        this.l = true;
        TypedArray typedArrayD = m.d(getContext(), attributeSet, b.s, tech.maryandrew.mangacolorizer.R.attr.materialCardViewStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_CardView, new int[0]);
        c.d.b.b.k.a aVar = new c.d.b.b.k.a(this, attributeSet, tech.maryandrew.mangacolorizer.R.attr.materialCardViewStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_CardView);
        this.k = aVar;
        aVar.f10079c.q(super.getCardBackgroundColor());
        aVar.f10078b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        aVar.k();
        ColorStateList colorStateListL = c.d.b.b.a.l(aVar.f10077a.getContext(), typedArrayD, 10);
        aVar.m = colorStateListL;
        if (colorStateListL == null) {
            aVar.m = ColorStateList.valueOf(-1);
        }
        aVar.g = typedArrayD.getDimensionPixelSize(11, 0);
        boolean z = typedArrayD.getBoolean(0, false);
        aVar.s = z;
        aVar.f10077a.setLongClickable(z);
        aVar.k = c.d.b.b.a.l(aVar.f10077a.getContext(), typedArrayD, 5);
        aVar.g(c.d.b.b.a.n(aVar.f10077a.getContext(), typedArrayD, 2));
        aVar.f = typedArrayD.getDimensionPixelSize(4, 0);
        aVar.f10081e = typedArrayD.getDimensionPixelSize(3, 0);
        ColorStateList colorStateListL2 = c.d.b.b.a.l(aVar.f10077a.getContext(), typedArrayD, 6);
        aVar.j = colorStateListL2;
        if (colorStateListL2 == null) {
            aVar.j = ColorStateList.valueOf(c.d.b.b.a.k(aVar.f10077a, tech.maryandrew.mangacolorizer.R.attr.colorControlHighlight));
        }
        ColorStateList colorStateListL3 = c.d.b.b.a.l(aVar.f10077a.getContext(), typedArrayD, 1);
        aVar.f10080d.q(colorStateListL3 == null ? ColorStateList.valueOf(0) : colorStateListL3);
        aVar.m();
        aVar.f10079c.p(aVar.f10077a.getCardElevation());
        aVar.n();
        aVar.f10077a.setBackgroundInternal(aVar.f(aVar.f10079c));
        Drawable drawableE = aVar.f10077a.isClickable() ? aVar.e() : aVar.f10080d;
        aVar.h = drawableE;
        aVar.f10077a.setForeground(aVar.f(drawableE));
        typedArrayD.recycle();
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.k.f10079c.getBounds());
        return rectF;
    }

    public final void d() {
        c.d.b.b.k.a aVar;
        Drawable drawable;
        if (Build.VERSION.SDK_INT <= 26 || (drawable = (aVar = this.k).n) == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        int i = bounds.bottom;
        aVar.n.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
        aVar.n.setBounds(bounds.left, bounds.top, bounds.right, i);
    }

    public boolean e() {
        c.d.b.b.k.a aVar = this.k;
        return aVar != null && aVar.s;
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.k.f10079c.f10263b.f10271d;
    }

    public ColorStateList getCardForegroundColor() {
        return this.k.f10080d.f10263b.f10271d;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.k.i;
    }

    public int getCheckedIconMargin() {
        return this.k.f10081e;
    }

    public int getCheckedIconSize() {
        return this.k.f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.k.k;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.k.f10078b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.k.f10078b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.k.f10078b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.k.f10078b.top;
    }

    public float getProgress() {
        return this.k.f10079c.f10263b.k;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.k.f10079c.l();
    }

    public ColorStateList getRippleColor() {
        return this.k.j;
    }

    public j getShapeAppearanceModel() {
        return this.k.l;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.k.m;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.k.m;
    }

    public int getStrokeWidth() {
        return this.k.g;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        c.d.b.b.a.A(this, this.k.f10079c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 3);
        if (e()) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, p);
        }
        if (isChecked()) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, q);
        }
        if (this.n) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, r);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(e());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        super.onMeasure(i, i2);
        c.d.b.b.k.a aVar = this.k;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (aVar.o != null) {
            int i5 = aVar.f10081e;
            int i6 = aVar.f;
            int iCeil = (measuredWidth - i5) - i6;
            int iCeil2 = (measuredHeight - i5) - i6;
            if (aVar.f10077a.getUseCompatPadding()) {
                iCeil2 -= (int) Math.ceil(aVar.d() * 2.0f);
                iCeil -= (int) Math.ceil(aVar.c() * 2.0f);
            }
            int i7 = iCeil2;
            int i8 = aVar.f10081e;
            MaterialCardView materialCardView = aVar.f10077a;
            AtomicInteger atomicInteger = p.f1567a;
            if (materialCardView.getLayoutDirection() == 1) {
                i4 = iCeil;
                i3 = i8;
            } else {
                i3 = iCeil;
                i4 = i8;
            }
            aVar.o.setLayerInset(2, i3, aVar.f10081e, i4, i7);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.l) {
            if (!this.k.r) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.k.r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i) {
        c.d.b.b.k.a aVar = this.k;
        aVar.f10079c.q(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        c.d.b.b.k.a aVar = this.k;
        aVar.f10079c.p(aVar.f10077a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        g gVar = this.k.f10080d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        gVar.q(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.k.s = z;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.m != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.k.g(drawable);
    }

    public void setCheckedIconMargin(int i) {
        this.k.f10081e = i;
    }

    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.k.f10081e = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconResource(int i) {
        this.k.g(b.b.d.a.a.a(getContext(), i));
    }

    public void setCheckedIconSize(int i) {
        this.k.f = i;
    }

    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.k.f = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        c.d.b.b.k.a aVar = this.k;
        aVar.k = colorStateList;
        Drawable drawable = aVar.i;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        c.d.b.b.k.a aVar = this.k;
        if (aVar != null) {
            Drawable drawable = aVar.h;
            Drawable drawableE = aVar.f10077a.isClickable() ? aVar.e() : aVar.f10080d;
            aVar.h = drawableE;
            if (drawable != drawableE) {
                if (aVar.f10077a.getForeground() instanceof InsetDrawable) {
                    ((InsetDrawable) aVar.f10077a.getForeground()).setDrawable(drawableE);
                } else {
                    aVar.f10077a.setForeground(aVar.f(drawableE));
                }
            }
        }
    }

    public void setDragged(boolean z) {
        if (this.n != z) {
            this.n = z;
            refreshDrawableState();
            d();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.k.l();
    }

    public void setOnCheckedChangeListener(a aVar) {
        this.o = aVar;
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        this.k.l();
        this.k.k();
    }

    public void setProgress(float f) {
        c.d.b.b.k.a aVar = this.k;
        aVar.f10079c.r(f);
        g gVar = aVar.f10080d;
        if (gVar != null) {
            gVar.r(f);
        }
        g gVar2 = aVar.q;
        if (gVar2 != null) {
            gVar2.r(f);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        c.d.b.b.k.a aVar = this.k;
        aVar.h(aVar.l.e(f));
        aVar.h.invalidateSelf();
        if (aVar.j() || aVar.i()) {
            aVar.k();
        }
        if (aVar.j()) {
            aVar.l();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        c.d.b.b.k.a aVar = this.k;
        aVar.j = colorStateList;
        aVar.m();
    }

    public void setRippleColorResource(int i) {
        c.d.b.b.k.a aVar = this.k;
        Context context = getContext();
        ThreadLocal<TypedValue> threadLocal = b.b.d.a.a.f776a;
        aVar.j = context.getColorStateList(i);
        aVar.m();
    }

    @Override // c.d.b.b.y.n
    public void setShapeAppearanceModel(j jVar) {
        setClipToOutline(jVar.d(getBoundsAsRectF()));
        this.k.h(jVar);
    }

    public void setStrokeColor(int i) {
        c.d.b.b.k.a aVar = this.k;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        if (aVar.m == colorStateListValueOf) {
            return;
        }
        aVar.m = colorStateListValueOf;
        aVar.n();
    }

    public void setStrokeWidth(int i) {
        c.d.b.b.k.a aVar = this.k;
        if (i == aVar.g) {
            return;
        }
        aVar.g = i;
        aVar.n();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        this.k.l();
        this.k.k();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (e() && isEnabled()) {
            this.m = !this.m;
            refreshDrawableState();
            d();
            a aVar = this.o;
            if (aVar != null) {
                aVar.a(this, this.m);
            }
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.k.f10079c.q(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        c.d.b.b.k.a aVar = this.k;
        if (aVar.m == colorStateList) {
            return;
        }
        aVar.m = colorStateList;
        aVar.n();
    }
}
