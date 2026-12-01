package c.d.b.b.s;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f10182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e.f f10183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f10184c;

    public d(e eVar, boolean z, e.f fVar) {
        this.f10184c = eVar;
        this.f10182a = z;
        this.f10183b = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        e eVar = this.f10184c;
        eVar.u = 0;
        eVar.o = null;
        e.f fVar = this.f10183b;
        if (fVar != null) {
            b bVar = (b) fVar;
            bVar.f10176a.b(bVar.f10177b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f10184c.y.b(0, this.f10182a);
        e eVar = this.f10184c;
        eVar.u = 2;
        eVar.o = animator;
    }
}
