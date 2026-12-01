package c.d.b.b.d;

import android.animation.ValueAnimator;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: classes.dex */
public class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.d.b.b.y.g f9986a;

    public a(AppBarLayout appBarLayout, c.d.b.b.y.g gVar) {
        this.f9986a = gVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f9986a.p(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
