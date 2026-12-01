package b.w;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class t extends y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f2191c = true;

    @Override // b.w.y
    public void a(View view) {
    }

    @Override // b.w.y
    @SuppressLint({"NewApi"})
    public float b(View view) {
        if (f2191c) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f2191c = false;
            }
        }
        return view.getAlpha();
    }

    @Override // b.w.y
    public void c(View view) {
    }

    @Override // b.w.y
    @SuppressLint({"NewApi"})
    public void e(View view, float f) {
        if (f2191c) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                f2191c = false;
            }
        }
        view.setAlpha(f);
    }
}
