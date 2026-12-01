package c.d.b.b.z;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.SnackbarContentLayout;

/* JADX INFO: loaded from: classes.dex */
public class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseTransientBottomBar f10315a;

    public f(BaseTransientBottomBar baseTransientBottomBar) {
        this.f10315a = baseTransientBottomBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f10315a.e();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) this.f10315a.f10763d;
        snackbarContentLayout.f10774b.setAlpha(0.0f);
        long j = 180;
        long j2 = 70;
        snackbarContentLayout.f10774b.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        if (snackbarContentLayout.f10775c.getVisibility() == 0) {
            snackbarContentLayout.f10775c.setAlpha(0.0f);
            snackbarContentLayout.f10775c.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        }
    }
}
