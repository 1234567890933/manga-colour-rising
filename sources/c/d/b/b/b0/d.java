package c.d.b.b.b0;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f9922a;

    public d(a aVar) {
        this.f9922a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f9922a.f9943c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
