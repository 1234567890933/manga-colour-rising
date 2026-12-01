package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import b.p.d;
import b.p.e;
import b.p.g;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class ImmLeaksCleaner implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f10b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f11c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Field f12d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f13e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f14a;

    public ImmLeaksCleaner(Activity activity) {
        this.f14a = activity;
    }

    @Override // b.p.e
    public void d(g gVar, d.a aVar) {
        if (aVar != d.a.ON_DESTROY) {
            return;
        }
        if (f10b == 0) {
            try {
                f10b = 2;
                Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                f12d = declaredField;
                declaredField.setAccessible(true);
                Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                f13e = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                f11c = declaredField3;
                declaredField3.setAccessible(true);
                f10b = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (f10b == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f14a.getSystemService("input_method");
            try {
                Object obj = f11c.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) f12d.get(inputMethodManager);
                            if (view == null) {
                                return;
                            }
                            if (view.isAttachedToWindow()) {
                                return;
                            }
                            try {
                                f13e.set(inputMethodManager, null);
                                inputMethodManager.isActive();
                            } catch (IllegalAccessException unused2) {
                            }
                        } catch (ClassCastException unused3) {
                        } catch (IllegalAccessException unused4) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IllegalAccessException unused5) {
            }
        }
    }
}
