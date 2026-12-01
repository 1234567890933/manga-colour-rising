package c.d.b.b.z;

import android.animation.ValueAnimator;
import com.google.android.material.snackbar.BaseTransientBottomBar;

/* JADX INFO: loaded from: classes.dex */
public class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseTransientBottomBar f10313a;

    public d(BaseTransientBottomBar baseTransientBottomBar) {
        this.f10313a = baseTransientBottomBar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f10313a.f10762c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
