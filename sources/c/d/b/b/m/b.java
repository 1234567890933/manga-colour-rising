package c.d.b.b.m;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import b.i.b.e;
import c.d.b.b.t.j;
import c.d.b.b.y.g;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class b extends g implements Drawable.Callback, j.b {
    public static final int[] I0 = {R.attr.state_enabled};
    public static final ShapeDrawable J0 = new ShapeDrawable(new OvalShape());
    public ColorStateList A;
    public int[] A0;
    public float B;
    public boolean B0;
    public float C;
    public ColorStateList C0;
    public ColorStateList D;
    public WeakReference<a> D0;
    public float E;
    public TextUtils.TruncateAt E0;
    public ColorStateList F;
    public boolean F0;
    public CharSequence G;
    public int G0;
    public boolean H;
    public boolean H0;
    public Drawable I;
    public ColorStateList J;
    public float K;
    public boolean L;
    public boolean M;
    public Drawable N;
    public Drawable O;
    public ColorStateList P;
    public float Q;
    public CharSequence R;
    public boolean S;
    public boolean T;
    public Drawable U;
    public ColorStateList V;
    public c.d.b.b.c.g W;
    public c.d.b.b.c.g X;
    public float Y;
    public float Z;
    public float a0;
    public float b0;
    public float c0;
    public float d0;
    public float e0;
    public float f0;
    public final Context g0;
    public final Paint h0;
    public final Paint.FontMetrics i0;
    public final RectF j0;
    public final PointF k0;
    public final Path l0;
    public final j m0;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public int r0;
    public int s0;
    public boolean t0;
    public int u0;
    public int v0;
    public ColorFilter w0;
    public PorterDuffColorFilter x0;
    public ColorStateList y0;
    public ColorStateList z;
    public PorterDuff.Mode z0;

    public interface a {
        void a();
    }

    public b(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.C = -1.0f;
        this.h0 = new Paint(1);
        this.i0 = new Paint.FontMetrics();
        this.j0 = new RectF();
        this.k0 = new PointF();
        this.l0 = new Path();
        this.v0 = 255;
        this.z0 = PorterDuff.Mode.SRC_IN;
        this.D0 = new WeakReference<>(null);
        this.f10263b.f10269b = new c.d.b.b.q.a(context);
        y();
        this.g0 = context;
        j jVar = new j(this);
        this.m0 = jVar;
        this.G = "";
        jVar.f10220a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = I0;
        setState(iArr);
        f0(iArr);
        this.F0 = true;
        int[] iArr2 = c.d.b.b.w.a.f10250a;
        J0.setTint(-1);
    }

    public static boolean I(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean J(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006a A[PHI: r1
      0x006a: PHI (r1v3 float) = (r1v2 float), (r1v2 float), (r1v12 float) binds: [B:15:0x003f, B:16:0x0041, B:18:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    public final void A(Rect rect, RectF rectF) {
        float intrinsicHeight;
        rectF.setEmpty();
        if (q0() || p0()) {
            float f = this.Y + this.Z;
            float fH = H();
            if (getLayoutDirection() == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + fH;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - fH;
            }
            Drawable drawable = this.t0 ? this.U : this.I;
            float fCeil = this.K;
            if (fCeil > 0.0f || drawable == null) {
                intrinsicHeight = fCeil;
            } else {
                fCeil = (float) Math.ceil(TypedValue.applyDimension(1, 24, this.g0.getResources().getDisplayMetrics()));
                if (drawable.getIntrinsicHeight() <= fCeil) {
                    intrinsicHeight = drawable.getIntrinsicHeight();
                } else {
                    intrinsicHeight = fCeil;
                }
            }
            float fExactCenterY = rect.exactCenterY() - (intrinsicHeight / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + intrinsicHeight;
        }
    }

    public float B() {
        if (!q0() && !p0()) {
            return 0.0f;
        }
        return H() + this.Z + this.a0;
    }

    public final void C(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (r0()) {
            float f = this.f0 + this.e0;
            if (getLayoutDirection() == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.Q;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.Q;
            }
            float fExactCenterY = rect.exactCenterY();
            float f4 = this.Q;
            float f5 = fExactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    public final void D(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (r0()) {
            float f = this.f0 + this.e0 + this.Q + this.d0 + this.c0;
            if (getLayoutDirection() == 0) {
                float f2 = rect.right;
                rectF.right = f2;
                rectF.left = f2 - f;
            } else {
                int i = rect.left;
                rectF.left = i;
                rectF.right = i + f;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    public float E() {
        if (r0()) {
            return this.d0 + this.Q + this.e0;
        }
        return 0.0f;
    }

    public float F() {
        return this.H0 ? l() : this.C;
    }

    public Drawable G() {
        Drawable drawable = this.N;
        if (drawable != null) {
            return e.R(drawable);
        }
        return null;
    }

    public final float H() {
        Drawable drawable = this.t0 ? this.U : this.I;
        float f = this.K;
        return (f > 0.0f || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    public void K() {
        a aVar = this.D0.get();
        if (aVar != null) {
            aVar.a();
        }
    }

    public final boolean L(int[] iArr, int[] iArr2) {
        boolean z;
        boolean z2;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.z;
        int iE = e(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.n0) : 0);
        boolean state = true;
        if (this.n0 != iE) {
            this.n0 = iE;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.A;
        int iE2 = e(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.o0) : 0);
        if (this.o0 != iE2) {
            this.o0 = iE2;
            zOnStateChange = true;
        }
        int iA = b.i.d.a.a(iE2, iE);
        if ((this.p0 != iA) | (this.f10263b.f10271d == null)) {
            this.p0 = iA;
            q(ColorStateList.valueOf(iA));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.D;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.q0) : 0;
        if (this.q0 != colorForState) {
            this.q0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.C0 == null || !c.d.b.b.w.a.c(iArr)) ? 0 : this.C0.getColorForState(iArr, this.r0);
        if (this.r0 != colorForState2) {
            this.r0 = colorForState2;
            if (this.B0) {
                zOnStateChange = true;
            }
        }
        c.d.b.b.v.b bVar = this.m0.f;
        int colorForState3 = (bVar == null || (colorStateList = bVar.f10240a) == null) ? 0 : colorStateList.getColorForState(iArr, this.s0);
        if (this.s0 != colorForState3) {
            this.s0 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 != null) {
            int length = state2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                if (state2[i] == 16842912) {
                    z = true;
                    break;
                }
                i++;
            }
        } else {
            z = false;
            break;
        }
        boolean z3 = z && this.S;
        if (this.t0 == z3 || this.U == null) {
            z2 = false;
        } else {
            float fB = B();
            this.t0 = z3;
            if (fB != B()) {
                zOnStateChange = true;
                z2 = true;
            } else {
                z2 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.y0;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.u0) : 0;
        if (this.u0 != colorForState4) {
            this.u0 = colorForState4;
            this.x0 = c.d.b.b.a.C(this, this.y0, this.z0);
        } else {
            state = zOnStateChange;
        }
        if (J(this.I)) {
            state |= this.I.setState(iArr);
        }
        if (J(this.U)) {
            state |= this.U.setState(iArr);
        }
        if (J(this.N)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.N.setState(iArr3);
        }
        int[] iArr4 = c.d.b.b.w.a.f10250a;
        if (J(this.O)) {
            state |= this.O.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z2) {
            K();
        }
        return state;
    }

    public void M(boolean z) {
        if (this.S != z) {
            this.S = z;
            float fB = B();
            if (!z && this.t0) {
                this.t0 = false;
            }
            float fB2 = B();
            invalidateSelf();
            if (fB != fB2) {
                K();
            }
        }
    }

    public void N(Drawable drawable) {
        if (this.U != drawable) {
            float fB = B();
            this.U = drawable;
            float fB2 = B();
            s0(this.U);
            z(this.U);
            invalidateSelf();
            if (fB != fB2) {
                K();
            }
        }
    }

    public void O(ColorStateList colorStateList) {
        if (this.V != colorStateList) {
            this.V = colorStateList;
            if (this.T && this.U != null && this.S) {
                this.U.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void P(boolean z) {
        if (this.T != z) {
            boolean zP0 = p0();
            this.T = z;
            boolean zP1 = p0();
            if (zP0 != zP1) {
                if (zP1) {
                    z(this.U);
                } else {
                    s0(this.U);
                }
                invalidateSelf();
                K();
            }
        }
    }

    public void Q(ColorStateList colorStateList) {
        if (this.A != colorStateList) {
            this.A = colorStateList;
            onStateChange(getState());
        }
    }

    @Deprecated
    public void R(float f) {
        if (this.C != f) {
            this.C = f;
            this.f10263b.f10268a = this.f10263b.f10268a.e(f);
            invalidateSelf();
        }
    }

    public void S(float f) {
        if (this.f0 != f) {
            this.f0 = f;
            invalidateSelf();
            K();
        }
    }

    public void T(Drawable drawable) {
        Drawable drawable2 = this.I;
        Drawable drawableR = drawable2 != null ? e.R(drawable2) : null;
        if (drawableR != drawable) {
            float fB = B();
            this.I = drawable != null ? drawable.mutate() : null;
            float fB2 = B();
            s0(drawableR);
            if (q0()) {
                z(this.I);
            }
            invalidateSelf();
            if (fB != fB2) {
                K();
            }
        }
    }

    public void U(float f) {
        if (this.K != f) {
            float fB = B();
            this.K = f;
            float fB2 = B();
            invalidateSelf();
            if (fB != fB2) {
                K();
            }
        }
    }

    public void V(ColorStateList colorStateList) {
        this.L = true;
        if (this.J != colorStateList) {
            this.J = colorStateList;
            if (q0()) {
                this.I.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void W(boolean z) {
        if (this.H != z) {
            boolean zQ0 = q0();
            this.H = z;
            boolean zQ1 = q0();
            if (zQ0 != zQ1) {
                if (zQ1) {
                    z(this.I);
                } else {
                    s0(this.I);
                }
                invalidateSelf();
                K();
            }
        }
    }

    public void X(float f) {
        if (this.B != f) {
            this.B = f;
            invalidateSelf();
            K();
        }
    }

    public void Y(float f) {
        if (this.Y != f) {
            this.Y = f;
            invalidateSelf();
            K();
        }
    }

    public void Z(ColorStateList colorStateList) {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            if (this.H0) {
                v(colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // c.d.b.b.t.j.b
    public void a() {
        K();
        invalidateSelf();
    }

    public void a0(float f) {
        if (this.E != f) {
            this.E = f;
            this.h0.setStrokeWidth(f);
            if (this.H0) {
                this.f10263b.l = f;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    public void b0(Drawable drawable) {
        Drawable drawableG = G();
        if (drawableG != drawable) {
            float fE = E();
            this.N = drawable != null ? drawable.mutate() : null;
            int[] iArr = c.d.b.b.w.a.f10250a;
            this.O = new RippleDrawable(c.d.b.b.w.a.b(this.F), this.N, J0);
            float fE2 = E();
            s0(drawableG);
            if (r0()) {
                z(this.N);
            }
            invalidateSelf();
            if (fE != fE2) {
                K();
            }
        }
    }

    public void c0(float f) {
        if (this.e0 != f) {
            this.e0 = f;
            invalidateSelf();
            if (r0()) {
                K();
            }
        }
    }

    public void d0(float f) {
        if (this.Q != f) {
            this.Q = f;
            invalidateSelf();
            if (r0()) {
                K();
            }
        }
    }

    @Override // c.d.b.b.y.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        int iSave;
        float f;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i = this.v0) == 0) {
            return;
        }
        int iSaveLayerAlpha = i < 255 ? canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i) : 0;
        if (!this.H0) {
            this.h0.setColor(this.n0);
            this.h0.setStyle(Paint.Style.FILL);
            this.j0.set(bounds);
            canvas.drawRoundRect(this.j0, F(), F(), this.h0);
        }
        if (!this.H0) {
            this.h0.setColor(this.o0);
            this.h0.setStyle(Paint.Style.FILL);
            Paint paint = this.h0;
            ColorFilter colorFilter = this.w0;
            if (colorFilter == null) {
                colorFilter = this.x0;
            }
            paint.setColorFilter(colorFilter);
            this.j0.set(bounds);
            canvas.drawRoundRect(this.j0, F(), F(), this.h0);
        }
        if (this.H0) {
            super.draw(canvas);
        }
        if (this.E > 0.0f && !this.H0) {
            this.h0.setColor(this.q0);
            this.h0.setStyle(Paint.Style.STROKE);
            if (!this.H0) {
                Paint paint2 = this.h0;
                ColorFilter colorFilter2 = this.w0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.x0;
                }
                paint2.setColorFilter(colorFilter2);
            }
            RectF rectF = this.j0;
            float f2 = bounds.left;
            float f3 = this.E / 2.0f;
            rectF.set(f2 + f3, bounds.top + f3, bounds.right - f3, bounds.bottom - f3);
            float f4 = this.C - (this.E / 2.0f);
            canvas.drawRoundRect(this.j0, f4, f4, this.h0);
        }
        this.h0.setColor(this.r0);
        this.h0.setStyle(Paint.Style.FILL);
        this.j0.set(bounds);
        if (this.H0) {
            c(new RectF(bounds), this.l0);
            g(canvas, this.h0, this.l0, this.f10263b.f10268a, h());
        } else {
            canvas.drawRoundRect(this.j0, F(), F(), this.h0);
        }
        if (q0()) {
            A(bounds, this.j0);
            RectF rectF2 = this.j0;
            float f5 = rectF2.left;
            float f6 = rectF2.top;
            canvas.translate(f5, f6);
            this.I.setBounds(0, 0, (int) this.j0.width(), (int) this.j0.height());
            this.I.draw(canvas);
            canvas.translate(-f5, -f6);
        }
        if (p0()) {
            A(bounds, this.j0);
            RectF rectF3 = this.j0;
            float f7 = rectF3.left;
            float f8 = rectF3.top;
            canvas.translate(f7, f8);
            this.U.setBounds(0, 0, (int) this.j0.width(), (int) this.j0.height());
            this.U.draw(canvas);
            canvas.translate(-f7, -f8);
        }
        if (!this.F0 || this.G == null) {
            i2 = iSaveLayerAlpha;
            i3 = 0;
            i4 = 255;
        } else {
            PointF pointF = this.k0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            if (this.G != null) {
                float fB = B() + this.Y + this.b0;
                if (getLayoutDirection() == 0) {
                    pointF.x = bounds.left + fB;
                    align = Paint.Align.LEFT;
                } else {
                    pointF.x = bounds.right - fB;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                this.m0.f10220a.getFontMetrics(this.i0);
                Paint.FontMetrics fontMetrics = this.i0;
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            RectF rectF4 = this.j0;
            rectF4.setEmpty();
            if (this.G != null) {
                float fB2 = B() + this.Y + this.b0;
                float fE = E() + this.f0 + this.c0;
                if (getLayoutDirection() == 0) {
                    rectF4.left = bounds.left + fB2;
                    f = bounds.right - fE;
                } else {
                    rectF4.left = bounds.left + fE;
                    f = bounds.right - fB2;
                }
                rectF4.right = f;
                rectF4.top = bounds.top;
                rectF4.bottom = bounds.bottom;
            }
            j jVar = this.m0;
            if (jVar.f != null) {
                jVar.f10220a.drawableState = getState();
                j jVar2 = this.m0;
                jVar2.f.c(this.g0, jVar2.f10220a, jVar2.f10221b);
            }
            this.m0.f10220a.setTextAlign(align);
            boolean z = Math.round(this.m0.a(this.G.toString())) > Math.round(this.j0.width());
            if (z) {
                iSave = canvas.save();
                canvas.clipRect(this.j0);
            } else {
                iSave = 0;
            }
            CharSequence charSequenceEllipsize = this.G;
            if (z && this.E0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.m0.f10220a, this.j0.width(), this.E0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF2 = this.k0;
            i2 = iSaveLayerAlpha;
            i3 = 0;
            i4 = 255;
            canvas.drawText(charSequence, 0, length, pointF2.x, pointF2.y, this.m0.f10220a);
            if (z) {
                canvas.restoreToCount(iSave);
            }
        }
        if (r0()) {
            C(bounds, this.j0);
            RectF rectF5 = this.j0;
            float f9 = rectF5.left;
            float f10 = rectF5.top;
            canvas.translate(f9, f10);
            this.N.setBounds(i3, i3, (int) this.j0.width(), (int) this.j0.height());
            int[] iArr = c.d.b.b.w.a.f10250a;
            this.O.setBounds(this.N.getBounds());
            this.O.jumpToCurrentState();
            this.O.draw(canvas);
            canvas.translate(-f9, -f10);
        }
        if (this.v0 < i4) {
            canvas.restoreToCount(i2);
        }
    }

    public void e0(float f) {
        if (this.d0 != f) {
            this.d0 = f;
            invalidateSelf();
            if (r0()) {
                K();
            }
        }
    }

    public boolean f0(int[] iArr) {
        if (Arrays.equals(this.A0, iArr)) {
            return false;
        }
        this.A0 = iArr;
        if (r0()) {
            return L(getState(), iArr);
        }
        return false;
    }

    public void g0(ColorStateList colorStateList) {
        if (this.P != colorStateList) {
            this.P = colorStateList;
            if (r0()) {
                this.N.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.v0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.w0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.B;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(E() + this.m0.a(this.G.toString()) + B() + this.Y + this.b0 + this.c0 + this.f0), this.G0);
    }

    @Override // c.d.b.b.y.g, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // c.d.b.b.y.g, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.H0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.B, this.C);
        } else {
            outline.setRoundRect(bounds, this.C);
        }
        outline.setAlpha(this.v0 / 255.0f);
    }

    public void h0(boolean z) {
        if (this.M != z) {
            boolean zR0 = r0();
            this.M = z;
            boolean zR1 = r0();
            if (zR0 != zR1) {
                if (zR1) {
                    z(this.N);
                } else {
                    s0(this.N);
                }
                invalidateSelf();
                K();
            }
        }
    }

    public void i0(float f) {
        if (this.a0 != f) {
            float fB = B();
            this.a0 = f;
            float fB2 = B();
            invalidateSelf();
            if (fB != fB2) {
                K();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // c.d.b.b.y.g, android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        if (!I(this.z) && !I(this.A) && !I(this.D) && (!this.B0 || !I(this.C0))) {
            c.d.b.b.v.b bVar = this.m0.f;
            if (!((bVar == null || (colorStateList = bVar.f10240a) == null || !colorStateList.isStateful()) ? false : true)) {
                if (!(this.T && this.U != null && this.S) && !J(this.I) && !J(this.U) && !I(this.y0)) {
                    return false;
                }
            }
        }
        return true;
    }

    public void j0(float f) {
        if (this.Z != f) {
            float fB = B();
            this.Z = f;
            float fB2 = B();
            invalidateSelf();
            if (fB != fB2) {
                K();
            }
        }
    }

    public void k0(ColorStateList colorStateList) {
        if (this.F != colorStateList) {
            this.F = colorStateList;
            this.C0 = this.B0 ? c.d.b.b.w.a.b(colorStateList) : null;
            onStateChange(getState());
        }
    }

    public void l0(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.G, charSequence)) {
            return;
        }
        this.G = charSequence;
        this.m0.f10223d = true;
        invalidateSelf();
        K();
    }

    public void m0(float f) {
        if (this.c0 != f) {
            this.c0 = f;
            invalidateSelf();
            K();
        }
    }

    public void n0(float f) {
        if (this.b0 != f) {
            this.b0 = f;
            invalidateSelf();
            K();
        }
    }

    public void o0(boolean z) {
        if (this.B0 != z) {
            this.B0 = z;
            this.C0 = z ? c.d.b.b.w.a.b(this.F) : null;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (q0()) {
            zOnLayoutDirectionChanged |= this.I.setLayoutDirection(i);
        }
        if (p0()) {
            zOnLayoutDirectionChanged |= this.U.setLayoutDirection(i);
        }
        if (r0()) {
            zOnLayoutDirectionChanged |= this.N.setLayoutDirection(i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (q0()) {
            zOnLevelChange |= this.I.setLevel(i);
        }
        if (p0()) {
            zOnLevelChange |= this.U.setLevel(i);
        }
        if (r0()) {
            zOnLevelChange |= this.N.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // c.d.b.b.y.g, android.graphics.drawable.Drawable, c.d.b.b.t.j.b
    public boolean onStateChange(int[] iArr) {
        if (this.H0) {
            super.onStateChange(iArr);
        }
        return L(iArr, this.A0);
    }

    public final boolean p0() {
        return this.T && this.U != null && this.t0;
    }

    public final boolean q0() {
        return this.H && this.I != null;
    }

    public final boolean r0() {
        return this.M && this.N != null;
    }

    public final void s0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // c.d.b.b.y.g, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.v0 != i) {
            this.v0 = i;
            invalidateSelf();
        }
    }

    @Override // c.d.b.b.y.g, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.w0 != colorFilter) {
            this.w0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // c.d.b.b.y.g, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.y0 != colorStateList) {
            this.y0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // c.d.b.b.y.g, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.z0 != mode) {
            this.z0 = mode;
            this.x0 = c.d.b.b.a.C(this, this.y0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (q0()) {
            visible |= this.I.setVisible(z, z2);
        }
        if (p0()) {
            visible |= this.U.setVisible(z, z2);
        }
        if (r0()) {
            visible |= this.N.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void z(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.N) {
            if (drawable.isStateful()) {
                drawable.setState(this.A0);
            }
            drawable.setTintList(this.P);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.I;
        if (drawable == drawable2 && this.L) {
            drawable2.setTintList(this.J);
        }
    }
}
