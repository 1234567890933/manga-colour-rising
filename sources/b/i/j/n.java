package b.i.j;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class n implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ViewTreeObserver f1564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Runnable f1565d;

    public n(View view, Runnable runnable) {
        this.f1563b = view;
        this.f1564c = view.getViewTreeObserver();
        this.f1565d = runnable;
    }

    public static n a(View view, Runnable runnable) {
        Objects.requireNonNull(view, "view == null");
        n nVar = new n(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(nVar);
        view.addOnAttachStateChangeListener(nVar);
        return nVar;
    }

    public void b() {
        (this.f1564c.isAlive() ? this.f1564c : this.f1563b.getViewTreeObserver()).removeOnPreDrawListener(this);
        this.f1563b.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f1565d.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f1564c = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
