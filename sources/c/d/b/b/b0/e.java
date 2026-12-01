package c.d.b.b.b0;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public class e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f9923a;

    public e(a aVar) {
        this.f9923a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f9923a.f9943c.setScaleX(fFloatValue);
        this.f9923a.f9943c.setScaleY(fFloatValue);
    }
}
