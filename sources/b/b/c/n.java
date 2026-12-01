package b.b.c;

import android.view.View;
import b.i.j.y;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class n extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f743a;

    public n(j jVar) {
        this.f743a = jVar;
    }

    @Override // b.i.j.x
    public void b(View view) {
        this.f743a.q.setAlpha(1.0f);
        this.f743a.t.d(null);
        this.f743a.t = null;
    }

    @Override // b.i.j.y, b.i.j.x
    public void c(View view) {
        this.f743a.q.setVisibility(0);
        this.f743a.q.sendAccessibilityEvent(32);
        if (this.f743a.q.getParent() instanceof View) {
            View view2 = (View) this.f743a.q.getParent();
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            view2.requestApplyInsets();
        }
    }
}
