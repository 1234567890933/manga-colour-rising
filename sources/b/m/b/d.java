package b.m.b;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0.d f1692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c.b f1693e;

    public d(c cVar, ViewGroup viewGroup, View view, boolean z, y0.d dVar, c.b bVar) {
        this.f1689a = viewGroup;
        this.f1690b = view;
        this.f1691c = z;
        this.f1692d = dVar;
        this.f1693e = bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f1689a.endViewTransition(this.f1690b);
        if (this.f1691c) {
            this.f1692d.f1842a.d(this.f1690b);
        }
        this.f1693e.a();
    }
}
