package b.m.b;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class s extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f1795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0.a f1796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b.i.f.a f1797e;

    public s(ViewGroup viewGroup, View view, m mVar, r0.a aVar, b.i.f.a aVar2) {
        this.f1793a = viewGroup;
        this.f1794b = view;
        this.f1795c = mVar;
        this.f1796d = aVar;
        this.f1797e = aVar2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1793a.endViewTransition(this.f1794b);
        m mVar = this.f1795c;
        m.b bVar = mVar.I;
        Animator animator2 = bVar == null ? null : bVar.f1757b;
        mVar.q0(null);
        if (animator2 == null || this.f1793a.indexOfChild(this.f1794b) >= 0) {
            return;
        }
        ((c0.d) this.f1796d).a(this.f1795c, this.f1797e);
    }
}
