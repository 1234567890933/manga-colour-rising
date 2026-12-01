package c.d.b.b.e0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.transformation.FabTransformationBehavior;

/* JADX INFO: loaded from: classes.dex */
public class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.d.b.b.n.c f10030a;

    public c(FabTransformationBehavior fabTransformationBehavior, c.d.b.b.n.c cVar) {
        this.f10030a = cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        c.d.b.b.n.c.e revealInfo = this.f10030a.getRevealInfo();
        revealInfo.f10091c = Float.MAX_VALUE;
        this.f10030a.setRevealInfo(revealInfo);
    }
}
