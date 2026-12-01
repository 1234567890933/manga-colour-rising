package b.r.b;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1931c;

    public d(k kVar, ArrayList arrayList) {
        this.f1931c = kVar;
        this.f1930b = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (k.a aVar : this.f1930b) {
            k kVar = this.f1931c;
            Objects.requireNonNull(kVar);
            RecyclerView.a0 a0Var = aVar.f1955a;
            View view = a0Var == null ? null : a0Var.f211a;
            RecyclerView.a0 a0Var2 = aVar.f1956b;
            View view2 = a0Var2 != null ? a0Var2.f211a : null;
            if (view != null) {
                ViewPropertyAnimator duration = view.animate().setDuration(kVar.f);
                kVar.r.add(aVar.f1955a);
                duration.translationX(aVar.f1959e - aVar.f1957c);
                duration.translationY(aVar.f - aVar.f1958d);
                duration.alpha(0.0f).setListener(new i(kVar, aVar, duration, view)).start();
            }
            if (view2 != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                kVar.r.add(aVar.f1956b);
                viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(kVar.f).alpha(1.0f).setListener(new j(kVar, aVar, viewPropertyAnimatorAnimate, view2)).start();
            }
        }
        this.f1930b.clear();
        this.f1931c.n.remove(this.f1930b);
    }
}
