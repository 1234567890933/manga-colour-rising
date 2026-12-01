package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.StateSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import b.b.h.i.g;
import b.b.i.a1;
import b.i.j.p;
import c.d.b.b.h.e;
import c.d.b.b.h.f;
import c.d.b.b.h.h;
import c.d.b.b.t.m;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class BottomNavigationView extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f10701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f10702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f10703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f10704e;
    public MenuInflater f;
    public b g;
    public a h;

    public interface a {
        void a(MenuItem menuItem);
    }

    public interface b {
    }

    public static class c extends b.k.a.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Bundle f10705d;

        public static class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new c[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f10705d = parcel.readBundle(classLoader == null ? c.class.getClassLoader() : classLoader);
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // b.k.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f1614b, i);
            parcel.writeBundle(this.f10705d);
        }
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        super(c.d.b.b.c0.a.a.a(context, attributeSet, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView), attributeSet, R.attr.bottomNavigationStyle);
        f fVar = new f();
        this.f10703d = fVar;
        Context context2 = getContext();
        c.d.b.b.h.c cVar = new c.d.b.b.h.c(context2);
        this.f10701b = cVar;
        e eVar = new e(context2);
        this.f10702c = eVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        eVar.setLayoutParams(layoutParams);
        fVar.f10062c = eVar;
        fVar.f10064e = 1;
        eVar.setPresenter(fVar);
        cVar.b(fVar, cVar.f874a);
        getContext();
        fVar.f10061b = cVar;
        fVar.f10062c.A = cVar;
        int[] iArr = c.d.b.b.b.f9907b;
        m.a(context2, attributeSet, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView);
        m.b(context2, attributeSet, iArr, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView, 8, 7);
        a1 a1Var = new a1(context2, context2.obtainStyledAttributes(attributeSet, iArr, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView));
        eVar.setIconTintList(a1Var.p(5) ? a1Var.c(5) : eVar.c(android.R.attr.textColorSecondary));
        setItemIconSize(a1Var.f(4, getResources().getDimensionPixelSize(R.dimen.design_bottom_navigation_icon_size)));
        if (a1Var.p(8)) {
            setItemTextAppearanceInactive(a1Var.m(8, 0));
        }
        if (a1Var.p(7)) {
            setItemTextAppearanceActive(a1Var.m(7, 0));
        }
        if (a1Var.p(9)) {
            setItemTextColor(a1Var.c(9));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            c.d.b.b.y.g gVar = new c.d.b.b.y.g();
            Drawable background = getBackground();
            if (background instanceof ColorDrawable) {
                gVar.q(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            gVar.f10263b.f10269b = new c.d.b.b.q.a(context2);
            gVar.y();
            AtomicInteger atomicInteger = p.f1567a;
            setBackground(gVar);
        }
        if (a1Var.p(1)) {
            setElevation(a1Var.f(1, 0));
        }
        getBackground().mutate().setTintList(c.d.b.b.a.m(context2, a1Var, 0));
        setLabelVisibilityMode(a1Var.k(10, -1));
        setItemHorizontalTranslationEnabled(a1Var.a(3, true));
        int iM = a1Var.m(2, 0);
        if (iM != 0) {
            eVar.setItemBackgroundRes(iM);
        } else {
            setItemRippleColor(c.d.b.b.a.m(context2, a1Var, 6));
        }
        if (a1Var.p(11)) {
            int iM2 = a1Var.m(11, 0);
            fVar.f10063d = true;
            getMenuInflater().inflate(iM2, cVar);
            fVar.f10063d = false;
            fVar.c0(true);
        }
        a1Var.f923b.recycle();
        addView(eVar, layoutParams);
        cVar.x(new c.d.b.b.h.g(this));
        c.d.b.b.a.i(this, new h(this));
    }

    private MenuInflater getMenuInflater() {
        if (this.f == null) {
            this.f = new b.b.h.f(getContext());
        }
        return this.f;
    }

    public Drawable getItemBackground() {
        return this.f10702c.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f10702c.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f10702c.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f10702c.getIconTintList();
    }

    public ColorStateList getItemRippleColor() {
        return this.f10704e;
    }

    public int getItemTextAppearanceActive() {
        return this.f10702c.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f10702c.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f10702c.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f10702c.getLabelVisibilityMode();
    }

    public int getMaxItemCount() {
        return 5;
    }

    public Menu getMenu() {
        return this.f10701b;
    }

    public int getSelectedItemId() {
        return this.f10702c.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof c.d.b.b.y.g) {
            c.d.b.b.a.A(this, (c.d.b.b.y.g) background);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.f1614b);
        g gVar = this.f10701b;
        Bundle bundle = cVar.f10705d;
        Objects.requireNonNull(gVar);
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || gVar.u.isEmpty()) {
            return;
        }
        for (WeakReference<b.b.h.i.m> weakReference : gVar.u) {
            b.b.h.i.m mVar = weakReference.get();
            if (mVar == null) {
                gVar.u.remove(weakReference);
            } else {
                int iY = mVar.Y();
                if (iY > 0 && (parcelable2 = (Parcelable) sparseParcelableArray.get(iY)) != null) {
                    mVar.a0(parcelable2);
                }
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableE0;
        c cVar = new c(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        cVar.f10705d = bundle;
        g gVar = this.f10701b;
        if (!gVar.u.isEmpty()) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            for (WeakReference<b.b.h.i.m> weakReference : gVar.u) {
                b.b.h.i.m mVar = weakReference.get();
                if (mVar == null) {
                    gVar.u.remove(weakReference);
                } else {
                    int iY = mVar.Y();
                    if (iY > 0 && (parcelableE0 = mVar.e0()) != null) {
                        sparseArray.put(iY, parcelableE0);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        }
        return cVar;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        c.d.b.b.a.z(this, f);
    }

    public void setItemBackground(Drawable drawable) {
        this.f10702c.setItemBackground(drawable);
        this.f10704e = null;
    }

    public void setItemBackgroundResource(int i) {
        this.f10702c.setItemBackgroundRes(i);
        this.f10704e = null;
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        e eVar = this.f10702c;
        if (eVar.k != z) {
            eVar.setItemHorizontalTranslationEnabled(z);
            this.f10703d.c0(false);
        }
    }

    public void setItemIconSize(int i) {
        this.f10702c.setItemIconSize(i);
    }

    public void setItemIconSizeRes(int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f10702c.setIconTintList(colorStateList);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        if (this.f10704e == colorStateList) {
            if (colorStateList != null || this.f10702c.getItemBackground() == null) {
                return;
            }
            this.f10702c.setItemBackground(null);
            return;
        }
        this.f10704e = colorStateList;
        if (colorStateList == null) {
            this.f10702c.setItemBackground(null);
        } else {
            this.f10702c.setItemBackground(new RippleDrawable(new ColorStateList(new int[][]{c.d.b.b.w.a.i, StateSet.NOTHING}, new int[]{c.d.b.b.w.a.a(colorStateList, c.d.b.b.w.a.f10254e), c.d.b.b.w.a.a(colorStateList, c.d.b.b.w.a.f10250a)}), null, null));
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.f10702c.setItemTextAppearanceActive(i);
    }

    public void setItemTextAppearanceInactive(int i) {
        this.f10702c.setItemTextAppearanceInactive(i);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f10702c.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f10702c.getLabelVisibilityMode() != i) {
            this.f10702c.setLabelVisibilityMode(i);
            this.f10703d.c0(false);
        }
    }

    public void setOnNavigationItemReselectedListener(a aVar) {
        this.h = aVar;
    }

    public void setOnNavigationItemSelectedListener(b bVar) {
        this.g = bVar;
    }

    public void setSelectedItemId(int i) {
        MenuItem menuItemFindItem = this.f10701b.findItem(i);
        if (menuItemFindItem == null || this.f10701b.s(menuItemFindItem, this.f10703d, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }
}
