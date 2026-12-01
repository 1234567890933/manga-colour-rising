package b.w;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class x extends w {
    @Override // b.w.t, b.w.y
    public float b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // b.w.v, b.w.y
    public void d(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // b.w.t, b.w.y
    public void e(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // b.w.w, b.w.y
    public void f(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // b.w.u, b.w.y
    public void g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // b.w.u, b.w.y
    public void h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
