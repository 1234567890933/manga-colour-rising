package b.r.b;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1929c;

    public c(k kVar, ArrayList arrayList) {
        this.f1929c = kVar;
        this.f1928b = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (k.b bVar : this.f1928b) {
            k kVar = this.f1929c;
            RecyclerView.a0 a0Var = bVar.f1960a;
            int i = bVar.f1961b;
            int i2 = bVar.f1962c;
            int i3 = bVar.f1963d;
            int i4 = bVar.f1964e;
            Objects.requireNonNull(kVar);
            View view = a0Var.f211a;
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (i5 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i6 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            kVar.p.add(a0Var);
            viewPropertyAnimatorAnimate.setDuration(kVar.f224e).setListener(new h(kVar, a0Var, i5, view, i6, viewPropertyAnimatorAnimate)).start();
        }
        this.f1928b.clear();
        this.f1929c.m.remove(this.f1928b);
    }
}
