package c.d.b.b.z;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseTransientBottomBar f10309b;

    public a(BaseTransientBottomBar baseTransientBottomBar) {
        this.f10309b = baseTransientBottomBar;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseTransientBottomBar.i iVar = this.f10309b.f10762c;
        if (iVar == null) {
            return;
        }
        if (iVar.getParent() != null) {
            this.f10309b.f10762c.setVisibility(0);
        }
        if (this.f10309b.f10762c.getAnimationMode() != 1) {
            BaseTransientBottomBar baseTransientBottomBar = this.f10309b;
            int iC = baseTransientBottomBar.c();
            baseTransientBottomBar.f10762c.setTranslationY(iC);
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setIntValues(iC, 0);
            valueAnimator.setInterpolator(c.d.b.b.c.a.f9965b);
            valueAnimator.setDuration(250L);
            valueAnimator.addListener(new f(baseTransientBottomBar));
            valueAnimator.addUpdateListener(new g(baseTransientBottomBar, iC));
            valueAnimator.start();
            return;
        }
        BaseTransientBottomBar baseTransientBottomBar2 = this.f10309b;
        Objects.requireNonNull(baseTransientBottomBar2);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(c.d.b.b.c.a.f9964a);
        valueAnimatorOfFloat.addUpdateListener(new d(baseTransientBottomBar2));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(c.d.b.b.c.a.f9967d);
        valueAnimatorOfFloat2.addUpdateListener(new e(baseTransientBottomBar2));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(150L);
        animatorSet.addListener(new b(baseTransientBottomBar2));
        animatorSet.start();
    }
}
