package c.d.b.b.i;

import android.animation.ValueAnimator;
import c.d.b.b.y.g;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: loaded from: classes.dex */
public class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f10068a;

    public a(BottomSheetBehavior bottomSheetBehavior) {
        this.f10068a = bottomSheetBehavior;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        g gVar = this.f10068a.i;
        if (gVar != null) {
            gVar.r(fFloatValue);
        }
    }
}
