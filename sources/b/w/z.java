package b.w;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class z extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f2196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f2197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f2198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f2199d;

    public z(a0 a0Var, ViewGroup viewGroup, View view, View view2) {
        this.f2199d = a0Var;
        this.f2196a = viewGroup;
        this.f2197b = view;
        this.f2198c = view2;
    }

    @Override // b.w.k, b.w.h.d
    public void c(h hVar) {
        this.f2196a.getOverlay().remove(this.f2197b);
    }

    @Override // b.w.k, b.w.h.d
    public void d(h hVar) {
        if (this.f2197b.getParent() == null) {
            this.f2196a.getOverlay().add(this.f2197b);
            return;
        }
        a0 a0Var = this.f2199d;
        int size = a0Var.n.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else {
                a0Var.n.get(size).cancel();
            }
        }
        ArrayList<h.d> arrayList = a0Var.r;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) a0Var.r.clone();
        int size2 = arrayList2.size();
        for (int i = 0; i < size2; i++) {
            ((h.d) arrayList2.get(i)).b(a0Var);
        }
    }

    @Override // b.w.h.d
    public void e(h hVar) {
        this.f2198c.setTag(R.id.save_overlay_view, null);
        this.f2196a.getOverlay().remove(this.f2197b);
        hVar.v(this);
    }
}
