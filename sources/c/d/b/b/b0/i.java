package c.d.b.b.b0;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public class i implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f9936a;

    public i(h hVar) {
        this.f9936a = hVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f9936a.f9943c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
