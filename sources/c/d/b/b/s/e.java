package c.d.b.b.s;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import b.i.j.p;
import c.d.b.b.y.j;
import c.d.b.b.y.n;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static final TimeInterpolator F = c.d.b.b.c.a.f9966c;
    public static final int[] G = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] H = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] I = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] J = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] K = {R.attr.state_enabled};
    public static final int[] L = new int[0];
    public ViewTreeObserver.OnPreDrawListener E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f10185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c.d.b.b.y.g f10186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f10187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c.d.b.b.s.a f10188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f10189e;
    public boolean f;
    public float h;
    public float i;
    public float j;
    public int k;
    public final c.d.b.b.t.h l;
    public c.d.b.b.c.g m;
    public c.d.b.b.c.g n;
    public Animator o;
    public c.d.b.b.c.g p;
    public c.d.b.b.c.g q;
    public float r;
    public int t;
    public ArrayList<Animator.AnimatorListener> v;
    public ArrayList<Animator.AnimatorListener> w;
    public ArrayList<InterfaceC0094e> x;
    public final FloatingActionButton y;
    public final c.d.b.b.x.b z;
    public boolean g = true;
    public float s = 1.0f;
    public int u = 0;
    public final Rect A = new Rect();
    public final RectF B = new RectF();
    public final RectF C = new RectF();
    public final Matrix D = new Matrix();

    public class a extends c.d.b.b.c.f {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            e.this.s = f;
            matrix.getValues(this.f9974a);
            matrix2.getValues(this.f9975b);
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.f9975b;
                float f2 = fArr[i];
                float[] fArr2 = this.f9974a;
                fArr[i] = ((f2 - fArr2[i]) * f) + fArr2[i];
            }
            this.f9976c.setValues(this.f9975b);
            return this.f9976c;
        }
    }

    public class b extends h {
        public b(e eVar) {
            super(null);
        }

        @Override // c.d.b.b.s.e.h
        public float a() {
            return 0.0f;
        }
    }

    public class c extends h {
        public c() {
            super(null);
        }

        @Override // c.d.b.b.s.e.h
        public float a() {
            e eVar = e.this;
            return eVar.h + eVar.i;
        }
    }

    public class d extends h {
        public d() {
            super(null);
        }

        @Override // c.d.b.b.s.e.h
        public float a() {
            e eVar = e.this;
            return eVar.h + eVar.j;
        }
    }

    /* JADX INFO: renamed from: c.d.b.b.s.e$e, reason: collision with other inner class name */
    public interface InterfaceC0094e {
        void a();

        void b();
    }

    public interface f {
    }

    public class g extends h {
        public g() {
            super(null);
        }

        @Override // c.d.b.b.s.e.h
        public float a() {
            return e.this.h;
        }
    }

    public abstract class h extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f10194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f10195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f10196c;

        public h(c.d.b.b.s.c cVar) {
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e.this.x((int) this.f10196c);
            this.f10194a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f10194a) {
                c.d.b.b.y.g gVar = e.this.f10186b;
                this.f10195b = gVar == null ? 0.0f : gVar.f10263b.o;
                this.f10196c = a();
                this.f10194a = true;
            }
            e eVar = e.this;
            float f = this.f10195b;
            eVar.x((int) ((valueAnimator.getAnimatedFraction() * (this.f10196c - f)) + f));
        }
    }

    public e(FloatingActionButton floatingActionButton, c.d.b.b.x.b bVar) {
        this.y = floatingActionButton;
        this.z = bVar;
        c.d.b.b.t.h hVar = new c.d.b.b.t.h();
        this.l = hVar;
        hVar.a(G, c(new d()));
        hVar.a(H, c(new c()));
        hVar.a(I, c(new c()));
        hVar.a(J, c(new c()));
        hVar.a(K, c(new g()));
        hVar.a(L, c(new b(this)));
        this.r = floatingActionButton.getRotation();
    }

    public final void a(float f2, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.y.getDrawable();
        if (drawable == null || this.t == 0) {
            return;
        }
        RectF rectF = this.B;
        RectF rectF2 = this.C;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i = this.t;
        rectF2.set(0.0f, 0.0f, i, i);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i2 = this.t;
        matrix.postScale(f2, f2, i2 / 2.0f, i2 / 2.0f);
    }

    public final AnimatorSet b(c.d.b.b.c.g gVar, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.y, (Property<FloatingActionButton, Float>) View.ALPHA, f2);
        gVar.d("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.y, (Property<FloatingActionButton, Float>) View.SCALE_X, f3);
        gVar.d("scale").a(objectAnimatorOfFloat2);
        int i = Build.VERSION.SDK_INT;
        if (i == 26) {
            objectAnimatorOfFloat2.setEvaluator(new c.d.b.b.s.f(this));
        }
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.y, (Property<FloatingActionButton, Float>) View.SCALE_Y, f3);
        gVar.d("scale").a(objectAnimatorOfFloat3);
        if (i == 26) {
            objectAnimatorOfFloat3.setEvaluator(new c.d.b.b.s.f(this));
        }
        arrayList.add(objectAnimatorOfFloat3);
        a(f4, this.D);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this.y, new c.d.b.b.c.e(), new a(), new Matrix(this.D));
        gVar.d("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        c.d.b.b.a.v(animatorSet, arrayList);
        return animatorSet;
    }

    public final ValueAnimator c(h hVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(F);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(hVar);
        valueAnimator.addUpdateListener(hVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public float d() {
        throw null;
    }

    public void e(Rect rect) {
        int sizeDimension = this.f ? (this.k - this.y.getSizeDimension()) / 2 : 0;
        float fD = this.g ? d() + this.j : 0.0f;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(fD));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(fD * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    public void f(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        throw null;
    }

    public boolean g() {
        if (this.y.getVisibility() == 0) {
            return this.u == 1;
        }
        return this.u != 2;
    }

    public boolean h() {
        if (this.y.getVisibility() != 0) {
            return this.u == 2;
        }
        return this.u != 1;
    }

    public void i() {
        throw null;
    }

    public void j() {
        throw null;
    }

    public void k(int[] iArr) {
        throw null;
    }

    public void l(float f2, float f3, float f4) {
        throw null;
    }

    public void m() {
        ArrayList<InterfaceC0094e> arrayList = this.x;
        if (arrayList != null) {
            Iterator<InterfaceC0094e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    public void n() {
        ArrayList<InterfaceC0094e> arrayList = this.x;
        if (arrayList != null) {
            Iterator<InterfaceC0094e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public boolean o() {
        throw null;
    }

    public final void p(float f2) {
        this.s = f2;
        Matrix matrix = this.D;
        a(f2, matrix);
        this.y.setImageMatrix(matrix);
    }

    public void q(ColorStateList colorStateList) {
        throw null;
    }

    public final void r(j jVar) {
        this.f10185a = jVar;
        c.d.b.b.y.g gVar = this.f10186b;
        if (gVar != null) {
            gVar.f10263b.f10268a = jVar;
            gVar.invalidateSelf();
        }
        Object obj = this.f10187c;
        if (obj instanceof n) {
            ((n) obj).setShapeAppearanceModel(jVar);
        }
        c.d.b.b.s.a aVar = this.f10188d;
        if (aVar != null) {
            aVar.o = jVar;
            aVar.invalidateSelf();
        }
    }

    public boolean s() {
        throw null;
    }

    public final boolean t() {
        FloatingActionButton floatingActionButton = this.y;
        AtomicInteger atomicInteger = p.f1567a;
        return floatingActionButton.isLaidOut() && !this.y.isInEditMode();
    }

    public final boolean u() {
        return !this.f || this.y.getSizeDimension() >= this.k;
    }

    public void v() {
        throw null;
    }

    public final void w() {
        FloatingActionButton.b bVar;
        Drawable insetDrawable;
        Rect rect = this.A;
        e(rect);
        b.i.b.e.f(this.f10189e, "Didn't initialize content background");
        if (!s()) {
            c.d.b.b.x.b bVar2 = this.z;
            Drawable drawable = this.f10189e;
            FloatingActionButton.b bVar3 = (FloatingActionButton.b) bVar2;
            Objects.requireNonNull(bVar3);
            if (drawable != null) {
                bVar = bVar3;
                insetDrawable = drawable;
            }
            c.d.b.b.x.b bVar4 = this.z;
            int i = rect.left;
            int i2 = rect.top;
            int i3 = rect.right;
            int i4 = rect.bottom;
            FloatingActionButton.b bVar5 = (FloatingActionButton.b) bVar4;
            FloatingActionButton.this.n.set(i, i2, i3, i4);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            int i5 = floatingActionButton.k;
            floatingActionButton.setPadding(i + i5, i2 + i5, i3 + i5, i4 + i5);
        }
        insetDrawable = new InsetDrawable(this.f10189e, rect.left, rect.top, rect.right, rect.bottom);
        bVar = (FloatingActionButton.b) this.z;
        Objects.requireNonNull(bVar);
        super/*android.widget.ImageButton*/.setBackgroundDrawable(insetDrawable);
        c.d.b.b.x.b bVar6 = this.z;
        int i6 = rect.left;
        int i7 = rect.top;
        int i8 = rect.right;
        int i9 = rect.bottom;
        FloatingActionButton.b bVar7 = (FloatingActionButton.b) bVar6;
        FloatingActionButton.this.n.set(i6, i7, i8, i9);
        FloatingActionButton floatingActionButton2 = FloatingActionButton.this;
        int i10 = floatingActionButton2.k;
        floatingActionButton2.setPadding(i6 + i10, i7 + i10, i8 + i10, i9 + i10);
    }

    public void x(float f2) {
        c.d.b.b.y.g gVar = this.f10186b;
        if (gVar != null) {
            c.d.b.b.y.g.b bVar = gVar.f10263b;
            if (bVar.o != f2) {
                bVar.o = f2;
                gVar.y();
            }
        }
    }
}
