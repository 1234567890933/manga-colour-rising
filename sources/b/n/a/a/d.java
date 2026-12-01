package b.n.a.a;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f1863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1864b;

    public d(float[] fArr) {
        this.f1863a = fArr;
        this.f1864b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f1863a;
        int iMin = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.f1864b;
        float f3 = (f - (iMin * f2)) / f2;
        float[] fArr2 = this.f1863a;
        return c.a.a.a.a.a(fArr2[iMin + 1], fArr2[iMin], f3, fArr2[iMin]);
    }
}
