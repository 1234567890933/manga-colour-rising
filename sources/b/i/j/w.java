package b.i.j;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<View> f1584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1585b = -1;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ x f1586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f1587b;

        public a(w wVar, x xVar, View view) {
            this.f1586a = xVar;
            this.f1587b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f1586a.a(this.f1587b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f1586a.b(this.f1587b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f1586a.c(this.f1587b);
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z f1588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f1589b;

        public b(w wVar, z zVar, View view) {
            this.f1588a = zVar;
            this.f1589b = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ((View) b.b.c.t.this.f769d.getParent()).invalidate();
        }
    }

    public w(View view) {
        this.f1584a = new WeakReference<>(view);
    }

    public w a(float f) {
        View view = this.f1584a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    public void b() {
        View view = this.f1584a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public w c(long j) {
        View view = this.f1584a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    public w d(x xVar) {
        View view = this.f1584a.get();
        if (view != null) {
            e(view, xVar);
        }
        return this;
    }

    public final void e(View view, x xVar) {
        if (xVar != null) {
            view.animate().setListener(new a(this, xVar, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public w f(z zVar) {
        View view = this.f1584a.get();
        if (view != null) {
            view.animate().setUpdateListener(zVar != null ? new b(this, zVar, view) : null);
        }
        return this;
    }

    public w g(float f) {
        View view = this.f1584a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }
}
