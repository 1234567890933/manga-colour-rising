package b.x.a.a;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class f extends b.x.a.a.e {
    public static final PorterDuff.Mode k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f2218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuffColorFilter f2219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorFilter f2220e;
    public boolean f;
    public boolean g;
    public final float[] h;
    public final Matrix i;
    public final Rect j;

    public static class b extends AbstractC0052f {
        public b() {
        }

        public b(b bVar) {
            super(bVar);
        }

        @Override // b.x.a.a.f.AbstractC0052f
        public boolean c() {
            return true;
        }
    }

    public static class c extends AbstractC0052f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int[] f2221e;
        public b.i.c.b.b f;
        public float g;
        public b.i.c.b.b h;
        public float i;
        public float j;
        public float k;
        public float l;
        public float m;
        public Paint.Cap n;
        public Paint.Join o;
        public float p;

        public c() {
            this.g = 0.0f;
            this.i = 1.0f;
            this.j = 1.0f;
            this.k = 0.0f;
            this.l = 1.0f;
            this.m = 0.0f;
            this.n = Paint.Cap.BUTT;
            this.o = Paint.Join.MITER;
            this.p = 4.0f;
        }

        public c(c cVar) {
            super(cVar);
            this.g = 0.0f;
            this.i = 1.0f;
            this.j = 1.0f;
            this.k = 0.0f;
            this.l = 1.0f;
            this.m = 0.0f;
            this.n = Paint.Cap.BUTT;
            this.o = Paint.Join.MITER;
            this.p = 4.0f;
            this.f2221e = cVar.f2221e;
            this.f = cVar.f;
            this.g = cVar.g;
            this.i = cVar.i;
            this.h = cVar.h;
            this.f2229c = cVar.f2229c;
            this.j = cVar.j;
            this.k = cVar.k;
            this.l = cVar.l;
            this.m = cVar.m;
            this.n = cVar.n;
            this.o = cVar.o;
            this.p = cVar.p;
        }

        @Override // b.x.a.a.f.e
        public boolean a() {
            return this.h.c() || this.f.c();
        }

        @Override // b.x.a.a.f.e
        public boolean b(int[] iArr) {
            return this.f.d(iArr) | this.h.d(iArr);
        }

        public float getFillAlpha() {
            return this.j;
        }

        public int getFillColor() {
            return this.h.f1383c;
        }

        public float getStrokeAlpha() {
            return this.i;
        }

        public int getStrokeColor() {
            return this.f.f1383c;
        }

        public float getStrokeWidth() {
            return this.g;
        }

        public float getTrimPathEnd() {
            return this.l;
        }

        public float getTrimPathOffset() {
            return this.m;
        }

        public float getTrimPathStart() {
            return this.k;
        }

        public void setFillAlpha(float f) {
            this.j = f;
        }

        public void setFillColor(int i) {
            this.h.f1383c = i;
        }

        public void setStrokeAlpha(float f) {
            this.i = f;
        }

        public void setStrokeColor(int i) {
            this.f.f1383c = i;
        }

        public void setStrokeWidth(float f) {
            this.g = f;
        }

        public void setTrimPathEnd(float f) {
            this.l = f;
        }

        public void setTrimPathOffset(float f) {
            this.m = f;
        }

        public void setTrimPathStart(float f) {
            this.k = f;
        }
    }

    public static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f2222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<e> f2223b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2224c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f2225d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f2226e;
        public float f;
        public float g;
        public float h;
        public float i;
        public final Matrix j;
        public int k;
        public int[] l;
        public String m;

        public d() {
            super(null);
            this.f2222a = new Matrix();
            this.f2223b = new ArrayList<>();
            this.f2224c = 0.0f;
            this.f2225d = 0.0f;
            this.f2226e = 0.0f;
            this.f = 1.0f;
            this.g = 1.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            this.j = new Matrix();
            this.m = null;
        }

        public d(d dVar, b.f.a<String, Object> aVar) {
            AbstractC0052f bVar;
            super(null);
            this.f2222a = new Matrix();
            this.f2223b = new ArrayList<>();
            this.f2224c = 0.0f;
            this.f2225d = 0.0f;
            this.f2226e = 0.0f;
            this.f = 1.0f;
            this.g = 1.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            Matrix matrix = new Matrix();
            this.j = matrix;
            this.m = null;
            this.f2224c = dVar.f2224c;
            this.f2225d = dVar.f2225d;
            this.f2226e = dVar.f2226e;
            this.f = dVar.f;
            this.g = dVar.g;
            this.h = dVar.h;
            this.i = dVar.i;
            this.l = dVar.l;
            String str = dVar.m;
            this.m = str;
            this.k = dVar.k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.j);
            ArrayList<e> arrayList = dVar.f2223b;
            for (int i = 0; i < arrayList.size(); i++) {
                e eVar = arrayList.get(i);
                if (eVar instanceof d) {
                    this.f2223b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        bVar = new c((c) eVar);
                    } else {
                        if (!(eVar instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) eVar);
                    }
                    this.f2223b.add(bVar);
                    String str2 = bVar.f2228b;
                    if (str2 != null) {
                        aVar.put(str2, bVar);
                    }
                }
            }
        }

        @Override // b.x.a.a.f.e
        public boolean a() {
            for (int i = 0; i < this.f2223b.size(); i++) {
                if (this.f2223b.get(i).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // b.x.a.a.f.e
        public boolean b(int[] iArr) {
            boolean zB = false;
            for (int i = 0; i < this.f2223b.size(); i++) {
                zB |= this.f2223b.get(i).b(iArr);
            }
            return zB;
        }

        public final void c() {
            this.j.reset();
            this.j.postTranslate(-this.f2225d, -this.f2226e);
            this.j.postScale(this.f, this.g);
            this.j.postRotate(this.f2224c, 0.0f, 0.0f);
            this.j.postTranslate(this.h + this.f2225d, this.i + this.f2226e);
        }

        public String getGroupName() {
            return this.m;
        }

        public Matrix getLocalMatrix() {
            return this.j;
        }

        public float getPivotX() {
            return this.f2225d;
        }

        public float getPivotY() {
            return this.f2226e;
        }

        public float getRotation() {
            return this.f2224c;
        }

        public float getScaleX() {
            return this.f;
        }

        public float getScaleY() {
            return this.g;
        }

        public float getTranslateX() {
            return this.h;
        }

        public float getTranslateY() {
            return this.i;
        }

        public void setPivotX(float f) {
            if (f != this.f2225d) {
                this.f2225d = f;
                c();
            }
        }

        public void setPivotY(float f) {
            if (f != this.f2226e) {
                this.f2226e = f;
                c();
            }
        }

        public void setRotation(float f) {
            if (f != this.f2224c) {
                this.f2224c = f;
                c();
            }
        }

        public void setScaleX(float f) {
            if (f != this.f) {
                this.f = f;
                c();
            }
        }

        public void setScaleY(float f) {
            if (f != this.g) {
                this.g = f;
                c();
            }
        }

        public void setTranslateX(float f) {
            if (f != this.h) {
                this.h = f;
                c();
            }
        }

        public void setTranslateY(float f) {
            if (f != this.i) {
                this.i = f;
                c();
            }
        }
    }

    public static abstract class e {
        public e() {
        }

        public e(a aVar) {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b.x.a.a.f$f, reason: collision with other inner class name */
    public static abstract class AbstractC0052f extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b.i.d.c[] f2227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f2228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2229c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2230d;

        public AbstractC0052f() {
            super(null);
            this.f2227a = null;
            this.f2229c = 0;
        }

        public AbstractC0052f(AbstractC0052f abstractC0052f) {
            super(null);
            this.f2227a = null;
            this.f2229c = 0;
            this.f2228b = abstractC0052f.f2228b;
            this.f2230d = abstractC0052f.f2230d;
            this.f2227a = b.i.b.e.q(abstractC0052f.f2227a);
        }

        public boolean c() {
            return false;
        }

        public b.i.d.c[] getPathData() {
            return this.f2227a;
        }

        public String getPathName() {
            return this.f2228b;
        }

        public void setPathData(b.i.d.c[] cVarArr) {
            if (!b.i.b.e.d(this.f2227a, cVarArr)) {
                this.f2227a = b.i.b.e.q(cVarArr);
                return;
            }
            b.i.d.c[] cVarArr2 = this.f2227a;
            for (int i = 0; i < cVarArr.length; i++) {
                cVarArr2[i].f1411a = cVarArr[i].f1411a;
                for (int i2 = 0; i2 < cVarArr[i].f1412b.length; i2++) {
                    cVarArr2[i].f1412b[i2] = cVarArr[i].f1412b[i2];
                }
            }
        }
    }

    public static class g {
        public static final Matrix q = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Path f2231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f2232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Matrix f2233c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Paint f2234d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Paint f2235e;
        public PathMeasure f;
        public int g;
        public final d h;
        public float i;
        public float j;
        public float k;
        public float l;
        public int m;
        public String n;
        public Boolean o;
        public final b.f.a<String, Object> p;

        public g() {
            this.f2233c = new Matrix();
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 255;
            this.n = null;
            this.o = null;
            this.p = new b.f.a<>();
            this.h = new d();
            this.f2231a = new Path();
            this.f2232b = new Path();
        }

        public g(g gVar) {
            this.f2233c = new Matrix();
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 255;
            this.n = null;
            this.o = null;
            b.f.a<String, Object> aVar = new b.f.a<>();
            this.p = aVar;
            this.h = new d(gVar.h, aVar);
            this.f2231a = new Path(gVar.f2231a);
            this.f2232b = new Path(gVar.f2232b);
            this.i = gVar.i;
            this.j = gVar.j;
            this.k = gVar.k;
            this.l = gVar.l;
            this.g = gVar.g;
            this.m = gVar.m;
            this.n = gVar.n;
            String str = gVar.n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.o = gVar.o;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r11v18 */
        public final void a(d dVar, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            g gVar;
            g gVar2 = this;
            dVar.f2222a.set(matrix);
            dVar.f2222a.preConcat(dVar.j);
            canvas.save();
            ?? r11 = 0;
            int i3 = 0;
            while (i3 < dVar.f2223b.size()) {
                e eVar = dVar.f2223b.get(i3);
                if (eVar instanceof d) {
                    a((d) eVar, dVar.f2222a, canvas, i, i2, colorFilter);
                } else {
                    if (eVar instanceof AbstractC0052f) {
                        AbstractC0052f abstractC0052f = (AbstractC0052f) eVar;
                        float f = i / gVar2.k;
                        float f2 = i2 / gVar2.l;
                        float fMin = Math.min(f, f2);
                        Matrix matrix2 = dVar.f2222a;
                        gVar2.f2233c.set(matrix2);
                        gVar2.f2233c.postScale(f, f2);
                        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                        matrix2.mapVectors(fArr);
                        float fHypot = (float) Math.hypot(fArr[r11], fArr[1]);
                        float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                        float f3 = (fArr[r11] * fArr[3]) - (fArr[1] * fArr[2]);
                        float fMax = Math.max(fHypot, fHypot2);
                        float fAbs = fMax > 0.0f ? Math.abs(f3) / fMax : 0.0f;
                        if (fAbs == 0.0f) {
                            gVar = this;
                        } else {
                            gVar = this;
                            Path path = gVar.f2231a;
                            Objects.requireNonNull(abstractC0052f);
                            path.reset();
                            b.i.d.c[] cVarArr = abstractC0052f.f2227a;
                            if (cVarArr != null) {
                                b.i.d.c.b(cVarArr, path);
                            }
                            Path path2 = gVar.f2231a;
                            gVar.f2232b.reset();
                            if (abstractC0052f.c()) {
                                gVar.f2232b.setFillType(abstractC0052f.f2229c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                gVar.f2232b.addPath(path2, gVar.f2233c);
                                canvas.clipPath(gVar.f2232b);
                            } else {
                                c cVar = (c) abstractC0052f;
                                float f4 = cVar.k;
                                if (f4 != 0.0f || cVar.l != 1.0f) {
                                    float f5 = cVar.m;
                                    float f6 = (f4 + f5) % 1.0f;
                                    float f7 = (cVar.l + f5) % 1.0f;
                                    if (gVar.f == null) {
                                        gVar.f = new PathMeasure();
                                    }
                                    gVar.f.setPath(gVar.f2231a, r11);
                                    float length = gVar.f.getLength();
                                    float f8 = f6 * length;
                                    float f9 = f7 * length;
                                    path2.reset();
                                    if (f8 > f9) {
                                        gVar.f.getSegment(f8, length, path2, true);
                                        gVar.f.getSegment(0.0f, f9, path2, true);
                                    } else {
                                        gVar.f.getSegment(f8, f9, path2, true);
                                    }
                                    path2.rLineTo(0.0f, 0.0f);
                                }
                                gVar.f2232b.addPath(path2, gVar.f2233c);
                                b.i.c.b.b bVar = cVar.h;
                                if (bVar.b() || bVar.f1383c != 0) {
                                    b.i.c.b.b bVar2 = cVar.h;
                                    if (gVar.f2235e == null) {
                                        Paint paint = new Paint(1);
                                        gVar.f2235e = paint;
                                        paint.setStyle(Paint.Style.FILL);
                                    }
                                    Paint paint2 = gVar.f2235e;
                                    if (bVar2.b()) {
                                        Shader shader = bVar2.f1381a;
                                        shader.setLocalMatrix(gVar.f2233c);
                                        paint2.setShader(shader);
                                        paint2.setAlpha(Math.round(cVar.j * 255.0f));
                                    } else {
                                        paint2.setShader(null);
                                        paint2.setAlpha(255);
                                        int i4 = bVar2.f1383c;
                                        float f10 = cVar.j;
                                        PorterDuff.Mode mode = f.k;
                                        paint2.setColor((i4 & 16777215) | (((int) (Color.alpha(i4) * f10)) << 24));
                                    }
                                    paint2.setColorFilter(colorFilter);
                                    gVar.f2232b.setFillType(cVar.f2229c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                    canvas.drawPath(gVar.f2232b, paint2);
                                }
                                b.i.c.b.b bVar3 = cVar.f;
                                if (bVar3.b() || bVar3.f1383c != 0) {
                                    b.i.c.b.b bVar4 = cVar.f;
                                    if (gVar.f2234d == null) {
                                        Paint paint3 = new Paint(1);
                                        gVar.f2234d = paint3;
                                        paint3.setStyle(Paint.Style.STROKE);
                                    }
                                    Paint paint4 = gVar.f2234d;
                                    Paint.Join join = cVar.o;
                                    if (join != null) {
                                        paint4.setStrokeJoin(join);
                                    }
                                    Paint.Cap cap = cVar.n;
                                    if (cap != null) {
                                        paint4.setStrokeCap(cap);
                                    }
                                    paint4.setStrokeMiter(cVar.p);
                                    if (bVar4.b()) {
                                        Shader shader2 = bVar4.f1381a;
                                        shader2.setLocalMatrix(gVar.f2233c);
                                        paint4.setShader(shader2);
                                        paint4.setAlpha(Math.round(cVar.i * 255.0f));
                                    } else {
                                        paint4.setShader(null);
                                        paint4.setAlpha(255);
                                        int i5 = bVar4.f1383c;
                                        float f11 = cVar.i;
                                        PorterDuff.Mode mode2 = f.k;
                                        paint4.setColor((i5 & 16777215) | (((int) (Color.alpha(i5) * f11)) << 24));
                                    }
                                    paint4.setColorFilter(colorFilter);
                                    paint4.setStrokeWidth(cVar.g * fAbs * fMin);
                                    canvas.drawPath(gVar.f2232b, paint4);
                                }
                            }
                        }
                    }
                    i3++;
                    gVar2 = gVar;
                    r11 = 0;
                }
                gVar = gVar2;
                i3++;
                gVar2 = gVar;
                r11 = 0;
            }
            canvas.restore();
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.m;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public void setRootAlpha(int i) {
            this.m = i;
        }
    }

    public static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g f2237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorStateList f2238c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public PorterDuff.Mode f2239d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f2240e;
        public Bitmap f;
        public ColorStateList g;
        public PorterDuff.Mode h;
        public int i;
        public boolean j;
        public boolean k;
        public Paint l;

        public h() {
            this.f2238c = null;
            this.f2239d = f.k;
            this.f2237b = new g();
        }

        public h(h hVar) {
            this.f2238c = null;
            this.f2239d = f.k;
            if (hVar != null) {
                this.f2236a = hVar.f2236a;
                g gVar = new g(hVar.f2237b);
                this.f2237b = gVar;
                if (hVar.f2237b.f2235e != null) {
                    gVar.f2235e = new Paint(hVar.f2237b.f2235e);
                }
                if (hVar.f2237b.f2234d != null) {
                    this.f2237b.f2234d = new Paint(hVar.f2237b.f2234d);
                }
                this.f2238c = hVar.f2238c;
                this.f2239d = hVar.f2239d;
                this.f2240e = hVar.f2240e;
            }
        }

        public boolean a() {
            g gVar = this.f2237b;
            if (gVar.o == null) {
                gVar.o = Boolean.valueOf(gVar.h.a());
            }
            return gVar.o.booleanValue();
        }

        public void b(int i, int i2) {
            this.f.eraseColor(0);
            Canvas canvas = new Canvas(this.f);
            g gVar = this.f2237b;
            gVar.a(gVar.h, g.q, canvas, i, i2, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f2236a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new f(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new f(this);
        }
    }

    public static class i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f2241a;

        public i(Drawable.ConstantState constantState) {
            this.f2241a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f2241a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f2241a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            f fVar = new f();
            fVar.f2217b = (VectorDrawable) this.f2241a.newDrawable();
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            f fVar = new f();
            fVar.f2217b = (VectorDrawable) this.f2241a.newDrawable(resources);
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            f fVar = new f();
            fVar.f2217b = (VectorDrawable) this.f2241a.newDrawable(resources, theme);
            return fVar;
        }
    }

    public f() {
        this.g = true;
        this.h = new float[9];
        this.i = new Matrix();
        this.j = new Rect();
        this.f2218c = new h();
    }

    public f(h hVar) {
        this.g = true;
        this.h = new float[9];
        this.i = new Matrix();
        this.j = new Rect();
        this.f2218c = hVar;
        this.f2219d = b(hVar.f2238c, hVar.f2239d);
    }

    public static f a(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        f fVar = new f();
        fVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return fVar;
    }

    public PorterDuffColorFilter b(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f2217b;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d1  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.j);
        if (this.j.width() <= 0 || this.j.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f2220e;
        if (colorFilter == null) {
            colorFilter = this.f2219d;
        }
        canvas.getMatrix(this.i);
        this.i.getValues(this.h);
        float fAbs = Math.abs(this.h[0]);
        float fAbs2 = Math.abs(this.h[4]);
        float fAbs3 = Math.abs(this.h[1]);
        float fAbs4 = Math.abs(this.h[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.j.width() * fAbs);
        int iHeight = (int) (this.j.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.j;
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(this.j.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.j.offsetTo(0, 0);
        h hVar = this.f2218c;
        Bitmap bitmap = hVar.f;
        if (bitmap == null) {
            hVar.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            hVar.k = true;
        } else {
            if (!(iMin == bitmap.getWidth() && iMin2 == hVar.f.getHeight())) {
                hVar.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
                hVar.k = true;
            }
        }
        if (this.g) {
            h hVar2 = this.f2218c;
            if (!(!hVar2.k && hVar2.g == hVar2.f2238c && hVar2.h == hVar2.f2239d && hVar2.j == hVar2.f2240e && hVar2.i == hVar2.f2237b.getRootAlpha())) {
                this.f2218c.b(iMin, iMin2);
                h hVar3 = this.f2218c;
                hVar3.g = hVar3.f2238c;
                hVar3.h = hVar3.f2239d;
                hVar3.i = hVar3.f2237b.getRootAlpha();
                hVar3.j = hVar3.f2240e;
                hVar3.k = false;
            }
        } else {
            this.f2218c.b(iMin, iMin2);
        }
        h hVar4 = this.f2218c;
        Rect rect2 = this.j;
        if ((hVar4.f2237b.getRootAlpha() < 255) || colorFilter != null) {
            if (hVar4.l == null) {
                Paint paint2 = new Paint();
                hVar4.l = paint2;
                paint2.setFilterBitmap(true);
            }
            hVar4.l.setAlpha(hVar4.f2237b.getRootAlpha());
            hVar4.l.setColorFilter(colorFilter);
            paint = hVar4.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(hVar4.f, (Rect) null, rect2, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.getAlpha() : this.f2218c.f2237b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f2218c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.getColorFilter() : this.f2220e;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f2217b != null && Build.VERSION.SDK_INT >= 24) {
            return new i(this.f2217b.getConstantState());
        }
        this.f2218c.f2236a = getChangingConfigurations();
        return this.f2218c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f2218c.f2237b.j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f2218c.f2237b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        ColorStateList colorStateListA;
        g gVar;
        boolean z;
        int i2;
        char c2;
        char c3;
        int i3;
        boolean z2;
        c cVar;
        char c4;
        int i4;
        char c5;
        int i5;
        TypedArray typedArray;
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f2218c;
        hVar.f2237b = new g();
        TypedArray typedArrayG = b.i.b.e.G(resources, theme, attributeSet, b.x.a.a.a.f2200a);
        h hVar2 = this.f2218c;
        g gVar2 = hVar2.f2237b;
        int i6 = !b.i.b.e.z(xmlPullParser, "tintMode") ? -1 : typedArrayG.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        char c6 = 5;
        int i7 = 3;
        if (i6 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i6 != 5) {
            if (i6 != 9) {
                switch (i6) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        hVar2.f2239d = mode;
        int i8 = 1;
        boolean z3 = false;
        if (b.i.b.e.z(xmlPullParser, "tint")) {
            TypedValue typedValue = new TypedValue();
            typedArrayG.getValue(1, typedValue);
            int i9 = typedValue.type;
            if (i9 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i9 < 28 || i9 > 31) {
                Resources resources2 = typedArrayG.getResources();
                int resourceId = typedArrayG.getResourceId(1, 0);
                ThreadLocal<TypedValue> threadLocal = b.i.c.b.a.f1380a;
                try {
                    colorStateListA = b.i.c.b.a.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e2) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e2);
                    colorStateListA = null;
                }
            } else {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            }
        } else {
            colorStateListA = null;
        }
        if (colorStateListA != null) {
            hVar2.f2238c = colorStateListA;
        }
        boolean z4 = hVar2.f2240e;
        if (b.i.b.e.z(xmlPullParser, "autoMirrored")) {
            z4 = typedArrayG.getBoolean(5, z4);
        }
        hVar2.f2240e = z4;
        float f = gVar2.k;
        if (b.i.b.e.z(xmlPullParser, "viewportWidth")) {
            f = typedArrayG.getFloat(7, f);
        }
        gVar2.k = f;
        float f2 = gVar2.l;
        if (b.i.b.e.z(xmlPullParser, "viewportHeight")) {
            f2 = typedArrayG.getFloat(8, f2);
        }
        gVar2.l = f2;
        if (gVar2.k <= 0.0f) {
            throw new XmlPullParserException(typedArrayG.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayG.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar2.i = typedArrayG.getDimension(3, gVar2.i);
        float dimension = typedArrayG.getDimension(2, gVar2.j);
        gVar2.j = dimension;
        if (gVar2.i <= 0.0f) {
            throw new XmlPullParserException(typedArrayG.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayG.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = gVar2.getAlpha();
        if (b.i.b.e.z(xmlPullParser, "alpha")) {
            alpha = typedArrayG.getFloat(4, alpha);
        }
        gVar2.setAlpha(alpha);
        String string = typedArrayG.getString(0);
        if (string != null) {
            gVar2.n = string;
            gVar2.p.put(string, gVar2);
        }
        typedArrayG.recycle();
        hVar.f2236a = getChangingConfigurations();
        hVar.k = true;
        h hVar3 = this.f2218c;
        g gVar3 = hVar3.f2237b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar3.h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z5 = true;
        while (eventType != i8 && (xmlPullParser.getDepth() >= depth || eventType != i7)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar2 = new c();
                    TypedArray typedArrayG2 = b.i.b.e.G(resources, theme, attributeSet, b.x.a.a.a.f2202c);
                    cVar2.f2221e = null;
                    if (b.i.b.e.z(xmlPullParser, "pathData")) {
                        String string2 = typedArrayG2.getString(0);
                        if (string2 != null) {
                            cVar2.f2228b = string2;
                        }
                        String string3 = typedArrayG2.getString(2);
                        if (string3 != null) {
                            cVar2.f2227a = b.i.b.e.o(string3);
                        }
                        cVar = cVar2;
                        cVar.h = b.i.b.e.s(typedArrayG2, xmlPullParser, theme, "fillColor", 1, 0);
                        float f3 = cVar.j;
                        if (b.i.b.e.z(xmlPullParser, "fillAlpha")) {
                            f3 = typedArrayG2.getFloat(12, f3);
                        }
                        cVar.j = f3;
                        if (b.i.b.e.z(xmlPullParser, "strokeLineCap")) {
                            c4 = '\b';
                            i4 = typedArrayG2.getInt(8, -1);
                        } else {
                            i4 = -1;
                            c4 = '\b';
                        }
                        Paint.Cap cap = cVar.n;
                        if (i4 == 0) {
                            cap = Paint.Cap.BUTT;
                        } else if (i4 == 1) {
                            cap = Paint.Cap.ROUND;
                        } else if (i4 == 2) {
                            cap = Paint.Cap.SQUARE;
                        }
                        cVar.n = cap;
                        if (b.i.b.e.z(xmlPullParser, "strokeLineJoin")) {
                            c5 = '\t';
                            i5 = typedArrayG2.getInt(9, -1);
                        } else {
                            i5 = -1;
                            c5 = '\t';
                        }
                        Paint.Join join = cVar.o;
                        if (i5 == 0) {
                            join = Paint.Join.MITER;
                        } else if (i5 == 1) {
                            join = Paint.Join.ROUND;
                        } else if (i5 == 2) {
                            join = Paint.Join.BEVEL;
                        }
                        cVar.o = join;
                        float f4 = cVar.p;
                        if (b.i.b.e.z(xmlPullParser, "strokeMiterLimit")) {
                            f4 = typedArrayG2.getFloat(10, f4);
                        }
                        cVar.p = f4;
                        c2 = c4;
                        typedArray = typedArrayG2;
                        cVar.f = b.i.b.e.s(typedArrayG2, xmlPullParser, theme, "strokeColor", 3, 0);
                        float f5 = cVar.i;
                        if (b.i.b.e.z(xmlPullParser, "strokeAlpha")) {
                            f5 = typedArray.getFloat(11, f5);
                        }
                        cVar.i = f5;
                        float f6 = cVar.g;
                        if (b.i.b.e.z(xmlPullParser, "strokeWidth")) {
                            f6 = typedArray.getFloat(4, f6);
                        }
                        cVar.g = f6;
                        float f7 = cVar.l;
                        if (b.i.b.e.z(xmlPullParser, "trimPathEnd")) {
                            f7 = typedArray.getFloat(6, f7);
                        }
                        cVar.l = f7;
                        float f8 = cVar.m;
                        if (b.i.b.e.z(xmlPullParser, "trimPathOffset")) {
                            f8 = typedArray.getFloat(7, f8);
                        }
                        cVar.m = f8;
                        float f9 = cVar.k;
                        if (b.i.b.e.z(xmlPullParser, "trimPathStart")) {
                            f9 = typedArray.getFloat(5, f9);
                        }
                        cVar.k = f9;
                        int i10 = cVar.f2229c;
                        if (b.i.b.e.z(xmlPullParser, "fillType")) {
                            i10 = typedArray.getInt(13, i10);
                        }
                        cVar.f2229c = i10;
                    } else {
                        typedArray = typedArrayG2;
                        cVar = cVar2;
                        c2 = '\b';
                    }
                    typedArray.recycle();
                    dVar.f2223b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar = gVar3;
                        gVar.p.put(cVar.getPathName(), cVar);
                    } else {
                        gVar = gVar3;
                    }
                    hVar3.f2236a |= cVar.f2230d;
                    arrayDeque = arrayDeque;
                    z2 = false;
                    c3 = 5;
                    i3 = 1;
                    z5 = false;
                } else {
                    ArrayDeque arrayDeque2 = arrayDeque;
                    gVar = gVar3;
                    depth = depth;
                    c2 = '\b';
                    if ("clip-path".equals(name)) {
                        b bVar = new b();
                        if (b.i.b.e.z(xmlPullParser, "pathData")) {
                            TypedArray typedArrayG3 = b.i.b.e.G(resources, theme, attributeSet, b.x.a.a.a.f2203d);
                            String string4 = typedArrayG3.getString(0);
                            if (string4 != null) {
                                bVar.f2228b = string4;
                            }
                            String string5 = typedArrayG3.getString(1);
                            if (string5 != null) {
                                bVar.f2227a = b.i.b.e.o(string5);
                            }
                            bVar.f2229c = !b.i.b.e.z(xmlPullParser, "fillType") ? 0 : typedArrayG3.getInt(2, 0);
                            typedArrayG3.recycle();
                        }
                        dVar.f2223b.add(bVar);
                        if (bVar.getPathName() != null) {
                            gVar.p.put(bVar.getPathName(), bVar);
                        }
                        hVar3.f2236a = bVar.f2230d | hVar3.f2236a;
                    } else if ("group".equals(name)) {
                        d dVar2 = new d();
                        TypedArray typedArrayG4 = b.i.b.e.G(resources, theme, attributeSet, b.x.a.a.a.f2201b);
                        dVar2.l = null;
                        float f10 = dVar2.f2224c;
                        if (b.i.b.e.z(xmlPullParser, "rotation")) {
                            c3 = 5;
                            f10 = typedArrayG4.getFloat(5, f10);
                        } else {
                            c3 = 5;
                        }
                        dVar2.f2224c = f10;
                        i3 = 1;
                        dVar2.f2225d = typedArrayG4.getFloat(1, dVar2.f2225d);
                        dVar2.f2226e = typedArrayG4.getFloat(2, dVar2.f2226e);
                        float f11 = dVar2.f;
                        if (b.i.b.e.z(xmlPullParser, "scaleX")) {
                            f11 = typedArrayG4.getFloat(3, f11);
                        }
                        dVar2.f = f11;
                        float f12 = dVar2.g;
                        if (b.i.b.e.z(xmlPullParser, "scaleY")) {
                            f12 = typedArrayG4.getFloat(4, f12);
                        }
                        dVar2.g = f12;
                        float f13 = dVar2.h;
                        if (b.i.b.e.z(xmlPullParser, "translateX")) {
                            f13 = typedArrayG4.getFloat(6, f13);
                        }
                        dVar2.h = f13;
                        float f14 = dVar2.i;
                        if (b.i.b.e.z(xmlPullParser, "translateY")) {
                            f14 = typedArrayG4.getFloat(7, f14);
                        }
                        dVar2.i = f14;
                        z2 = false;
                        String string6 = typedArrayG4.getString(0);
                        if (string6 != null) {
                            dVar2.m = string6;
                        }
                        dVar2.c();
                        typedArrayG4.recycle();
                        dVar.f2223b.add(dVar2);
                        arrayDeque = arrayDeque2;
                        arrayDeque.push(dVar2);
                        if (dVar2.getGroupName() != null) {
                            gVar.p.put(dVar2.getGroupName(), dVar2);
                        }
                        hVar3.f2236a = dVar2.k | hVar3.f2236a;
                    }
                    arrayDeque = arrayDeque2;
                    z2 = false;
                    c3 = 5;
                    i3 = 1;
                }
                z = z2;
                i2 = 3;
            } else {
                gVar = gVar3;
                depth = depth;
                z = z3;
                i2 = 3;
                c2 = '\b';
                c3 = c6;
                i3 = i8;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i8 = i3;
            z3 = z;
            depth = depth;
            c6 = c3;
            i7 = i2;
            gVar3 = gVar;
        }
        if (z5) {
            throw new XmlPullParserException("no path defined");
        }
        this.f2219d = b(hVar.f2238c, hVar.f2239d);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.isAutoMirrored() : this.f2218c.f2240e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        h hVar;
        ColorStateList colorStateList;
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return super.isStateful() || ((hVar = this.f2218c) != null && (hVar.a() || ((colorStateList = this.f2218c.f2238c) != null && colorStateList.isStateful())));
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f && super.mutate() == this) {
            this.f2218c = new h(this.f2218c);
            this.f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z = false;
        h hVar = this.f2218c;
        ColorStateList colorStateList = hVar.f2238c;
        if (colorStateList != null && (mode = hVar.f2239d) != null) {
            this.f2219d = b(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        if (hVar.a()) {
            boolean zB = hVar.f2237b.h.b(iArr);
            hVar.k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.setAlpha(i2);
        } else if (this.f2218c.f2237b.getRootAlpha() != i2) {
            this.f2218c.f2237b.setRootAlpha(i2);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.f2218c.f2240e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f2220e = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i2) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            b.i.b.e.M(drawable, i2);
        } else {
            setTintList(ColorStateList.valueOf(i2));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            b.i.b.e.N(drawable, colorStateList);
            return;
        }
        h hVar = this.f2218c;
        if (hVar.f2238c != colorStateList) {
            hVar.f2238c = colorStateList;
            this.f2219d = b(colorStateList, hVar.f2239d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            b.i.b.e.O(drawable, mode);
            return;
        }
        h hVar = this.f2218c;
        if (hVar.f2239d != mode) {
            hVar.f2239d = mode;
            this.f2219d = b(hVar.f2238c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f2217b;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f2217b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
