package c.d.b.b.s;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import c.d.b.b.y.j;
import c.d.b.b.y.k;

/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f10171b;
    public float h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public j o;
    public ColorStateList p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f10170a = k.a.f10289a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f10172c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f10173d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f10174e = new RectF();
    public final RectF f = new RectF();
    public final b g = new b(null);
    public boolean n = true;

    public class b extends Drawable.ConstantState {
        public b(C0093a c0093a) {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return a.this;
        }
    }

    public a(j jVar) {
        this.o = jVar;
        Paint paint = new Paint(1);
        this.f10171b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    public RectF a() {
        this.f.set(getBounds());
        return this.f;
    }

    public void b(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.m = colorStateList.getColorForState(getState(), this.m);
        }
        this.p = colorStateList;
        this.n = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.n) {
            Paint paint = this.f10171b;
            Rect rect = this.f10173d;
            copyBounds(rect);
            float fHeight = this.h / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{b.i.d.a.a(this.i, this.m), b.i.d.a.a(this.j, this.m), b.i.d.a.a(b.i.d.a.c(this.j, 0), this.m), b.i.d.a.a(b.i.d.a.c(this.l, 0), this.m), b.i.d.a.a(this.l, this.m), b.i.d.a.a(this.k, this.m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP));
            this.n = false;
        }
        float strokeWidth = this.f10171b.getStrokeWidth() / 2.0f;
        copyBounds(this.f10173d);
        this.f10174e.set(this.f10173d);
        float fMin = Math.min(this.o.f10278e.a(a()), this.f10174e.width() / 2.0f);
        if (this.o.d(a())) {
            this.f10174e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f10174e, fMin, fMin, this.f10171b);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.o.d(a())) {
            outline.setRoundRect(getBounds(), this.o.f10278e.a(a()));
            return;
        }
        copyBounds(this.f10173d);
        this.f10174e.set(this.f10173d);
        this.f10170a.a(this.o, 1.0f, this.f10174e, null, this.f10172c);
        if (this.f10172c.isConvex()) {
            outline.setConvexPath(this.f10172c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (!this.o.d(a())) {
            return true;
        }
        int iRound = Math.round(this.h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.m)) != this.m) {
            this.n = true;
            this.m = colorForState;
        }
        if (this.n) {
            invalidateSelf();
        }
        return this.n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f10171b.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10171b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
