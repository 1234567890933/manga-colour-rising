package b.r.b;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class i extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k.a f1947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f1950d;

    public i(k kVar, k.a aVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f1950d = kVar;
        this.f1947a = aVar;
        this.f1948b = viewPropertyAnimator;
        this.f1949c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1948b.setListener(null);
        this.f1949c.setAlpha(1.0f);
        this.f1949c.setTranslationX(0.0f);
        this.f1949c.setTranslationY(0.0f);
        this.f1950d.c(this.f1947a.f1955a);
        this.f1950d.r.remove(this.f1947a.f1955a);
        this.f1950d.k();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        k kVar = this.f1950d;
        RecyclerView.a0 a0Var = this.f1947a.f1955a;
        Objects.requireNonNull(kVar);
    }
}
