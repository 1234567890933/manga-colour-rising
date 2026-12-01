package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import b.i.j.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class ClockHandView extends View {
    public static final /* synthetic */ int q = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ValueAnimator f10794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10797e;
    public int f;
    public final List<c> g;
    public final int h;
    public final float i;
    public final Paint j;
    public final RectF k;
    public final int l;
    public float m;
    public boolean n;
    public double o;
    public int p;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ClockHandView clockHandView = ClockHandView.this;
            int i = ClockHandView.q;
            clockHandView.c(fFloatValue, true);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b(ClockHandView clockHandView) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public interface c {
        void a(float f, boolean z);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.g = new ArrayList();
        Paint paint = new Paint();
        this.j = paint;
        this.k = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.d.b.b.b.h, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.l = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.i = resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f, false);
        this.f = ViewConfiguration.get(context).getScaledTouchSlop();
        AtomicInteger atomicInteger = p.f1567a;
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(float f, float f2) {
        int degrees = ((int) Math.toDegrees(Math.atan2(f2 - (getHeight() / 2), f - (getWidth() / 2)))) + 90;
        return degrees < 0 ? degrees + 360 : degrees;
    }

    public void b(float f, boolean z) {
        ValueAnimator valueAnimator = this.f10794b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            c(f, false);
            return;
        }
        float f2 = this.m;
        if (Math.abs(f2 - f) > 180.0f) {
            if (f2 > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (f2 < 180.0f && f > 180.0f) {
                f2 += 360.0f;
            }
        }
        Pair pair = new Pair(Float.valueOf(f2), Float.valueOf(f));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((Float) pair.first).floatValue(), ((Float) pair.second).floatValue());
        this.f10794b = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        this.f10794b.addUpdateListener(new a());
        this.f10794b.addListener(new b(this));
        this.f10794b.start();
    }

    public final void c(float f, boolean z) {
        float f2 = f % 360.0f;
        this.m = f2;
        this.o = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        float fCos = (this.p * ((float) Math.cos(this.o))) + (getWidth() / 2);
        float fSin = (this.p * ((float) Math.sin(this.o))) + height;
        RectF rectF = this.k;
        int i = this.h;
        rectF.set(fCos - i, fSin - i, fCos + i, fSin + i);
        Iterator<c> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().a(f2, z);
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f = width;
        float fCos = (this.p * ((float) Math.cos(this.o))) + f;
        float f2 = height;
        float fSin = (this.p * ((float) Math.sin(this.o))) + f2;
        this.j.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.h, this.j);
        double dSin = Math.sin(this.o);
        double dCos = Math.cos(this.o);
        double d2 = this.p - this.h;
        this.j.setStrokeWidth(this.l);
        canvas.drawLine(f, f2, width + ((int) (dCos * d2)), height + ((int) (d2 * dSin)), this.j);
        canvas.drawCircle(f, f2, this.i, this.j);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b(this.m, false);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z3 = false;
        if (actionMasked == 0) {
            this.f10795c = x;
            this.f10796d = y;
            this.f10797e = true;
            this.n = false;
            z = false;
            z2 = true;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i = (int) (x - this.f10795c);
            int i2 = (int) (y - this.f10796d);
            this.f10797e = (i2 * i2) + (i * i) > this.f;
            z = this.n;
            if (actionMasked == 1) {
            }
            z2 = false;
        } else {
            z = false;
            z2 = false;
        }
        boolean z4 = this.n;
        float fA = a(x, y);
        boolean z5 = this.m != fA;
        if (z2 && z5) {
            z3 = true;
        } else if (z5 || z) {
            b(fA, false);
            z3 = true;
        }
        this.n = z4 | z3;
        return true;
    }
}
