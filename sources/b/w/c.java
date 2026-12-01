package b.w;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class c extends a0 {

    public class a extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f2147a;

        public a(c cVar, View view) {
            this.f2147a = view;
        }

        @Override // b.w.h.d
        public void e(h hVar) {
            View view = this.f2147a;
            y yVar = s.f2189a;
            yVar.e(view, 1.0f);
            yVar.a(this.f2147a);
            hVar.v(this);
        }
    }

    public static class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f2148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2149b = false;

        public b(View view) {
            this.f2148a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            s.f2189a.e(this.f2148a, 1.0f);
            if (this.f2149b) {
                this.f2148a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            View view = this.f2148a;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            if (view.hasOverlappingRendering() && this.f2148a.getLayerType() == 0) {
                this.f2149b = true;
                this.f2148a.setLayerType(2, null);
            }
        }
    }

    public c(int i) {
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.y = i;
    }

    @Override // b.w.a0
    public Animator J(ViewGroup viewGroup, View view, p pVar, p pVar2) {
        s.f2189a.c(view);
        Float f = (Float) pVar.f2181a.get("android:fade:transitionAlpha");
        return K(view, f != null ? f.floatValue() : 1.0f, 0.0f);
    }

    public final Animator K(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        s.f2189a.e(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, s.f2190b, f2);
        objectAnimatorOfFloat.addListener(new b(view));
        a(new a(this, view));
        return objectAnimatorOfFloat;
    }

    @Override // b.w.h
    public void g(p pVar) {
        H(pVar);
        pVar.f2181a.put("android:fade:transitionAlpha", Float.valueOf(s.a(pVar.f2182b)));
    }
}
