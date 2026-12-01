package c.d.b.b.s;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f10179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e.f f10180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f10181d;

    public c(e eVar, boolean z, e.f fVar) {
        this.f10181d = eVar;
        this.f10179b = z;
        this.f10180c = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f10178a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        e eVar = this.f10181d;
        eVar.u = 0;
        eVar.o = null;
        if (this.f10178a) {
            return;
        }
        FloatingActionButton floatingActionButton = eVar.y;
        boolean z = this.f10179b;
        floatingActionButton.b(z ? 8 : 4, z);
        e.f fVar = this.f10180c;
        if (fVar != null) {
            b bVar = (b) fVar;
            bVar.f10176a.a(bVar.f10177b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f10181d.y.b(0, this.f10179b);
        e eVar = this.f10181d;
        eVar.u = 1;
        eVar.o = animator;
        this.f10178a = false;
    }
}
