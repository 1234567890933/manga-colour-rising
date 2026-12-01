package c.d.b.a.a.v.b;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import c.d.b.a.e.a.ln;

/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Activity f3119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3122e;
    public final ViewTreeObserver.OnGlobalLayoutListener f;

    public s0(Activity activity, View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        this.f3119b = activity;
        this.f3118a = view;
        this.f = onGlobalLayoutListener;
    }

    public static ViewTreeObserver c(Activity activity) {
        View decorView;
        Window window = activity.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return null;
        }
        return decorView.getViewTreeObserver();
    }

    public final void a() {
        ViewTreeObserver viewTreeObserverC;
        if (this.f3120c) {
            return;
        }
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.f;
        Activity activity = this.f3119b;
        if (activity != null && (viewTreeObserverC = c(activity)) != null) {
            viewTreeObserverC.addOnGlobalLayoutListener(onGlobalLayoutListener);
        }
        ln lnVar = c.d.b.a.a.v.u.B.A;
        ln.a(this.f3118a, this.f);
        this.f3120c = true;
    }

    public final void b() {
        Activity activity = this.f3119b;
        if (activity != null && this.f3120c) {
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.f;
            ViewTreeObserver viewTreeObserverC = c(activity);
            if (viewTreeObserverC != null) {
                d dVar = c.d.b.a.a.v.u.B.f3186e;
                viewTreeObserverC.removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
            this.f3120c = false;
        }
    }
}
