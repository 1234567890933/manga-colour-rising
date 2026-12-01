package c.d.b.b.t;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public float A;
    public float B;
    public int[] C;
    public boolean D;
    public final TextPaint E;
    public final TextPaint F;
    public TimeInterpolator G;
    public TimeInterpolator H;
    public float I;
    public float J;
    public float K;
    public ColorStateList L;
    public float M;
    public StaticLayout N;
    public float O;
    public float P;
    public float Q;
    public CharSequence R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f10202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f10205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f10206e;
    public final RectF f;
    public int g = 16;
    public int h = 16;
    public float i = 15.0f;
    public float j = 15.0f;
    public ColorStateList k;
    public ColorStateList l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public Typeface s;
    public Typeface t;
    public Typeface u;
    public c.d.b.b.v.a v;
    public CharSequence w;
    public CharSequence x;
    public boolean y;
    public Bitmap z;

    public c(View view) {
        this.f10202a = view;
        TextPaint textPaint = new TextPaint(129);
        this.E = textPaint;
        this.F = new TextPaint(textPaint);
        this.f10206e = new Rect();
        this.f10205d = new Rect();
        this.f = new RectF();
    }

    public static int a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i2) * f) + (Color.alpha(i) * f2)), (int) ((Color.red(i2) * f) + (Color.red(i) * f2)), (int) ((Color.green(i2) * f) + (Color.green(i) * f2)), (int) ((Color.blue(i2) * f) + (Color.blue(i) * f2)));
    }

    public static float i(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        TimeInterpolator timeInterpolator2 = c.d.b.b.c.a.f9964a;
        return c.a.a.a.a.a(f2, f, f3, f);
    }

    public static boolean l(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }

    public float b() {
        if (this.w == null) {
            return 0.0f;
        }
        TextPaint textPaint = this.F;
        textPaint.setTextSize(this.j);
        textPaint.setTypeface(this.s);
        textPaint.setLetterSpacing(this.M);
        TextPaint textPaint2 = this.F;
        CharSequence charSequence = this.w;
        return textPaint2.measureText(charSequence, 0, charSequence.length());
    }

    public final boolean c(CharSequence charSequence) {
        View view = this.f10202a;
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        return ((b.i.h.d.c) (view.getLayoutDirection() == 1 ? b.i.h.d.f1489d : b.i.h.d.f1488c)).b(charSequence, 0, charSequence.length());
    }

    public final void d(float f) {
        TextPaint textPaint;
        int iG;
        TextPaint textPaint2;
        this.f.left = i(this.f10205d.left, this.f10206e.left, f, this.G);
        this.f.top = i(this.m, this.n, f, this.G);
        this.f.right = i(this.f10205d.right, this.f10206e.right, f, this.G);
        this.f.bottom = i(this.f10205d.bottom, this.f10206e.bottom, f, this.G);
        this.q = i(this.o, this.p, f, this.G);
        this.r = i(this.m, this.n, f, this.G);
        p(i(this.i, this.j, f, this.H));
        TimeInterpolator timeInterpolator = c.d.b.b.c.a.f9965b;
        this.O = 1.0f - i(0.0f, 1.0f, 1.0f - f, timeInterpolator);
        View view = this.f10202a;
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        view.postInvalidateOnAnimation();
        this.P = i(1.0f, 0.0f, f, timeInterpolator);
        this.f10202a.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.l;
        ColorStateList colorStateList2 = this.k;
        if (colorStateList != colorStateList2) {
            textPaint = this.E;
            iG = a(h(colorStateList2), g(), f);
        } else {
            textPaint = this.E;
            iG = g();
        }
        textPaint.setColor(iG);
        float fI = this.M;
        if (fI != 0.0f) {
            textPaint2 = this.E;
            fI = i(0.0f, fI, f, timeInterpolator);
        } else {
            textPaint2 = this.E;
        }
        textPaint2.setLetterSpacing(fI);
        this.E.setShadowLayer(i(0.0f, this.I, f, null), i(0.0f, this.J, f, null), i(0.0f, this.K, f, null), a(h(null), h(this.L), f));
        this.f10202a.postInvalidateOnAnimation();
    }

    public final void e(float f) {
        boolean z;
        float f2;
        StaticLayout staticLayoutBuild;
        if (this.w == null) {
            return;
        }
        float fWidth = this.f10206e.width();
        float fWidth2 = this.f10205d.width();
        if (Math.abs(f - this.j) < 0.001f) {
            f2 = this.j;
            this.A = 1.0f;
            Typeface typeface = this.u;
            Typeface typeface2 = this.s;
            if (typeface != typeface2) {
                this.u = typeface2;
                z = true;
            } else {
                z = false;
            }
        } else {
            float f3 = this.i;
            Typeface typeface3 = this.u;
            Typeface typeface4 = this.t;
            if (typeface3 != typeface4) {
                this.u = typeface4;
                z = true;
            } else {
                z = false;
            }
            if (Math.abs(f - f3) < 0.001f) {
                this.A = 1.0f;
            } else {
                this.A = f / this.i;
            }
            float f4 = this.j / this.i;
            fWidth = fWidth2 * f4 > fWidth ? Math.min(fWidth / f4, fWidth2) : fWidth2;
            f2 = f3;
        }
        if (fWidth > 0.0f) {
            z = this.B != f2 || this.D || z;
            this.B = f2;
            this.D = false;
        }
        if (this.x == null || z) {
            this.E.setTextSize(this.B);
            this.E.setTypeface(this.u);
            this.E.setLinearText(this.A != 1.0f);
            boolean zC = c(this.w);
            this.y = zC;
            try {
                CharSequence charSequence = this.w;
                TextPaint textPaint = this.E;
                int length = charSequence.length();
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                int iMax = Math.max(0, (int) fWidth);
                CharSequence charSequenceEllipsize = TextUtils.ellipsize(charSequence, textPaint, iMax, truncateAt);
                int iMin = Math.min(charSequenceEllipsize.length(), length);
                if (zC) {
                    alignment2 = Layout.Alignment.ALIGN_OPPOSITE;
                }
                StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
                builderObtain.setAlignment(alignment2);
                builderObtain.setIncludePad(false);
                builderObtain.setTextDirection(zC ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
                if (truncateAt != null) {
                    builderObtain.setEllipsize(truncateAt);
                }
                builderObtain.setMaxLines(1);
                staticLayoutBuild = builderObtain.build();
            } catch (i e2) {
                Log.e("CollapsingTextHelper", e2.getCause().getMessage(), e2);
                staticLayoutBuild = null;
            }
            Objects.requireNonNull(staticLayoutBuild);
            this.N = staticLayoutBuild;
            this.x = staticLayoutBuild.getText();
        }
    }

    public float f() {
        TextPaint textPaint = this.F;
        textPaint.setTextSize(this.j);
        textPaint.setTypeface(this.s);
        textPaint.setLetterSpacing(this.M);
        return -this.F.ascent();
    }

    public int g() {
        return h(this.l);
    }

    public final int h(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.C;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public void j() {
        this.f10203b = this.f10206e.width() > 0 && this.f10206e.height() > 0 && this.f10205d.width() > 0 && this.f10205d.height() > 0;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:49:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0103  */
    /* JADX WARN: Code duplicated, block: B:51:0x0109  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f  */
    /* JADX WARN: Code duplicated, block: B:56:0x011e  */
    public void k() {
        float fCenterX;
        StaticLayout staticLayout;
        float height;
        CharSequence charSequence;
        float fMeasureText;
        int i;
        float fDescent;
        int i2;
        float fCenterX2;
        float f;
        Bitmap bitmap;
        StaticLayout staticLayout2;
        if (this.f10202a.getHeight() <= 0 || this.f10202a.getWidth() <= 0) {
            return;
        }
        float f2 = this.B;
        e(this.j);
        CharSequence charSequence2 = this.x;
        if (charSequence2 != null && (staticLayout2 = this.N) != null) {
            this.R = TextUtils.ellipsize(charSequence2, this.E, staticLayout2.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence3 = this.R;
        float fMeasureText2 = charSequence3 != null ? this.E.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        int absoluteGravity = Gravity.getAbsoluteGravity(this.h, this.y ? 1 : 0);
        int i3 = absoluteGravity & 112;
        if (i3 != 48) {
            this.n = i3 != 80 ? this.f10206e.centerY() - ((this.E.descent() - this.E.ascent()) / 2.0f) : this.E.ascent() + this.f10206e.bottom;
        } else {
            this.n = this.f10206e.top;
        }
        int i4 = absoluteGravity & 8388615;
        if (i4 != 1) {
            if (i4 != 5) {
                this.p = this.f10206e.left;
            } else {
                fCenterX = this.f10206e.right;
            }
            e(this.i);
            staticLayout = this.N;
            if (staticLayout != null) {
                height = staticLayout.getHeight();
            } else {
                height = 0.0f;
            }
            charSequence = this.x;
            if (charSequence != null) {
                fMeasureText = this.E.measureText(charSequence, 0, charSequence.length());
            } else {
                fMeasureText = 0.0f;
            }
            StaticLayout staticLayout3 = this.N;
            this.Q = staticLayout3 != null ? staticLayout3.getLineLeft(0) : 0.0f;
            int absoluteGravity2 = Gravity.getAbsoluteGravity(this.g, this.y ? 1 : 0);
            i = absoluteGravity2 & 112;
            if (i != 48) {
                if (i != 80) {
                    this.m = this.f10205d.centerY() - (height / 2.0f);
                } else {
                    fDescent = this.E.descent() + (this.f10205d.bottom - height);
                }
                i2 = absoluteGravity2 & 8388615;
                if (i2 != 1) {
                    if (i2 != 5) {
                        f = this.f10205d.left;
                    } else {
                        fCenterX2 = this.f10205d.right;
                    }
                    this.o = f;
                    bitmap = this.z;
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.z = null;
                    }
                    p(f2);
                    d(this.f10204c);
                }
                fCenterX2 = this.f10205d.centerX();
                fMeasureText /= 2.0f;
                f = fCenterX2 - fMeasureText;
                this.o = f;
                bitmap = this.z;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.z = null;
                }
                p(f2);
                d(this.f10204c);
            }
            fDescent = this.f10205d.top;
            this.m = fDescent;
            i2 = absoluteGravity2 & 8388615;
            if (i2 != 1) {
                if (i2 != 5) {
                    f = this.f10205d.left;
                } else {
                    fCenterX2 = this.f10205d.right;
                }
                this.o = f;
                bitmap = this.z;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.z = null;
                }
                p(f2);
                d(this.f10204c);
            }
            fCenterX2 = this.f10205d.centerX();
            fMeasureText /= 2.0f;
            f = fCenterX2 - fMeasureText;
            this.o = f;
            bitmap = this.z;
            if (bitmap != null) {
                bitmap.recycle();
                this.z = null;
            }
            p(f2);
            d(this.f10204c);
        }
        fCenterX = this.f10206e.centerX();
        fMeasureText2 /= 2.0f;
        this.p = fCenterX - fMeasureText2;
        e(this.i);
        staticLayout = this.N;
        if (staticLayout != null) {
            height = staticLayout.getHeight();
        } else {
            height = 0.0f;
        }
        charSequence = this.x;
        if (charSequence != null) {
            fMeasureText = this.E.measureText(charSequence, 0, charSequence.length());
        } else {
            fMeasureText = 0.0f;
        }
        StaticLayout staticLayout4 = this.N;
        this.Q = staticLayout4 != null ? staticLayout4.getLineLeft(0) : 0.0f;
        int absoluteGravity3 = Gravity.getAbsoluteGravity(this.g, this.y ? 1 : 0);
        i = absoluteGravity3 & 112;
        if (i != 48) {
            if (i != 80) {
                this.m = this.f10205d.centerY() - (height / 2.0f);
            } else {
                fDescent = this.E.descent() + (this.f10205d.bottom - height);
            }
            i2 = absoluteGravity3 & 8388615;
            if (i2 != 1) {
                if (i2 != 5) {
                    f = this.f10205d.left;
                } else {
                    fCenterX2 = this.f10205d.right;
                }
                this.o = f;
                bitmap = this.z;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.z = null;
                }
                p(f2);
                d(this.f10204c);
            }
            fCenterX2 = this.f10205d.centerX();
            fMeasureText /= 2.0f;
            f = fCenterX2 - fMeasureText;
            this.o = f;
            bitmap = this.z;
            if (bitmap != null) {
                bitmap.recycle();
                this.z = null;
            }
            p(f2);
            d(this.f10204c);
        }
        fDescent = this.f10205d.top;
        this.m = fDescent;
        i2 = absoluteGravity3 & 8388615;
        if (i2 != 1) {
            if (i2 != 5) {
                f = this.f10205d.left;
            } else {
                fCenterX2 = this.f10205d.right;
            }
            this.o = f;
            bitmap = this.z;
            if (bitmap != null) {
                bitmap.recycle();
                this.z = null;
            }
            p(f2);
            d(this.f10204c);
        }
        fCenterX2 = this.f10205d.centerX();
        fMeasureText /= 2.0f;
        f = fCenterX2 - fMeasureText;
        this.o = f;
        bitmap = this.z;
        if (bitmap != null) {
            bitmap.recycle();
            this.z = null;
        }
        p(f2);
        d(this.f10204c);
    }

    public void m(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            k();
        }
    }

    public void n(int i) {
        if (this.h != i) {
            this.h = i;
            k();
        }
    }

    public void o(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        if (f != this.f10204c) {
            this.f10204c = f;
            d(f);
        }
    }

    public final void p(float f) {
        e(f);
        View view = this.f10202a;
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        view.postInvalidateOnAnimation();
    }

    public void q(Typeface typeface) {
        boolean z;
        c.d.b.b.v.a aVar = this.v;
        boolean z2 = true;
        if (aVar != null) {
            aVar.f10239c = true;
        }
        if (this.s != typeface) {
            this.s = typeface;
            z = true;
        } else {
            z = false;
        }
        if (this.t != typeface) {
            this.t = typeface;
        } else {
            z2 = false;
        }
        if (z || z2) {
            k();
        }
    }
}
