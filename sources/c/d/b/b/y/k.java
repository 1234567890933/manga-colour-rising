package c.d.b.b.y;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m[] f10284a = new m[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix[] f10285b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix[] f10286c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f10287d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f10288e = new Path();
    public final Path f = new Path();
    public final m g = new m();
    public final float[] h = new float[2];
    public final float[] i = new float[2];
    public final Path j = new Path();
    public final Path k = new Path();
    public boolean l = true;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f10289a = new k();
    }

    public interface b {
    }

    public k() {
        for (int i = 0; i < 4; i++) {
            this.f10284a[i] = new m();
            this.f10285b[i] = new Matrix();
            this.f10286c[i] = new Matrix();
        }
    }

    public void a(j jVar, float f, RectF rectF, b bVar, Path path) {
        float fCenterX;
        float f2;
        char c2;
        f fVar;
        m mVar;
        Matrix matrix;
        Path path2;
        c cVar;
        d dVar;
        float f3;
        float f4;
        path.rewind();
        this.f10288e.rewind();
        this.f.rewind();
        this.f.addRect(rectF, Path.Direction.CW);
        int i = 0;
        while (i < 4) {
            if (i == 1) {
                cVar = jVar.g;
            } else if (i != 2) {
                cVar = i != 3 ? jVar.f : jVar.f10278e;
            } else {
                cVar = jVar.h;
            }
            if (i == 1) {
                dVar = jVar.f10276c;
            } else if (i != 2) {
                dVar = i != 3 ? jVar.f10275b : jVar.f10274a;
            } else {
                dVar = jVar.f10277d;
            }
            m mVar2 = this.f10284a[i];
            Objects.requireNonNull(dVar);
            dVar.a(mVar2, 90.0f, f, cVar.a(rectF));
            int i2 = i + 1;
            float f5 = i2 * 90;
            this.f10285b[i].reset();
            PointF pointF = this.f10287d;
            if (i != 1) {
                if (i != 2) {
                    f3 = i != 3 ? rectF.right : rectF.left;
                    f4 = rectF.top;
                } else {
                    f3 = rectF.left;
                }
                pointF.set(f3, f4);
                Matrix matrix2 = this.f10285b[i];
                PointF pointF2 = this.f10287d;
                matrix2.setTranslate(pointF2.x, pointF2.y);
                this.f10285b[i].preRotate(f5);
                float[] fArr = this.h;
                m[] mVarArr = this.f10284a;
                fArr[0] = mVarArr[i].f10294c;
                fArr[1] = mVarArr[i].f10295d;
                this.f10285b[i].mapPoints(fArr);
                this.f10286c[i].reset();
                Matrix matrix3 = this.f10286c[i];
                float[] fArr2 = this.h;
                matrix3.setTranslate(fArr2[0], fArr2[1]);
                this.f10286c[i].preRotate(f5);
                i = i2;
            } else {
                f3 = rectF.right;
            }
            f4 = rectF.bottom;
            pointF.set(f3, f4);
            Matrix matrix4 = this.f10285b[i];
            PointF pointF3 = this.f10287d;
            matrix4.setTranslate(pointF3.x, pointF3.y);
            this.f10285b[i].preRotate(f5);
            float[] fArr3 = this.h;
            m[] mVarArr2 = this.f10284a;
            fArr3[0] = mVarArr2[i].f10294c;
            fArr3[1] = mVarArr2[i].f10295d;
            this.f10285b[i].mapPoints(fArr3);
            this.f10286c[i].reset();
            Matrix matrix5 = this.f10286c[i];
            float[] fArr4 = this.h;
            matrix5.setTranslate(fArr4[0], fArr4[1]);
            this.f10286c[i].preRotate(f5);
            i = i2;
        }
        int i3 = 0;
        while (i3 < 4) {
            float[] fArr5 = this.h;
            m[] mVarArr3 = this.f10284a;
            fArr5[0] = mVarArr3[i3].f10292a;
            fArr5[1] = mVarArr3[i3].f10293b;
            this.f10285b[i3].mapPoints(fArr5);
            float[] fArr6 = this.h;
            if (i3 == 0) {
                path.moveTo(fArr6[0], fArr6[1]);
            } else {
                path.lineTo(fArr6[0], fArr6[1]);
            }
            this.f10284a[i3].c(this.f10285b[i3], path);
            if (bVar != null) {
                m mVar3 = this.f10284a[i3];
                Matrix matrix6 = this.f10285b[i3];
                g.a aVar = (g.a) bVar;
                BitSet bitSet = g.this.f10266e;
                Objects.requireNonNull(mVar3);
                bitSet.set(i3, false);
                m.f[] fVarArr = g.this.f10264c;
                mVar3.b(mVar3.f);
                fVarArr[i3] = new l(mVar3, new ArrayList(mVar3.h), new Matrix(matrix6));
            }
            int i4 = i3 + 1;
            int i5 = i4 % 4;
            float[] fArr7 = this.h;
            m[] mVarArr4 = this.f10284a;
            fArr7[0] = mVarArr4[i3].f10294c;
            fArr7[1] = mVarArr4[i3].f10295d;
            this.f10285b[i3].mapPoints(fArr7);
            float[] fArr8 = this.i;
            m[] mVarArr5 = this.f10284a;
            fArr8[0] = mVarArr5[i5].f10292a;
            fArr8[1] = mVarArr5[i5].f10293b;
            this.f10285b[i5].mapPoints(fArr8);
            float[] fArr9 = this.h;
            float f6 = fArr9[0];
            float[] fArr10 = this.i;
            float fMax = Math.max(((float) Math.hypot(f6 - fArr10[0], fArr9[1] - fArr10[1])) - 0.001f, 0.0f);
            float[] fArr11 = this.h;
            m[] mVarArr6 = this.f10284a;
            fArr11[0] = mVarArr6[i3].f10294c;
            fArr11[1] = mVarArr6[i3].f10295d;
            this.f10285b[i3].mapPoints(fArr11);
            if (i3 == 1 || i3 == 3) {
                fCenterX = rectF.centerX();
                f2 = this.h[0];
            } else {
                fCenterX = rectF.centerY();
                f2 = this.h[1];
            }
            float fAbs = Math.abs(fCenterX - f2);
            this.g.e(0.0f, 0.0f, 270.0f, 0.0f);
            if (i3 == 1) {
                c2 = 3;
                fVar = jVar.k;
            } else if (i3 != 2) {
                c2 = 3;
                fVar = i3 != 3 ? jVar.j : jVar.i;
            } else {
                c2 = 3;
                fVar = jVar.l;
            }
            fVar.a(fMax, fAbs, f, this.g);
            this.j.reset();
            this.g.c(this.f10286c[i3], this.j);
            if (this.l && (b(this.j, i3) || b(this.j, i5))) {
                Path path3 = this.j;
                path3.op(path3, this.f, Path.Op.DIFFERENCE);
                float[] fArr12 = this.h;
                m mVar4 = this.g;
                fArr12[0] = mVar4.f10292a;
                fArr12[1] = mVar4.f10293b;
                this.f10286c[i3].mapPoints(fArr12);
                Path path4 = this.f10288e;
                float[] fArr13 = this.h;
                path4.moveTo(fArr13[0], fArr13[1]);
                mVar = this.g;
                matrix = this.f10286c[i3];
                path2 = this.f10288e;
            } else {
                mVar = this.g;
                matrix = this.f10286c[i3];
                path2 = path;
            }
            mVar.c(matrix, path2);
            if (bVar != null) {
                m mVar5 = this.g;
                Matrix matrix7 = this.f10286c[i3];
                g.a aVar2 = (g.a) bVar;
                Objects.requireNonNull(mVar5);
                g.this.f10266e.set(i3 + 4, false);
                m.f[] fVarArr2 = g.this.f10265d;
                mVar5.b(mVar5.f);
                fVarArr2[i3] = new l(mVar5, new ArrayList(mVar5.h), new Matrix(matrix7));
            }
            i3 = i4;
        }
        path.close();
        this.f10288e.close();
        if (this.f10288e.isEmpty()) {
            return;
        }
        path.op(this.f10288e, Path.Op.UNION);
    }

    public final boolean b(Path path, int i) {
        this.k.reset();
        this.f10284a[i].c(this.f10285b[i], this.k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.k.computeBounds(rectF, true);
        path.op(this.k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}
