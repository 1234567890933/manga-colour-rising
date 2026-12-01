package b.r.b;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1933c;

    public e(k kVar, ArrayList arrayList) {
        this.f1933c = kVar;
        this.f1932b = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (RecyclerView.a0 a0Var : this.f1932b) {
            k kVar = this.f1933c;
            Objects.requireNonNull(kVar);
            View view = a0Var.f211a;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            kVar.o.add(a0Var);
            viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(kVar.f222c).setListener(new g(kVar, a0Var, view, viewPropertyAnimatorAnimate)).start();
        }
        this.f1932b.clear();
        this.f1933c.l.remove(this.f1932b);
    }
}
