package c.d.b.b.z;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.SnackbarContentLayout;

/* JADX INFO: loaded from: classes.dex */
public class h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseTransientBottomBar f10320b;

    public h(BaseTransientBottomBar baseTransientBottomBar, int i) {
        this.f10320b = baseTransientBottomBar;
        this.f10319a = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f10320b.d(this.f10319a);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) this.f10320b.f10763d;
        snackbarContentLayout.f10774b.setAlpha(1.0f);
        long j = 180;
        long j2 = 0;
        snackbarContentLayout.f10774b.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        if (snackbarContentLayout.f10775c.getVisibility() == 0) {
            snackbarContentLayout.f10775c.setAlpha(1.0f);
            snackbarContentLayout.f10775c.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        }
    }
}
