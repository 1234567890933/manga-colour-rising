package b.w;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class u extends t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f2192d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f2193e = true;

    @Override // b.w.y
    @SuppressLint({"NewApi"})
    public void g(View view, Matrix matrix) {
        if (f2192d) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f2192d = false;
            }
        }
    }

    @Override // b.w.y
    @SuppressLint({"NewApi"})
    public void h(View view, Matrix matrix) {
        if (f2193e) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f2193e = false;
            }
        }
    }
}
