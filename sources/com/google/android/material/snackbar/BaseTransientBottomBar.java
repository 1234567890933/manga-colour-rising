package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b.i.j.a0;
import c.d.b.b.z.j;
import c.d.b.b.z.k;
import c.d.b.b.z.l;
import c.d.b.b.z.m;
import c.d.b.b.z.n;
import c.d.b.b.z.p;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {
    public static final String q = "BaseTransientBottomBar";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f10760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f10761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f10762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f10763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10764e;
    public Rect g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public final AccessibilityManager m;
    public static final int[] p = {R.attr.snackbarStyle};
    public static final Handler o = new Handler(Looper.getMainLooper(), new a());
    public final Runnable f = new b();
    public p.b n = new e();

    public static class Behavior extends SwipeDismissBehavior<View> {
        public final f i = new f(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean B(View view) {
            Objects.requireNonNull(this.i);
            return view instanceof i;
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean j(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            f fVar = this.i;
            Objects.requireNonNull(fVar);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    p.b().f(fVar.f10769a);
                }
            } else if (coordinatorLayout.q(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                p.b().e(fVar.f10769a);
            }
            return super.j(coordinatorLayout, view, motionEvent);
        }
    }

    public static class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    return false;
                }
                BaseTransientBottomBar baseTransientBottomBar = (BaseTransientBottomBar) message.obj;
                int i2 = message.arg1;
                if (!baseTransientBottomBar.f() || baseTransientBottomBar.f10762c.getVisibility() != 0) {
                    baseTransientBottomBar.d(i2);
                } else if (baseTransientBottomBar.f10762c.getAnimationMode() == 1) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat.setInterpolator(c.d.b.b.c.a.f9964a);
                    valueAnimatorOfFloat.addUpdateListener(new c.d.b.b.z.d(baseTransientBottomBar));
                    valueAnimatorOfFloat.setDuration(75L);
                    valueAnimatorOfFloat.addListener(new c.d.b.b.z.c(baseTransientBottomBar, i2));
                    valueAnimatorOfFloat.start();
                } else {
                    ValueAnimator valueAnimator = new ValueAnimator();
                    valueAnimator.setIntValues(0, baseTransientBottomBar.c());
                    valueAnimator.setInterpolator(c.d.b.b.c.a.f9965b);
                    valueAnimator.setDuration(250L);
                    valueAnimator.addListener(new c.d.b.b.z.h(baseTransientBottomBar, i2));
                    valueAnimator.addUpdateListener(new c.d.b.b.z.i(baseTransientBottomBar));
                    valueAnimator.start();
                }
                return true;
            }
            BaseTransientBottomBar baseTransientBottomBar2 = (BaseTransientBottomBar) message.obj;
            baseTransientBottomBar2.f10762c.setOnAttachStateChangeListener(new k(baseTransientBottomBar2));
            if (baseTransientBottomBar2.f10762c.getParent() == null) {
                ViewGroup.LayoutParams layoutParams = baseTransientBottomBar2.f10762c.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.f) {
                    CoordinatorLayout.f fVar = (CoordinatorLayout.f) layoutParams;
                    Behavior behavior = new Behavior();
                    f fVar2 = behavior.i;
                    Objects.requireNonNull(fVar2);
                    fVar2.f10769a = baseTransientBottomBar2.n;
                    behavior.f10687b = new m(baseTransientBottomBar2);
                    fVar.b(behavior);
                    fVar.g = 80;
                }
                baseTransientBottomBar2.l = 0;
                baseTransientBottomBar2.h();
                baseTransientBottomBar2.f10762c.setVisibility(4);
                baseTransientBottomBar2.f10760a.addView(baseTransientBottomBar2.f10762c);
            }
            i iVar = baseTransientBottomBar2.f10762c;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            if (iVar.isLaidOut()) {
                baseTransientBottomBar2.g();
            } else {
                baseTransientBottomBar2.f10762c.setOnLayoutChangeListener(new l(baseTransientBottomBar2));
            }
            return true;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context;
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f10762c == null || (context = baseTransientBottomBar.f10761b) == null) {
                return;
            }
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            int i = displayMetrics.heightPixels;
            BaseTransientBottomBar baseTransientBottomBar2 = BaseTransientBottomBar.this;
            int[] iArr = new int[2];
            baseTransientBottomBar2.f10762c.getLocationOnScreen(iArr);
            int height = (i - (baseTransientBottomBar2.f10762c.getHeight() + iArr[1])) + ((int) BaseTransientBottomBar.this.f10762c.getTranslationY());
            BaseTransientBottomBar baseTransientBottomBar3 = BaseTransientBottomBar.this;
            if (height >= baseTransientBottomBar3.k) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = baseTransientBottomBar3.f10762c.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Handler handler = BaseTransientBottomBar.o;
                Log.w(BaseTransientBottomBar.q, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i2 = marginLayoutParams.bottomMargin;
            BaseTransientBottomBar baseTransientBottomBar4 = BaseTransientBottomBar.this;
            marginLayoutParams.bottomMargin = (baseTransientBottomBar4.k - height) + i2;
            baseTransientBottomBar4.f10762c.requestLayout();
        }
    }

    public class c implements b.i.j.k {
        public c() {
        }

        @Override // b.i.j.k
        public a0 a(View view, a0 a0Var) {
            BaseTransientBottomBar.this.h = a0Var.a();
            BaseTransientBottomBar.this.i = a0Var.b();
            BaseTransientBottomBar.this.j = a0Var.c();
            BaseTransientBottomBar.this.h();
            return a0Var;
        }
    }

    public class d extends b.i.j.a {
        public d() {
        }

        @Override // b.i.j.a
        public void d(View view, b.i.j.b0.b bVar) {
            this.f1500a.onInitializeAccessibilityNodeInfo(view, bVar.f1521a);
            bVar.f1521a.addAction(1048576);
            bVar.f1521a.setDismissable(true);
        }

        @Override // b.i.j.a
        public boolean g(View view, int i, Bundle bundle) {
            if (i != 1048576) {
                return super.g(view, i, bundle);
            }
            BaseTransientBottomBar.this.a();
            return true;
        }
    }

    public class e implements p.b {
        public e() {
        }

        @Override // c.d.b.b.z.p.b
        public void a() {
            Handler handler = BaseTransientBottomBar.o;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }

        @Override // c.d.b.b.z.p.b
        public void b(int i) {
            Handler handler = BaseTransientBottomBar.o;
            handler.sendMessage(handler.obtainMessage(1, i, 0, BaseTransientBottomBar.this));
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p.b f10769a;

        public f(SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.f = SwipeDismissBehavior.C(0.0f, 0.1f, 1.0f);
            swipeDismissBehavior.g = SwipeDismissBehavior.C(0.0f, 0.6f, 1.0f);
            swipeDismissBehavior.f10689d = 0;
        }
    }

    public interface g {
    }

    public interface h {
    }

    public static class i extends FrameLayout {
        public static final View.OnTouchListener i = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public h f10770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public g f10771c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f10772d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f10773e;
        public final float f;
        public ColorStateList g;
        public PorterDuff.Mode h;

        public static class a implements View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public i(Context context, AttributeSet attributeSet) {
            super(c.d.b.b.c0.a.a.a(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, c.d.b.b.b.C);
            if (typedArrayObtainStyledAttributes.hasValue(6)) {
                float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
                AtomicInteger atomicInteger = b.i.j.p.f1567a;
                setElevation(dimensionPixelSize);
            }
            this.f10772d = typedArrayObtainStyledAttributes.getInt(2, 0);
            this.f10773e = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
            setBackgroundTintList(c.d.b.b.a.l(context2, typedArrayObtainStyledAttributes, 4));
            setBackgroundTintMode(c.d.b.b.a.u(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
            this.f = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(i);
            setFocusable(true);
            if (getBackground() == null) {
                float dimension = getResources().getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(dimension);
                gradientDrawable.setColor(c.d.b.b.a.s(c.d.b.b.a.k(this, R.attr.colorSurface), c.d.b.b.a.k(this, R.attr.colorOnSurface), getBackgroundOverlayColorAlpha()));
                ColorStateList colorStateList = this.g;
                if (colorStateList != null) {
                    gradientDrawable.setTintList(colorStateList);
                }
                AtomicInteger atomicInteger2 = b.i.j.p.f1567a;
                setBackground(gradientDrawable);
            }
        }

        public float getActionTextColorAlpha() {
            return this.f;
        }

        public int getAnimationMode() {
            return this.f10772d;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.f10773e;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            WindowInsets rootWindowInsets;
            super.onAttachedToWindow();
            g gVar = this.f10771c;
            if (gVar != null) {
                k kVar = (k) gVar;
                Objects.requireNonNull(kVar);
                if (Build.VERSION.SDK_INT >= 29 && (rootWindowInsets = kVar.f10324a.f10762c.getRootWindowInsets()) != null) {
                    kVar.f10324a.k = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
                    kVar.f10324a.h();
                }
            }
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            requestApplyInsets();
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            boolean z;
            super.onDetachedFromWindow();
            g gVar = this.f10771c;
            if (gVar != null) {
                k kVar = (k) gVar;
                BaseTransientBottomBar baseTransientBottomBar = kVar.f10324a;
                Objects.requireNonNull(baseTransientBottomBar);
                p pVarB = p.b();
                p.b bVar = baseTransientBottomBar.n;
                synchronized (pVarB.f10330a) {
                    z = pVarB.c(bVar) || pVarB.d(bVar);
                }
                if (z) {
                    BaseTransientBottomBar.o.post(new j(kVar));
                }
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
            super.onLayout(z, i2, i3, i4, i5);
            h hVar = this.f10770b;
            if (hVar != null) {
                l lVar = (l) hVar;
                lVar.f10325a.f10762c.setOnLayoutChangeListener(null);
                lVar.f10325a.g();
            }
        }

        public void setAnimationMode(int i2) {
            this.f10772d = i2;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.g != null) {
                drawable = drawable.mutate();
                drawable.setTintList(this.g);
                drawable.setTintMode(this.h);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.g = colorStateList;
            if (getBackground() != null) {
                Drawable drawableMutate = getBackground().mutate();
                drawableMutate.setTintList(colorStateList);
                drawableMutate.setTintMode(this.h);
                if (drawableMutate != getBackground()) {
                    super.setBackgroundDrawable(drawableMutate);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.h = mode;
            if (getBackground() != null) {
                Drawable drawableMutate = getBackground().mutate();
                drawableMutate.setTintMode(mode);
                if (drawableMutate != getBackground()) {
                    super.setBackgroundDrawable(drawableMutate);
                }
            }
        }

        public void setOnAttachStateChangeListener(g gVar) {
            this.f10771c = gVar;
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : i);
            super.setOnClickListener(onClickListener);
        }

        public void setOnLayoutChangeListener(h hVar) {
            this.f10770b = hVar;
        }
    }

    public BaseTransientBottomBar(Context context, ViewGroup viewGroup, View view, n nVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (nVar == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f10760a = viewGroup;
        this.f10763d = nVar;
        this.f10761b = context;
        c.d.b.b.t.m.c(context, c.d.b.b.t.m.f10227a, "Theme.AppCompat");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(p);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        i iVar = (i) layoutInflaterFrom.inflate(resourceId != -1 ? R.layout.mtrl_layout_snackbar : R.layout.design_layout_snackbar, viewGroup, false);
        this.f10762c = iVar;
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            float actionTextColorAlpha = iVar.getActionTextColorAlpha();
            if (actionTextColorAlpha != 1.0f) {
                snackbarContentLayout.f10775c.setTextColor(c.d.b.b.a.s(c.d.b.b.a.k(snackbarContentLayout, R.attr.colorSurface), snackbarContentLayout.f10775c.getCurrentTextColor(), actionTextColorAlpha));
            }
        }
        iVar.addView(view);
        ViewGroup.LayoutParams layoutParams = iVar.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            this.g = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        iVar.setAccessibilityLiveRegion(1);
        iVar.setImportantForAccessibility(1);
        iVar.setFitsSystemWindows(true);
        b.i.j.p.q(iVar, new c());
        b.i.j.p.p(iVar, new d());
        this.m = (AccessibilityManager) context.getSystemService("accessibility");
    }

    public void a() {
        b(3);
    }

    public void b(int i2) {
        p.c cVar;
        p pVarB = p.b();
        p.b bVar = this.n;
        synchronized (pVarB.f10330a) {
            if (pVarB.c(bVar)) {
                cVar = pVarB.f10332c;
            } else if (pVarB.d(bVar)) {
                cVar = pVarB.f10333d;
            }
            pVarB.a(cVar, i2);
        }
    }

    public final int c() {
        int height = this.f10762c.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f10762c.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    public void d(int i2) {
        p pVarB = p.b();
        p.b bVar = this.n;
        synchronized (pVarB.f10330a) {
            if (pVarB.c(bVar)) {
                pVarB.f10332c = null;
                if (pVarB.f10333d != null) {
                    pVarB.h();
                }
            }
        }
        ViewParent parent = this.f10762c.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f10762c);
        }
    }

    public void e() {
        p pVarB = p.b();
        p.b bVar = this.n;
        synchronized (pVarB.f10330a) {
            if (pVarB.c(bVar)) {
                pVarB.g(pVarB.f10332c);
            }
        }
    }

    public boolean f() {
        AccessibilityManager accessibilityManager = this.m;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    public final void g() {
        if (f()) {
            this.f10762c.post(new c.d.b.b.z.a(this));
            return;
        }
        if (this.f10762c.getParent() != null) {
            this.f10762c.setVisibility(0);
        }
        e();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    public final void h() {
        Rect rect;
        boolean z;
        ViewGroup.LayoutParams layoutParams = this.f10762c.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (rect = this.g) == null) {
            Log.w(q, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = rect.bottom + this.h;
        marginLayoutParams.leftMargin = rect.left + this.i;
        marginLayoutParams.rightMargin = rect.right + this.j;
        this.f10762c.requestLayout();
        if (Build.VERSION.SDK_INT >= 29) {
            if (this.k > 0) {
                ViewGroup.LayoutParams layoutParams2 = this.f10762c.getLayoutParams();
                z = (layoutParams2 instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) layoutParams2).f137a instanceof SwipeDismissBehavior);
            }
            if (z) {
                this.f10762c.removeCallbacks(this.f);
                this.f10762c.post(this.f);
            }
        }
    }
}
