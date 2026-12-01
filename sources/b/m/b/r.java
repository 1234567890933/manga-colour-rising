package b.m.b;

import android.view.ViewGroup;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes.dex */
public class r implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f1781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r0.a f1782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b.i.f.a f1783d;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (r.this.f1781b.h() != null) {
                r.this.f1781b.o0(null);
                r rVar = r.this;
                ((c0.d) rVar.f1782c).a(rVar.f1781b, rVar.f1783d);
            }
        }
    }

    public r(ViewGroup viewGroup, m mVar, r0.a aVar, b.i.f.a aVar2) {
        this.f1780a = viewGroup;
        this.f1781b = mVar;
        this.f1782c = aVar;
        this.f1783d = aVar2;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f1780a.post(new a());
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
