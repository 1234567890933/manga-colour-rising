package c.d.b.b.t;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class k extends b.w.h {

    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f10226a;

        public a(k kVar, TextView textView) {
            this.f10226a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f10226a.setScaleX(fFloatValue);
            this.f10226a.setScaleY(fFloatValue);
        }
    }

    public final void H(b.w.p pVar) {
        View view = pVar.f2182b;
        if (view instanceof TextView) {
            pVar.f2181a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // b.w.h
    public void d(b.w.p pVar) {
        H(pVar);
    }

    @Override // b.w.h
    public void g(b.w.p pVar) {
        H(pVar);
    }

    @Override // b.w.h
    public Animator k(ViewGroup viewGroup, b.w.p pVar, b.w.p pVar2) {
        if (pVar == null || pVar2 == null || !(pVar.f2182b instanceof TextView)) {
            return null;
        }
        View view = pVar2.f2182b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map<String, Object> map = pVar.f2181a;
        Map<String, Object> map2 = pVar2.f2181a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new a(this, textView));
        return valueAnimatorOfFloat;
    }
}
