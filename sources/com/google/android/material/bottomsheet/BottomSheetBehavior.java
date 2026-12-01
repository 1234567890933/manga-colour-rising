package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b.i.j.p;
import c.d.b.b.y.g;
import c.d.b.b.y.j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {
    public boolean A;
    public int B;
    public boolean C;
    public int D;
    public int E;
    public int F;
    public WeakReference<V> G;
    public WeakReference<View> H;
    public final ArrayList<c> I;
    public VelocityTracker J;
    public int K;
    public int L;
    public boolean M;
    public Map<View, Integer> N;
    public int O;
    public final b.k.b.e.c P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10710e;
    public int f;
    public int g;
    public boolean h;
    public g i;
    public int j;
    public boolean k;
    public j l;
    public boolean m;
    public BottomSheetBehavior<V>.e n;
    public ValueAnimator o;
    public int p;
    public int q;
    public int r;
    public float s;
    public int t;
    public float u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public b.k.b.e z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f10711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f10712c;

        public a(View view, int i) {
            this.f10711b = view;
            this.f10712c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.L(this.f10711b, this.f10712c);
        }
    }

    public class b extends b.k.b.e.c {
        public b() {
        }

        @Override // b.k.b.e.c
        public int a(View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // b.k.b.e.c
        public int b(View view, int i, int i2) {
            int iG = BottomSheetBehavior.this.G();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return b.i.b.e.h(i, iG, bottomSheetBehavior.v ? bottomSheetBehavior.F : bottomSheetBehavior.t);
        }

        @Override // b.k.b.e.c
        public int d(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.v ? bottomSheetBehavior.F : bottomSheetBehavior.t;
        }

        @Override // b.k.b.e.c
        public void f(int i) {
            if (i == 1) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.x) {
                    bottomSheetBehavior.K(1);
                }
            }
        }

        @Override // b.k.b.e.c
        public void g(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.E(i2);
        }

        /* JADX WARN: Code duplicated, block: B:6:0x000f A[PHI: r9
          0x000f: PHI (r9v37 com.google.android.material.bottomsheet.BottomSheetBehavior) = 
          (r9v6 com.google.android.material.bottomsheet.BottomSheetBehavior)
          (r9v25 com.google.android.material.bottomsheet.BottomSheetBehavior)
          (r9v39 com.google.android.material.bottomsheet.BottomSheetBehavior)
         binds: [B:49:0x00e0, B:27:0x0063, B:5:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
        
            if (java.lang.Math.abs(r8.getTop() - r7.f10714a.p) < java.lang.Math.abs(r8.getTop() - r7.f10714a.r)) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
        
            r9 = r7.f10714a.p;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00b8, code lost:
        
            if (java.lang.Math.abs(r9 - r7.f10714a.r) < java.lang.Math.abs(r9 - r7.f10714a.t)) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00f0, code lost:
        
            if (r9 < java.lang.Math.abs(r9 - r10.t)) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x0102, code lost:
        
            if (java.lang.Math.abs(r9 - r0) < java.lang.Math.abs(r9 - r7.f10714a.t)) goto L42;
         */
        @Override // b.k.b.e.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void h(View view, float f, float f2) {
            BottomSheetBehavior bottomSheetBehavior;
            BottomSheetBehavior bottomSheetBehavior2;
            int i;
            int i2 = 4;
            if (f2 < 0.0f) {
                bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f10707b) {
                    i = bottomSheetBehavior.q;
                } else {
                    int top = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    int i3 = bottomSheetBehavior3.r;
                    if (top > i3) {
                        i = i3;
                        i2 = 6;
                    } else {
                        i = bottomSheetBehavior3.p;
                    }
                }
                i2 = 3;
            } else {
                BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
                if (bottomSheetBehavior4.v && bottomSheetBehavior4.N(view, f2)) {
                    if (Math.abs(f) >= Math.abs(f2) || f2 <= 500.0f) {
                        int top2 = view.getTop();
                        BottomSheetBehavior bottomSheetBehavior5 = BottomSheetBehavior.this;
                        if (!(top2 > (bottomSheetBehavior5.G() + bottomSheetBehavior5.F) / 2)) {
                            bottomSheetBehavior = BottomSheetBehavior.this;
                            if (bottomSheetBehavior.f10707b) {
                                i = bottomSheetBehavior.q;
                            }
                            i2 = 3;
                        }
                    }
                    i = BottomSheetBehavior.this.F;
                    i2 = 5;
                } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                    int top3 = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior6 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior6.f10707b) {
                        int i4 = bottomSheetBehavior6.r;
                        if (top3 < i4) {
                        }
                        i = BottomSheetBehavior.this.r;
                        i2 = 6;
                    } else if (Math.abs(top3 - bottomSheetBehavior6.q) < Math.abs(top3 - BottomSheetBehavior.this.t)) {
                        bottomSheetBehavior = BottomSheetBehavior.this;
                        i = bottomSheetBehavior.q;
                        i2 = 3;
                    }
                    bottomSheetBehavior2 = BottomSheetBehavior.this;
                    i = bottomSheetBehavior2.t;
                } else {
                    bottomSheetBehavior2 = BottomSheetBehavior.this;
                    if (bottomSheetBehavior2.f10707b) {
                        i = bottomSheetBehavior2.t;
                    } else {
                        int top4 = view.getTop();
                    }
                }
            }
            BottomSheetBehavior.this.O(view, i2, i, true);
        }

        @Override // b.k.b.e.c
        public boolean i(View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.y;
            if (i2 == 1 || bottomSheetBehavior.M) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.K == i) {
                WeakReference<View> weakReference = bottomSheetBehavior.H;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.G;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    public static abstract class c {
        public abstract void a(View view, float f);

        public abstract void b(View view, int i);
    }

    public static class d extends b.k.a.a {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f10715d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f10716e;
        public boolean f;
        public boolean g;
        public boolean h;

        public static class a implements Parcelable.ClassLoaderCreator<d> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new d(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new d[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new d(parcel, classLoader);
            }
        }

        public d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f10715d = parcel.readInt();
            this.f10716e = parcel.readInt();
            this.f = parcel.readInt() == 1;
            this.g = parcel.readInt() == 1;
            this.h = parcel.readInt() == 1;
        }

        public d(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f10715d = bottomSheetBehavior.y;
            this.f10716e = bottomSheetBehavior.f10709d;
            this.f = bottomSheetBehavior.f10707b;
            this.g = bottomSheetBehavior.v;
            this.h = bottomSheetBehavior.w;
        }

        @Override // b.k.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f1614b, i);
            parcel.writeInt(this.f10715d);
            parcel.writeInt(this.f10716e);
            parcel.writeInt(this.f ? 1 : 0);
            parcel.writeInt(this.g ? 1 : 0);
            parcel.writeInt(this.h ? 1 : 0);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f10717b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f10718c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f10719d;

        public e(View view, int i) {
            this.f10717b = view;
            this.f10719d = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.k.b.e eVar = BottomSheetBehavior.this.z;
            if (eVar == null || !eVar.i(true)) {
                BottomSheetBehavior.this.K(this.f10719d);
            } else {
                View view = this.f10717b;
                AtomicInteger atomicInteger = p.f1567a;
                view.postOnAnimation(this);
            }
            this.f10718c = false;
        }
    }

    public BottomSheetBehavior() {
        this.f10706a = 0;
        this.f10707b = true;
        this.n = null;
        this.s = 0.5f;
        this.u = -1.0f;
        this.x = true;
        this.y = 4;
        this.I = new ArrayList<>();
        this.O = -1;
        this.P = new b();
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int dimensionPixelOffset;
        int i;
        super(context, attributeSet);
        this.f10706a = 0;
        this.f10707b = true;
        this.n = null;
        this.s = 0.5f;
        this.u = -1.0f;
        this.x = true;
        this.y = 4;
        this.I = new ArrayList<>();
        this.O = -1;
        this.P = new b();
        this.g = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.d.b.b.b.f9908c);
        this.h = typedArrayObtainStyledAttributes.hasValue(11);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(1);
        if (zHasValue) {
            D(context, attributeSet, zHasValue, c.d.b.b.a.l(context, typedArrayObtainStyledAttributes, 1));
        } else {
            D(context, attributeSet, zHasValue, null);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.o.addUpdateListener(new c.d.b.b.i.a(this));
        this.u = typedArrayObtainStyledAttributes.getDimension(0, -1.0f);
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(7);
        if (typedValuePeekValue == null || (i = typedValuePeekValue.data) != -1) {
            I(typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1));
        } else {
            I(i);
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(6, false);
        if (this.v != z) {
            this.v = z;
            if (!z && this.y == 5) {
                J(4);
            }
            P();
        }
        this.k = typedArrayObtainStyledAttributes.getBoolean(10, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(4, true);
        if (this.f10707b != z2) {
            this.f10707b = z2;
            if (this.G != null) {
                B();
            }
            K((this.f10707b && this.y == 6) ? 3 : this.y);
            P();
        }
        this.w = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.x = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.f10706a = typedArrayObtainStyledAttributes.getInt(8, 0);
        float f = typedArrayObtainStyledAttributes.getFloat(5, 0.5f);
        if (f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.s = f;
        if (this.G != null) {
            this.r = (int) ((1.0f - f) * this.F);
        }
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(3);
        if (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) {
            dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
            if (dimensionPixelOffset < 0) {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
        } else {
            dimensionPixelOffset = typedValuePeekValue2.data;
            if (dimensionPixelOffset < 0) {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
        }
        this.p = dimensionPixelOffset;
        typedArrayObtainStyledAttributes.recycle();
        this.f10708c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.y == 1 && actionMasked == 0) {
            return true;
        }
        b.k.b.e eVar = this.z;
        if (eVar != null) {
            eVar.n(motionEvent);
        }
        if (actionMasked == 0) {
            this.K = -1;
            VelocityTracker velocityTracker = this.J;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.J = null;
            }
        }
        if (this.J == null) {
            this.J = VelocityTracker.obtain();
        }
        this.J.addMovement(motionEvent);
        if (this.z != null && actionMasked == 2 && !this.A) {
            float fAbs = Math.abs(this.L - motionEvent.getY());
            b.k.b.e eVar2 = this.z;
            if (fAbs > eVar2.f1623b) {
                eVar2.b(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.A;
    }

    public final void B() {
        int iC = C();
        if (this.f10707b) {
            this.t = Math.max(this.F - iC, this.q);
        } else {
            this.t = this.F - iC;
        }
    }

    public final int C() {
        int i;
        if (this.f10710e) {
            return Math.min(Math.max(this.f, this.F - ((this.E * 9) / 16)), this.D);
        }
        return (this.k || (i = this.j) <= 0) ? this.f10709d : Math.max(this.f10709d, i + this.g);
    }

    public final void D(Context context, AttributeSet attributeSet, boolean z, ColorStateList colorStateList) {
        if (this.h) {
            this.l = j.b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal, new c.d.b.b.y.a(0)).a();
            g gVar = new g(this.l);
            this.i = gVar;
            gVar.f10263b.f10269b = new c.d.b.b.q.a(context);
            gVar.y();
            if (z && colorStateList != null) {
                this.i.q(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
            this.i.setTint(typedValue.data);
        }
    }

    public void E(int i) {
        float f;
        float fG;
        V v = this.G.get();
        if (v == null || this.I.isEmpty()) {
            return;
        }
        int i2 = this.t;
        if (i > i2 || i2 == G()) {
            int i3 = this.t;
            f = i3 - i;
            fG = this.F - i3;
        } else {
            int i4 = this.t;
            f = i4 - i;
            fG = i4 - G();
        }
        float f2 = f / fG;
        for (int i5 = 0; i5 < this.I.size(); i5++) {
            this.I.get(i5).a(v, f2);
        }
    }

    public View F(View view) {
        AtomicInteger atomicInteger = p.f1567a;
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewF = F(viewGroup.getChildAt(i));
            if (viewF != null) {
                return viewF;
            }
        }
        return null;
    }

    public int G() {
        return this.f10707b ? this.q : this.p;
    }

    public final void H(V v, b.i.j.b0.b.a aVar, int i) {
        p.n(v, aVar, null, new c.d.b.b.i.c(this, i));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    public void I(int i) {
        boolean z = true;
        if (i == -1) {
            if (this.f10710e) {
                z = false;
            } else {
                this.f10710e = true;
            }
        } else if (this.f10710e || this.f10709d != i) {
            this.f10710e = false;
            this.f10709d = Math.max(0, i);
        } else {
            z = false;
        }
        if (z) {
            S(false);
        }
    }

    public void J(int i) {
        if (i == this.y) {
            return;
        }
        if (this.G != null) {
            M(i);
            return;
        }
        if (i == 4 || i == 3 || i == 6 || (this.v && i == 5)) {
            this.y = i;
        }
    }

    public void K(int i) {
        V v;
        if (this.y == i) {
            return;
        }
        this.y = i;
        WeakReference<V> weakReference = this.G;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            R(true);
        } else if (i == 6 || i == 5 || i == 4) {
            R(false);
        }
        Q(i);
        for (int i2 = 0; i2 < this.I.size(); i2++) {
            this.I.get(i2).b(v, i);
        }
        P();
    }

    public void L(View view, int i) {
        int iG;
        int i2;
        if (i == 4) {
            iG = this.t;
        } else if (i == 6) {
            int i3 = this.r;
            if (!this.f10707b || i3 > (i2 = this.q)) {
                iG = i3;
            } else {
                i = 3;
                iG = i2;
            }
        } else if (i == 3) {
            iG = G();
        } else {
            if (!this.v || i != 5) {
                throw new IllegalArgumentException(c.a.a.a.a.r("Illegal state argument: ", i));
            }
            iG = this.F;
        }
        O(view, i, iG, false);
    }

    public final void M(int i) {
        V v = this.G.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            AtomicInteger atomicInteger = p.f1567a;
            if (v.isAttachedToWindow()) {
                v.post(new a(v, i));
                return;
            }
        }
        L(v, i);
    }

    public boolean N(View view, float f) {
        if (this.w) {
            return true;
        }
        if (view.getTop() < this.t) {
            return false;
        }
        return Math.abs(((f * 0.1f) + ((float) view.getTop())) - ((float) this.t)) / ((float) C()) > 0.5f;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    public void O(View view, int i, int i2, boolean z) {
        b.k.b.e eVar = this.z;
        boolean z2 = false;
        if (eVar != null) {
            if (!z) {
                int left = view.getLeft();
                eVar.r = view;
                eVar.f1624c = -1;
                boolean zL = eVar.l(left, i2, 0, 0);
                if (!zL && eVar.f1622a == 0 && eVar.r != null) {
                    eVar.r = null;
                }
                if (zL) {
                    z2 = true;
                }
            } else if (eVar.t(view.getLeft(), i2)) {
                z2 = true;
            }
        }
        if (!z2) {
            K(i);
            return;
        }
        K(2);
        Q(i);
        if (this.n == null) {
            this.n = new e(view, i);
        }
        BottomSheetBehavior<V>.e eVar2 = this.n;
        boolean z3 = eVar2.f10718c;
        eVar2.f10719d = i;
        if (z3) {
            return;
        }
        AtomicInteger atomicInteger = p.f1567a;
        view.postOnAnimation(eVar2);
        this.n.f10718c = true;
    }

    public final void P() {
        V v;
        int i;
        b.i.j.b0.b.a aVar;
        int iA;
        WeakReference<V> weakReference = this.G;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        p.m(524288, v);
        p.j(v, 0);
        p.m(262144, v);
        p.j(v, 0);
        p.m(1048576, v);
        p.j(v, 0);
        int i2 = this.O;
        if (i2 != -1) {
            p.m(i2, v);
            p.j(v, 0);
        }
        if (this.y != 6) {
            String string = v.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            c.d.b.b.i.c cVar = new c.d.b.b.i.c(this, 6);
            List<b.i.j.b0.b.a> listH = p.h(v);
            int i3 = 0;
            while (true) {
                if (i3 >= listH.size()) {
                    int i4 = 0;
                    int i5 = -1;
                    while (true) {
                        int[] iArr = p.f1571e;
                        if (i4 >= iArr.length || i5 != -1) {
                            break;
                        }
                        int i6 = iArr[i4];
                        boolean z = true;
                        for (int i7 = 0; i7 < listH.size(); i7++) {
                            z &= listH.get(i7).a() != i6;
                        }
                        if (z) {
                            i5 = i6;
                        }
                        i4++;
                    }
                    iA = i5;
                    break;
                }
                if (TextUtils.equals(string, listH.get(i3).b())) {
                    iA = listH.get(i3).a();
                    break;
                }
                i3++;
            }
            if (iA != -1) {
                p.a(v, new b.i.j.b0.b.a(null, iA, string, cVar, null));
            }
            this.O = iA;
        }
        if (this.v && this.y != 5) {
            H(v, b.i.j.b0.b.a.j, 5);
        }
        int i8 = this.y;
        if (i8 == 3) {
            i = this.f10707b ? 4 : 6;
            aVar = b.i.j.b0.b.a.i;
        } else {
            if (i8 != 4) {
                if (i8 != 6) {
                    return;
                }
                H(v, b.i.j.b0.b.a.i, 4);
                H(v, b.i.j.b0.b.a.h, 3);
                return;
            }
            i = this.f10707b ? 3 : 6;
            aVar = b.i.j.b0.b.a.h;
        }
        H(v, aVar, i);
    }

    public final void Q(int i) {
        ValueAnimator valueAnimator;
        if (i == 2) {
            return;
        }
        boolean z = i == 3;
        if (this.m != z) {
            this.m = z;
            if (this.i == null || (valueAnimator = this.o) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.o.reverse();
                return;
            }
            float f = z ? 0.0f : 1.0f;
            this.o.setFloatValues(1.0f - f, f);
            this.o.start();
        }
    }

    public final void R(boolean z) {
        WeakReference<V> weakReference = this.G;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.N != null) {
                    return;
                } else {
                    this.N = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.G.get() && z) {
                    this.N.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z) {
                return;
            }
            this.N = null;
        }
    }

    public final void S(boolean z) {
        V v;
        if (this.G != null) {
            B();
            if (this.y != 4 || (v = this.G.get()) == null) {
                return;
            }
            if (z) {
                M(this.y);
            } else {
                v.requestLayout();
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void f(CoordinatorLayout.f fVar) {
        this.G = null;
        this.z = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void i() {
        this.G = null;
        this.z = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean j(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        b.k.b.e eVar;
        if (!v.isShown() || !this.x) {
            this.A = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.K = -1;
            VelocityTracker velocityTracker = this.J;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.J = null;
            }
        }
        if (this.J == null) {
            this.J = VelocityTracker.obtain();
        }
        this.J.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.L = (int) motionEvent.getY();
            if (this.y != 2) {
                WeakReference<View> weakReference = this.H;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.q(view, x, this.L)) {
                    this.K = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.M = true;
                }
            }
            this.A = this.K == -1 && !coordinatorLayout.q(v, x, this.L);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.M = false;
            this.K = -1;
            if (this.A) {
                this.A = false;
                return false;
            }
        }
        if (!this.A && (eVar = this.z) != null && eVar.u(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.H;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.A || this.y == 1 || coordinatorLayout.q(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.z == null || Math.abs(((float) this.L) - motionEvent.getY()) <= ((float) this.z.f1623b)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v, int i) {
        int iG;
        g gVar;
        AtomicInteger atomicInteger = p.f1567a;
        if (coordinatorLayout.getFitsSystemWindows() && !v.getFitsSystemWindows()) {
            v.setFitsSystemWindows(true);
        }
        if (this.G == null) {
            this.f = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            if (Build.VERSION.SDK_INT >= 29 && !this.k && !this.f10710e) {
                c.d.b.b.a.i(v, new c.d.b.b.i.b(this));
            }
            this.G = new WeakReference<>(v);
            if (this.h && (gVar = this.i) != null) {
                v.setBackground(gVar);
            }
            g gVar2 = this.i;
            if (gVar2 != null) {
                float elevation = this.u;
                if (elevation == -1.0f) {
                    elevation = v.getElevation();
                }
                gVar2.p(elevation);
                boolean z = this.y == 3;
                this.m = z;
                this.i.r(z ? 0.0f : 1.0f);
            }
            P();
            if (v.getImportantForAccessibility() == 0) {
                v.setImportantForAccessibility(1);
            }
        }
        if (this.z == null) {
            this.z = new b.k.b.e(coordinatorLayout.getContext(), coordinatorLayout, this.P);
        }
        int top = v.getTop();
        coordinatorLayout.s(v, i);
        this.E = coordinatorLayout.getWidth();
        this.F = coordinatorLayout.getHeight();
        int height = v.getHeight();
        this.D = height;
        this.q = Math.max(0, this.F - height);
        this.r = (int) ((1.0f - this.s) * this.F);
        B();
        int i2 = this.y;
        if (i2 == 3) {
            iG = G();
        } else if (i2 == 6) {
            iG = this.r;
        } else {
            if (!this.v || i2 != 5) {
                if (i2 == 4) {
                    iG = this.t;
                } else if (i2 == 1 || i2 == 2) {
                    v.offsetTopAndBottom(top - v.getTop());
                }
                this.H = new WeakReference<>(F(v));
                return true;
            }
            iG = this.F;
        }
        v.offsetTopAndBottom(iG);
        this.H = new WeakReference<>(F(v));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean n(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        WeakReference<View> weakReference = this.H;
        return (weakReference == null || view != weakReference.get() || this.y == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void p(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        int i4;
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.H;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v.getTop();
        int i5 = top - i2;
        if (i2 > 0) {
            if (i5 < G()) {
                iArr[1] = top - G();
                int i6 = -iArr[1];
                AtomicInteger atomicInteger = p.f1567a;
                v.offsetTopAndBottom(i6);
                i4 = 3;
                K(i4);
            } else {
                if (!this.x) {
                    return;
                }
                iArr[1] = i2;
                int i7 = -i2;
                AtomicInteger atomicInteger2 = p.f1567a;
                v.offsetTopAndBottom(i7);
                K(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i8 = this.t;
            if (i5 > i8 && !this.v) {
                iArr[1] = top - i8;
                int i9 = -iArr[1];
                AtomicInteger atomicInteger3 = p.f1567a;
                v.offsetTopAndBottom(i9);
                i4 = 4;
                K(i4);
            } else {
                if (!this.x) {
                    return;
                }
                iArr[1] = i2;
                int i10 = -i2;
                AtomicInteger atomicInteger4 = p.f1567a;
                v.offsetTopAndBottom(i10);
                K(1);
            }
        }
        E(v.getTop());
        this.B = i2;
        this.C = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void r(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void u(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        d dVar = (d) parcelable;
        int i = this.f10706a;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.f10709d = dVar.f10716e;
            }
            if (i == -1 || (i & 2) == 2) {
                this.f10707b = dVar.f;
            }
            if (i == -1 || (i & 4) == 4) {
                this.v = dVar.g;
            }
            if (i == -1 || (i & 8) == 8) {
                this.w = dVar.h;
            }
        }
        int i2 = dVar.f10715d;
        if (i2 == 1 || i2 == 2) {
            this.y = 4;
        } else {
            this.y = i2;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable v(CoordinatorLayout coordinatorLayout, V v) {
        return new d((Parcelable) View.BaseSavedState.EMPTY_STATE, (BottomSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean x(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.B = 0;
        this.C = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0085  */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:48:0x009d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void z(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        int top;
        int i2;
        int i3;
        int top2;
        int i4;
        float yVelocity;
        int i5 = 3;
        if (v.getTop() == G()) {
            K(3);
            return;
        }
        WeakReference<View> weakReference = this.H;
        if (weakReference != null && view == weakReference.get() && this.C) {
            if (this.B > 0) {
                if (this.f10707b) {
                    i3 = this.q;
                } else {
                    int top3 = v.getTop();
                    i2 = this.r;
                    if (top3 > i2) {
                        i3 = i2;
                        i5 = 6;
                    } else {
                        i3 = this.p;
                    }
                }
            } else if (this.v) {
                VelocityTracker velocityTracker = this.J;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.f10708c);
                    yVelocity = this.J.getYVelocity(this.K);
                }
                if (N(v, yVelocity)) {
                    i3 = this.F;
                    i5 = 5;
                } else if (this.B == 0) {
                    top2 = v.getTop();
                    if (this.f10707b) {
                        i4 = this.r;
                        if (top2 < i4) {
                            if (top2 < Math.abs(top2 - this.t)) {
                                i3 = this.p;
                            }
                        } else if (Math.abs(top2 - i4) < Math.abs(top2 - this.t)) {
                        }
                        i2 = this.r;
                        i3 = i2;
                        i5 = 6;
                    } else if (Math.abs(top2 - this.q) < Math.abs(top2 - this.t)) {
                        i3 = this.q;
                    }
                    i3 = this.t;
                    i5 = 4;
                } else {
                    if (!this.f10707b) {
                        top = v.getTop();
                        if (Math.abs(top - this.r) < Math.abs(top - this.t)) {
                            i2 = this.r;
                            i3 = i2;
                            i5 = 6;
                        }
                    }
                    i3 = this.t;
                    i5 = 4;
                }
            } else if (this.B == 0) {
                top2 = v.getTop();
                if (this.f10707b) {
                    i4 = this.r;
                    if (top2 < i4) {
                        if (top2 < Math.abs(top2 - this.t)) {
                            i3 = this.p;
                        }
                    } else if (Math.abs(top2 - i4) < Math.abs(top2 - this.t)) {
                    }
                    i2 = this.r;
                    i3 = i2;
                    i5 = 6;
                } else if (Math.abs(top2 - this.q) < Math.abs(top2 - this.t)) {
                    i3 = this.q;
                }
                i3 = this.t;
                i5 = 4;
            } else {
                if (!this.f10707b) {
                    top = v.getTop();
                    if (Math.abs(top - this.r) < Math.abs(top - this.t)) {
                        i2 = this.r;
                        i3 = i2;
                        i5 = 6;
                    }
                }
                i3 = this.t;
                i5 = 4;
            }
            O(v, i5, i3, false);
            this.C = false;
        }
    }
}
