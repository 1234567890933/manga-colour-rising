package c.c.a.a;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes.dex */
public class h implements View.OnTouchListener, c.c.a.a.b, View.OnLayoutChangeListener {
    public ImageView i;
    public GestureDetector j;
    public c.c.a.a.a k;
    public c.c.a.a.c q;
    public c.c.a.a.e r;
    public c.c.a.a.d s;
    public View.OnClickListener t;
    public View.OnLongClickListener u;
    public f v;
    public g w;
    public e x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Interpolator f2908b = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2909c = 200;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2910d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2911e = 1.75f;
    public float f = 3.0f;
    public boolean g = true;
    public boolean h = false;
    public final Matrix l = new Matrix();
    public final Matrix m = new Matrix();
    public final Matrix n = new Matrix();
    public final RectF o = new RectF();
    public final float[] p = new float[9];
    public int y = 2;
    public boolean z = true;
    public ImageView.ScaleType A = ImageView.ScaleType.FIT_CENTER;

    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            h hVar = h.this;
            if (hVar.w == null || hVar.l() > 1.0f || motionEvent.getPointerCount() > 1 || motionEvent2.getPointerCount() > 1) {
                return false;
            }
            return h.this.w.onFling(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            h hVar = h.this;
            View.OnLongClickListener onLongClickListener = hVar.u;
            if (onLongClickListener != null) {
                onLongClickListener.onLongClick(hVar.i);
            }
        }
    }

    public class b implements GestureDetector.OnDoubleTapListener {
        public b() {
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            try {
                float fL = h.this.l();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                h hVar = h.this;
                float f = hVar.f2911e;
                if (fL >= f) {
                    if (fL >= f) {
                        f = hVar.f;
                        if (fL < f) {
                        }
                        return true;
                    }
                    hVar.r(hVar.f2910d, x, y, true);
                    return true;
                }
                hVar.r(f, x, y, true);
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            h hVar = h.this;
            View.OnClickListener onClickListener = hVar.t;
            if (onClickListener != null) {
                onClickListener.onClick(hVar.i);
            }
            RectF rectFC = h.this.c();
            if (rectFC == null) {
                return false;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (!rectFC.contains(x, y)) {
                h hVar2 = h.this;
                c.c.a.a.d dVar = hVar2.s;
                if (dVar == null) {
                    return false;
                }
                dVar.a(hVar2.i);
                return false;
            }
            float fWidth = (x - rectFC.left) / rectFC.width();
            float fHeight = (y - rectFC.top) / rectFC.height();
            h hVar3 = h.this;
            c.c.a.a.e eVar = hVar3.r;
            if (eVar == null) {
                return true;
            }
            eVar.a(hVar3.i, fWidth, fHeight);
            return true;
        }
    }

    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2914a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f2914a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2914a[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2914a[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2914a[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f2915b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f2916c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f2917d = System.currentTimeMillis();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f2918e;
        public final float f;

        public d(float f, float f2, float f3, float f4) {
            this.f2915b = f3;
            this.f2916c = f4;
            this.f2918e = f;
            this.f = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            float interpolation = h.this.f2908b.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.f2917d) * 1.0f) / h.this.f2909c));
            float f = this.f2918e;
            h.this.m(c.a.a.a.a.a(this.f, f, interpolation, f) / h.this.l(), this.f2915b, this.f2916c);
            if (interpolation < 1.0f) {
                h.this.i.postOnAnimation(this);
            }
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final OverScroller f2919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2921d;

        public e(Context context) {
            this.f2919b = new OverScroller(context);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f2919b.isFinished() && this.f2919b.computeScrollOffset()) {
                int currX = this.f2919b.getCurrX();
                int currY = this.f2919b.getCurrY();
                h.this.n.postTranslate(this.f2920c - currX, this.f2921d - currY);
                h hVar = h.this;
                hVar.q(hVar.e());
                this.f2920c = currX;
                this.f2921d = currY;
                h.this.i.postOnAnimation(this);
            }
        }
    }

    public h(ImageView imageView) {
        this.i = imageView;
        imageView.setOnTouchListener(this);
        imageView.addOnLayoutChangeListener(this);
        if (imageView.isInEditMode()) {
            return;
        }
        this.k = new c.c.a.a.a(imageView.getContext(), this);
        GestureDetector gestureDetector = new GestureDetector(imageView.getContext(), new a());
        this.j = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new b());
    }

    public final void a() {
        if (b()) {
            q(e());
        }
    }

    public final boolean b() {
        float f;
        float f2;
        float f3;
        RectF rectFD = d(e());
        if (rectFD == null) {
            return false;
        }
        float fHeight = rectFD.height();
        float fWidth = rectFD.width();
        float fG = g(this.i);
        float f4 = 0.0f;
        if (fHeight <= fG) {
            int i = c.f2914a[this.A.ordinal()];
            if (i != 2) {
                fG -= fHeight;
                if (i != 3) {
                    fG /= 2.0f;
                }
                f2 = rectFD.top;
            } else {
                f = rectFD.top;
                f3 = -f;
            }
        } else {
            f = rectFD.top;
            if (f > 0.0f) {
                f3 = -f;
            } else {
                f2 = rectFD.bottom;
                f3 = f2 < fG ? fG - f2 : 0.0f;
            }
        }
        float fI = i(this.i);
        if (fWidth <= fI) {
            int i2 = c.f2914a[this.A.ordinal()];
            if (i2 != 2) {
                float f5 = fI - fWidth;
                if (i2 != 3) {
                    f5 /= 2.0f;
                }
                f4 = f5 - rectFD.left;
            } else {
                f4 = -rectFD.left;
            }
            this.y = 2;
        } else {
            float f6 = rectFD.left;
            if (f6 > 0.0f) {
                this.y = 0;
                f4 = -f6;
            } else {
                float f7 = rectFD.right;
                if (f7 < fI) {
                    f4 = fI - f7;
                    this.y = 1;
                } else {
                    this.y = -1;
                }
            }
        }
        this.n.postTranslate(f4, f3);
        return true;
    }

    public RectF c() {
        b();
        return d(e());
    }

    public final RectF d(Matrix matrix) {
        Drawable drawable = this.i.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.o.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.o);
        return this.o;
    }

    public final Matrix e() {
        this.m.set(this.l);
        this.m.postConcat(this.n);
        return this.m;
    }

    public final int g(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    public final int i(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    public float l() {
        this.n.getValues(this.p);
        float fPow = (float) Math.pow(this.p[0], 2.0d);
        this.n.getValues(this.p);
        return (float) Math.sqrt(fPow + ((float) Math.pow(this.p[3], 2.0d)));
    }

    public void m(float f, float f2, float f3) {
        if (l() < this.f || f < 1.0f) {
            if (l() > this.f2910d || f > 1.0f) {
                f fVar = this.v;
                if (fVar != null) {
                    fVar.a(f, f2, f3);
                }
                this.n.postScale(f, f, f2, f3);
                a();
            }
        }
    }

    public final void o() {
        this.n.reset();
        this.n.postRotate(0.0f);
        a();
        q(e());
        b();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        t(this.i.getDrawable());
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0080  */
    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0095  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        c.c.a.a.a aVar;
        boolean z2;
        GestureDetector gestureDetector;
        boolean zC;
        boolean z3;
        boolean z4;
        boolean z5;
        RectF rectFC;
        boolean z6 = false;
        if (!this.z) {
            return false;
        }
        if (!(((ImageView) view).getDrawable() != null)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if ((action == 1 || action == 3) && l() < this.f2910d && (rectFC = c()) != null) {
                view.post(new d(l(), this.f2910d, rectFC.centerX(), rectFC.centerY()));
                z = true;
            }
            aVar = this.k;
            if (aVar != null) {
                zC = aVar.c();
                c.c.a.a.a aVar2 = this.k;
                z3 = aVar2.f2906e;
                try {
                    aVar2.f2904c.onTouchEvent(motionEvent);
                    aVar2.d(motionEvent);
                } catch (IllegalArgumentException unused) {
                }
                if (!zC || this.k.c()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (!z3 || this.k.f2906e) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z4 && z5) {
                    z6 = true;
                }
                this.h = z6;
                z2 = true;
            } else {
                z2 = z;
            }
            gestureDetector = this.j;
            if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
        }
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        e eVar = this.x;
        if (eVar != null) {
            eVar.f2919b.forceFinished(true);
            this.x = null;
        }
        z = false;
        aVar = this.k;
        if (aVar != null) {
            zC = aVar.c();
            c.c.a.a.a aVar3 = this.k;
            z3 = aVar3.f2906e;
            aVar3.f2904c.onTouchEvent(motionEvent);
            aVar3.d(motionEvent);
            if (zC) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (z3) {
                z5 = false;
            } else {
                z5 = false;
            }
            if (z4) {
                z6 = true;
            }
            this.h = z6;
            z2 = true;
        } else {
            z2 = z;
        }
        gestureDetector = this.j;
        return gestureDetector == null ? z2 : z2;
    }

    public final void q(Matrix matrix) {
        RectF rectFD;
        this.i.setImageMatrix(matrix);
        if (this.q == null || (rectFD = d(matrix)) == null) {
            return;
        }
        this.q.a(rectFD);
    }

    public void r(float f, float f2, float f3, boolean z) {
        if (f < this.f2910d || f > this.f) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (z) {
            this.i.post(new d(l(), f, f2, f3));
        } else {
            this.n.setScale(f, f, f2, f3);
            a();
        }
    }

    public void s() {
        if (this.z) {
            t(this.i.getDrawable());
        } else {
            o();
        }
    }

    public final void t(Drawable drawable) {
        Matrix matrix;
        Matrix.ScaleToFit scaleToFit;
        float fMin;
        if (drawable == null) {
            return;
        }
        float fI = i(this.i);
        float fG = g(this.i);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.l.reset();
        float f = intrinsicWidth;
        float f2 = fI / f;
        float f3 = intrinsicHeight;
        float f4 = fG / f3;
        ImageView.ScaleType scaleType = this.A;
        if (scaleType == ImageView.ScaleType.CENTER) {
            this.l.postTranslate((fI - f) / 2.0f, (fG - f3) / 2.0f);
        } else {
            if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                fMin = Math.max(f2, f4);
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                fMin = Math.min(1.0f, Math.min(f2, f4));
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, f, f3);
                RectF rectF2 = new RectF(0.0f, 0.0f, fI, fG);
                if (((int) 0.0f) % 180 != 0) {
                    rectF = new RectF(0.0f, 0.0f, f3, f);
                }
                int i = c.f2914a[this.A.ordinal()];
                if (i == 1) {
                    matrix = this.l;
                    scaleToFit = Matrix.ScaleToFit.CENTER;
                } else if (i == 2) {
                    matrix = this.l;
                    scaleToFit = Matrix.ScaleToFit.START;
                } else if (i == 3) {
                    matrix = this.l;
                    scaleToFit = Matrix.ScaleToFit.END;
                } else if (i == 4) {
                    matrix = this.l;
                    scaleToFit = Matrix.ScaleToFit.FILL;
                }
                matrix.setRectToRect(rectF, rectF2, scaleToFit);
            }
            this.l.postScale(fMin, fMin);
            this.l.postTranslate((fI - (f * fMin)) / 2.0f, (fG - (f3 * fMin)) / 2.0f);
        }
        o();
    }
}
