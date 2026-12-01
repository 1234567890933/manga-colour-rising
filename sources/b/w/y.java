package b.w;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Field f2194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f2195b;

    public void a(View view) {
        throw null;
    }

    public float b(View view) {
        throw null;
    }

    public void c(View view) {
        throw null;
    }

    public void d(View view, int i, int i2, int i3, int i4) {
        throw null;
    }

    public void e(View view, float f) {
        throw null;
    }

    public void f(View view, int i) {
        if (!f2195b) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f2194a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f2195b = true;
        }
        Field field = f2194a;
        if (field != null) {
            try {
                f2194a.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public void g(View view, Matrix matrix) {
        throw null;
    }

    public void h(View view, Matrix matrix) {
        throw null;
    }
}
