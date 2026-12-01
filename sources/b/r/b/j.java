package b.r.b;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class j extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k.a f1951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f1954d;

    public j(k kVar, k.a aVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f1954d = kVar;
        this.f1951a = aVar;
        this.f1952b = viewPropertyAnimator;
        this.f1953c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1952b.setListener(null);
        this.f1953c.setAlpha(1.0f);
        this.f1953c.setTranslationX(0.0f);
        this.f1953c.setTranslationY(0.0f);
        this.f1954d.c(this.f1951a.f1956b);
        this.f1954d.r.remove(this.f1951a.f1956b);
        this.f1954d.k();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        k kVar = this.f1954d;
        RecyclerView.a0 a0Var = this.f1951a.f1956b;
        Objects.requireNonNull(kVar);
    }
}
