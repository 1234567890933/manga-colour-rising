package c.d.b.b.t;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<b> f10213a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f10214b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ValueAnimator f10215c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Animator.AnimatorListener f10216d = new a();

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            h hVar = h.this;
            if (hVar.f10215c == animator) {
                hVar.f10215c = null;
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f10218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ValueAnimator f10219b;

        public b(int[] iArr, ValueAnimator valueAnimator) {
            this.f10218a = iArr;
            this.f10219b = valueAnimator;
        }
    }

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f10216d);
        this.f10213a.add(bVar);
    }
}
