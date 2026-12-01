package c.d.b.b.y;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f10292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f10293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f10294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f10295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f10296e;

    @Deprecated
    public float f;
    public final List<e> g = new ArrayList();
    public final List<f> h = new ArrayList();

    public static class a extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f10297b;

        public a(c cVar) {
            this.f10297b = cVar;
        }

        @Override // c.d.b.b.y.m.f
        public void a(Matrix matrix, c.d.b.b.x.a aVar, int i, Canvas canvas) {
            c cVar = this.f10297b;
            float f = cVar.f;
            float f2 = cVar.g;
            c cVar2 = this.f10297b;
            RectF rectF = new RectF(cVar2.f10301b, cVar2.f10302c, cVar2.f10303d, cVar2.f10304e);
            int[] iArr = c.d.b.b.x.a.k;
            boolean z = f2 < 0.0f;
            Path path = aVar.g;
            if (z) {
                iArr[0] = 0;
                iArr[1] = aVar.f;
                iArr[2] = aVar.f10259e;
                iArr[3] = aVar.f10258d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f, f2);
                path.close();
                float f3 = -i;
                rectF.inset(f3, f3);
                iArr[0] = 0;
                iArr[1] = aVar.f10258d;
                iArr[2] = aVar.f10259e;
                iArr[3] = aVar.f;
            }
            float fWidth = rectF.width() / 2.0f;
            if (fWidth <= 0.0f) {
                return;
            }
            float f4 = 1.0f - (i / fWidth);
            float[] fArr = c.d.b.b.x.a.l;
            fArr[1] = f4;
            fArr[2] = ((1.0f - f4) / 2.0f) + f4;
            aVar.f10256b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix);
            if (!z) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawPath(path, aVar.h);
            }
            canvas.drawArc(rectF, f, f2, true, aVar.f10256b);
            canvas.restore();
        }
    }

    public static class b extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f10298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f10299c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f10300d;

        public b(d dVar, float f, float f2) {
            this.f10298b = dVar;
            this.f10299c = f;
            this.f10300d = f2;
        }

        @Override // c.d.b.b.y.m.f
        public void a(Matrix matrix, c.d.b.b.x.a aVar, int i, Canvas canvas) {
            d dVar = this.f10298b;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(dVar.f10306c - this.f10300d, dVar.f10305b - this.f10299c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f10299c, this.f10300d);
            matrix2.preRotate(b());
            Objects.requireNonNull(aVar);
            rectF.bottom += i;
            rectF.offset(0.0f, -i);
            int[] iArr = c.d.b.b.x.a.i;
            iArr[0] = aVar.f;
            iArr[1] = aVar.f10259e;
            iArr[2] = aVar.f10258d;
            Paint paint = aVar.f10257c;
            float f = rectF.left;
            paint.setShader(new LinearGradient(f, rectF.top, f, rectF.bottom, iArr, c.d.b.b.x.a.j, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, aVar.f10257c);
            canvas.restore();
        }

        public float b() {
            d dVar = this.f10298b;
            return (float) Math.toDegrees(Math.atan((dVar.f10306c - this.f10300d) / (dVar.f10305b - this.f10299c)));
        }
    }

    public static class c extends e {
        public static final RectF h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f10301b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f10302c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f10303d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f10304e;

        @Deprecated
        public float f;

        @Deprecated
        public float g;

        public c(float f, float f2, float f3, float f4) {
            this.f10301b = f;
            this.f10302c = f2;
            this.f10303d = f3;
            this.f10304e = f4;
        }

        @Override // c.d.b.b.y.m.e
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f10307a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = h;
            rectF.set(this.f10301b, this.f10302c, this.f10303d, this.f10304e);
            path.arcTo(rectF, this.f, this.g, false);
            path.transform(matrix);
        }
    }

    public static class d extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f10305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f10306c;

        @Override // c.d.b.b.y.m.e
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f10307a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f10305b, this.f10306c);
            path.transform(matrix);
        }
    }

    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f10307a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Matrix f10308a = new Matrix();

        public abstract void a(Matrix matrix, c.d.b.b.x.a aVar, int i, Canvas canvas);
    }

    public m() {
        e(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public void a(float f2, float f3, float f4, float f5, float f6, float f7) {
        c cVar = new c(f2, f3, f4, f5);
        cVar.f = f6;
        cVar.g = f7;
        this.g.add(cVar);
        a aVar = new a(cVar);
        float f8 = f6 + f7;
        boolean z = f7 < 0.0f;
        if (z) {
            f6 = (f6 + 180.0f) % 360.0f;
        }
        float f9 = z ? (180.0f + f8) % 360.0f : f8;
        b(f6);
        this.h.add(aVar);
        this.f10296e = f9;
        double d2 = f8;
        this.f10294c = (((f4 - f2) / 2.0f) * ((float) Math.cos(Math.toRadians(d2)))) + ((f2 + f4) * 0.5f);
        this.f10295d = (((f5 - f3) / 2.0f) * ((float) Math.sin(Math.toRadians(d2)))) + ((f3 + f5) * 0.5f);
    }

    public final void b(float f2) {
        float f3 = this.f10296e;
        if (f3 == f2) {
            return;
        }
        float f4 = ((f2 - f3) + 360.0f) % 360.0f;
        if (f4 > 180.0f) {
            return;
        }
        float f5 = this.f10294c;
        float f6 = this.f10295d;
        c cVar = new c(f5, f6, f5, f6);
        cVar.f = this.f10296e;
        cVar.g = f4;
        this.h.add(new a(cVar));
        this.f10296e = f2;
    }

    public void c(Matrix matrix, Path path) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            this.g.get(i).a(matrix, path);
        }
    }

    public void d(float f2, float f3) {
        d dVar = new d();
        dVar.f10305b = f2;
        dVar.f10306c = f3;
        this.g.add(dVar);
        b bVar = new b(dVar, this.f10294c, this.f10295d);
        float fB = bVar.b() + 270.0f;
        float fB2 = bVar.b() + 270.0f;
        b(fB);
        this.h.add(bVar);
        this.f10296e = fB2;
        this.f10294c = f2;
        this.f10295d = f3;
    }

    public void e(float f2, float f3, float f4, float f5) {
        this.f10292a = f2;
        this.f10293b = f3;
        this.f10294c = f2;
        this.f10295d = f3;
        this.f10296e = f4;
        this.f = (f4 + f5) % 360.0f;
        this.g.clear();
        this.h.clear();
    }
}
