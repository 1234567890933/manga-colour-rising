package c.d.b.b.y;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class g extends Drawable implements n {
    public static final String x = g.class.getSimpleName();
    public static final Paint y = new Paint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f10263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m.f[] f10264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m.f[] f10265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BitSet f10266e;
    public boolean f;
    public final Matrix g;
    public final Path h;
    public final Path i;
    public final RectF j;
    public final RectF k;
    public final Region l;
    public final Region m;
    public j n;
    public final Paint o;
    public final Paint p;
    public final c.d.b.b.x.a q;
    public final k.b r;
    public final k s;
    public PorterDuffColorFilter t;
    public PorterDuffColorFilter u;
    public final RectF v;
    public boolean w;

    public class a implements k.b {
        public a() {
        }
    }

    public static final class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public j f10268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c.d.b.b.q.a f10269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorFilter f10270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ColorStateList f10271d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ColorStateList f10272e;
        public ColorStateList f;
        public ColorStateList g;
        public PorterDuff.Mode h;
        public Rect i;
        public float j;
        public float k;
        public float l;
        public int m;
        public float n;
        public float o;
        public float p;
        public int q;
        public int r;
        public int s;
        public int t;
        public boolean u;
        public Paint.Style v;

        public b(b bVar) {
            this.f10271d = null;
            this.f10272e = null;
            this.f = null;
            this.g = null;
            this.h = PorterDuff.Mode.SRC_IN;
            this.i = null;
            this.j = 1.0f;
            this.k = 1.0f;
            this.m = 255;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.f10268a = bVar.f10268a;
            this.f10269b = bVar.f10269b;
            this.l = bVar.l;
            this.f10270c = bVar.f10270c;
            this.f10271d = bVar.f10271d;
            this.f10272e = bVar.f10272e;
            this.h = bVar.h;
            this.g = bVar.g;
            this.m = bVar.m;
            this.j = bVar.j;
            this.s = bVar.s;
            this.q = bVar.q;
            this.u = bVar.u;
            this.k = bVar.k;
            this.n = bVar.n;
            this.o = bVar.o;
            this.p = bVar.p;
            this.r = bVar.r;
            this.t = bVar.t;
            this.f = bVar.f;
            this.v = bVar.v;
            if (bVar.i != null) {
                this.i = new Rect(bVar.i);
            }
        }

        public b(j jVar, c.d.b.b.q.a aVar) {
            this.f10271d = null;
            this.f10272e = null;
            this.f = null;
            this.g = null;
            this.h = PorterDuff.Mode.SRC_IN;
            this.i = null;
            this.j = 1.0f;
            this.k = 1.0f;
            this.m = 255;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.f10268a = jVar;
            this.f10269b = null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g(this);
            gVar.f = true;
            return gVar;
        }
    }

    public g() {
        this(new j());
    }

    public g(Context context, AttributeSet attributeSet, int i, int i2) {
        this(j.b(context, attributeSet, i, i2, new c.d.b.b.y.a(0)).a());
    }

    public g(j jVar) {
        this(new b(jVar, null));
    }

    public final void b(RectF rectF, Path path) {
        c(rectF, path);
        if (this.f10263b.j != 1.0f) {
            this.g.reset();
            Matrix matrix = this.g;
            float f = this.f10263b.j;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.g);
        }
        path.computeBounds(this.v, true);
    }

    public final void c(RectF rectF, Path path) {
        k kVar = this.s;
        b bVar = this.f10263b;
        kVar.a(bVar.f10268a, bVar.k, rectF, this.r, path);
    }

    public final PorterDuffColorFilter d(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        int color;
        int iE;
        if (colorStateList == null || mode == null) {
            return (!z || (iE = e((color = paint.getColor()))) == color) ? null : new PorterDuffColorFilter(iE, PorterDuff.Mode.SRC_IN);
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = e(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ed  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        this.o.setColorFilter(this.t);
        int alpha = this.o.getAlpha();
        Paint paint = this.o;
        int i = this.f10263b.m;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        this.p.setColorFilter(this.u);
        this.p.setStrokeWidth(this.f10263b.l);
        int alpha2 = this.p.getAlpha();
        Paint paint2 = this.p;
        int i2 = this.f10263b.m;
        paint2.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        if (this.f) {
            float f = -k();
            j jVar = this.f10263b.f10268a;
            Objects.requireNonNull(jVar);
            j.b bVar = new j.b(jVar);
            c bVar2 = jVar.f10278e;
            if (!(bVar2 instanceof h)) {
                bVar2 = new c.d.b.b.y.b(f, bVar2);
            }
            bVar.f10283e = bVar2;
            c bVar3 = jVar.f;
            if (!(bVar3 instanceof h)) {
                bVar3 = new c.d.b.b.y.b(f, bVar3);
            }
            bVar.f = bVar3;
            c bVar4 = jVar.h;
            if (!(bVar4 instanceof h)) {
                bVar4 = new c.d.b.b.y.b(f, bVar4);
            }
            bVar.h = bVar4;
            c bVar5 = jVar.g;
            if (!(bVar5 instanceof h)) {
                bVar5 = new c.d.b.b.y.b(f, bVar5);
            }
            bVar.g = bVar5;
            j jVarA = bVar.a();
            this.n = jVarA;
            k kVar = this.s;
            float f2 = this.f10263b.k;
            this.k.set(h());
            float fK = k();
            this.k.inset(fK, fK);
            kVar.a(jVarA, f2, this.k, null, this.i);
            b(h(), this.h);
            this.f = false;
        }
        b bVar6 = this.f10263b;
        int i3 = bVar6.q;
        if (i3 == 1 || bVar6.r <= 0) {
            z = false;
        } else {
            if (i3 != 2) {
                if (!((o() || this.h.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true)) {
                    z = false;
                }
            }
            z = true;
        }
        if (z) {
            canvas.save();
            canvas.translate(i(), j());
            if (this.w) {
                int iWidth = (int) (this.v.width() - getBounds().width());
                int iHeight = (int) (this.v.height() - getBounds().height());
                if (iWidth < 0 || iHeight < 0) {
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f10263b.r * 2) + ((int) this.v.width()) + iWidth, (this.f10263b.r * 2) + ((int) this.v.height()) + iHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                float f3 = (getBounds().left - this.f10263b.r) - iWidth;
                float f4 = (getBounds().top - this.f10263b.r) - iHeight;
                canvas2.translate(-f3, -f4);
                f(canvas2);
                canvas.drawBitmap(bitmapCreateBitmap, f3, f4, (Paint) null);
                bitmapCreateBitmap.recycle();
            } else {
                f(canvas);
            }
            canvas.restore();
        }
        b bVar7 = this.f10263b;
        Paint.Style style = bVar7.v;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            g(canvas, this.o, this.h, bVar7.f10268a, h());
        }
        if (m()) {
            Paint paint3 = this.p;
            Path path = this.i;
            j jVar2 = this.n;
            this.k.set(h());
            float fK2 = k();
            this.k.inset(fK2, fK2);
            g(canvas, paint3, path, jVar2, this.k);
        }
        this.o.setAlpha(alpha);
        this.p.setAlpha(alpha2);
    }

    public int e(int i) {
        b bVar = this.f10263b;
        float f = bVar.o + bVar.p + bVar.n;
        c.d.b.b.q.a aVar = bVar.f10269b;
        return aVar != null ? aVar.a(i, f) : i;
    }

    public final void f(Canvas canvas) {
        if (this.f10266e.cardinality() > 0) {
            Log.w(x, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f10263b.s != 0) {
            canvas.drawPath(this.h, this.q.f10255a);
        }
        for (int i = 0; i < 4; i++) {
            m.f fVar = this.f10264c[i];
            c.d.b.b.x.a aVar = this.q;
            int i2 = this.f10263b.r;
            Matrix matrix = m.f.f10308a;
            fVar.a(matrix, aVar, i2, canvas);
            this.f10265d[i].a(matrix, this.q, this.f10263b.r, canvas);
        }
        if (this.w) {
            int i3 = i();
            int iJ = j();
            canvas.translate(-i3, -iJ);
            canvas.drawPath(this.h, y);
            canvas.translate(i3, iJ);
        }
    }

    public final void g(Canvas canvas, Paint paint, Path path, j jVar, RectF rectF) {
        if (!jVar.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = jVar.f.a(rectF) * this.f10263b.k;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f10263b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f10263b.q == 2) {
            return;
        }
        if (o()) {
            outline.setRoundRect(getBounds(), l() * this.f10263b.k);
            return;
        }
        b(h(), this.h);
        if (this.h.isConvex() || Build.VERSION.SDK_INT >= 29) {
            try {
                outline.setConvexPath(this.h);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f10263b.i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.l.set(getBounds());
        b(h(), this.h);
        this.m.setPath(this.h, this.l);
        this.l.op(this.m, Region.Op.DIFFERENCE);
        return this.l;
    }

    public RectF h() {
        this.j.set(getBounds());
        return this.j;
    }

    public int i() {
        b bVar = this.f10263b;
        return (int) (Math.sin(Math.toRadians(bVar.t)) * ((double) bVar.s));
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f10263b.g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f10263b.f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f10263b.f10272e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f10263b.f10271d) != null && colorStateList4.isStateful())));
    }

    public int j() {
        b bVar = this.f10263b;
        return (int) (Math.cos(Math.toRadians(bVar.t)) * ((double) bVar.s));
    }

    public final float k() {
        if (m()) {
            return this.p.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public float l() {
        return this.f10263b.f10268a.f10278e.a(h());
    }

    public final boolean m() {
        Paint.Style style = this.f10263b.v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.p.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f10263b = new b(this.f10263b);
        return this;
    }

    public void n(Context context) {
        this.f10263b.f10269b = new c.d.b.b.q.a(context);
        y();
    }

    public boolean o() {
        return this.f10263b.f10268a.d(h());
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, c.d.b.b.t.j.b
    public boolean onStateChange(int[] iArr) {
        boolean z = w(iArr) || x();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public void p(float f) {
        b bVar = this.f10263b;
        if (bVar.o != f) {
            bVar.o = f;
            y();
        }
    }

    public void q(ColorStateList colorStateList) {
        b bVar = this.f10263b;
        if (bVar.f10271d != colorStateList) {
            bVar.f10271d = colorStateList;
            onStateChange(getState());
        }
    }

    public void r(float f) {
        b bVar = this.f10263b;
        if (bVar.k != f) {
            bVar.k = f;
            this.f = true;
            invalidateSelf();
        }
    }

    public void s(int i) {
        this.q.a(i);
        this.f10263b.u = false;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        b bVar = this.f10263b;
        if (bVar.m != i) {
            bVar.m = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10263b.f10270c = colorFilter;
        super.invalidateSelf();
    }

    @Override // c.d.b.b.y.n
    public void setShapeAppearanceModel(j jVar) {
        this.f10263b.f10268a = jVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f10263b.g = colorStateList;
        x();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        b bVar = this.f10263b;
        if (bVar.h != mode) {
            bVar.h = mode;
            x();
            super.invalidateSelf();
        }
    }

    public void t(float f, int i) {
        this.f10263b.l = f;
        invalidateSelf();
        v(ColorStateList.valueOf(i));
    }

    public void u(float f, ColorStateList colorStateList) {
        this.f10263b.l = f;
        invalidateSelf();
        v(colorStateList);
    }

    public void v(ColorStateList colorStateList) {
        b bVar = this.f10263b;
        if (bVar.f10272e != colorStateList) {
            bVar.f10272e = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean w(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f10263b.f10271d == null || color2 == (colorForState2 = this.f10263b.f10271d.getColorForState(iArr, (color2 = this.o.getColor())))) {
            z = false;
        } else {
            this.o.setColor(colorForState2);
            z = true;
        }
        if (this.f10263b.f10272e == null || color == (colorForState = this.f10263b.f10272e.getColorForState(iArr, (color = this.p.getColor())))) {
            return z;
        }
        this.p.setColor(colorForState);
        return true;
    }

    public final boolean x() {
        PorterDuffColorFilter porterDuffColorFilter = this.t;
        PorterDuffColorFilter porterDuffColorFilter2 = this.u;
        b bVar = this.f10263b;
        this.t = d(bVar.g, bVar.h, this.o, true);
        b bVar2 = this.f10263b;
        this.u = d(bVar2.f, bVar2.h, this.p, false);
        b bVar3 = this.f10263b;
        if (bVar3.u) {
            this.q.a(bVar3.g.getColorForState(getState(), 0));
        }
        return (Objects.equals(porterDuffColorFilter, this.t) && Objects.equals(porterDuffColorFilter2, this.u)) ? false : true;
    }

    public final void y() {
        b bVar = this.f10263b;
        float f = bVar.o + bVar.p;
        bVar.r = (int) Math.ceil(0.75f * f);
        this.f10263b.s = (int) Math.ceil(f * 0.25f);
        x();
        super.invalidateSelf();
    }

    public g(b bVar) {
        k kVar;
        this.f10264c = new m.f[4];
        this.f10265d = new m.f[4];
        this.f10266e = new BitSet(8);
        this.g = new Matrix();
        this.h = new Path();
        this.i = new Path();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new Region();
        this.m = new Region();
        Paint paint = new Paint(1);
        this.o = paint;
        Paint paint2 = new Paint(1);
        this.p = paint2;
        this.q = new c.d.b.b.x.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            kVar = k.a.f10289a;
        } else {
            kVar = new k();
        }
        this.s = kVar;
        this.v = new RectF();
        this.w = true;
        this.f10263b = bVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = y;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        x();
        w(getState());
        this.r = new a();
    }
}
