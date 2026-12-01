package b.r.b;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class v implements b.InterfaceC0041b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1999a;

    public v(RecyclerView recyclerView) {
        this.f1999a = recyclerView;
    }

    public View a(int i) {
        return this.f1999a.getChildAt(i);
    }

    public int b() {
        return this.f1999a.getChildCount();
    }

    public void c(int i) {
        View childAt = this.f1999a.getChildAt(i);
        if (childAt != null) {
            this.f1999a.p(childAt);
            childAt.clearAnimation();
        }
        this.f1999a.removeViewAt(i);
    }
}
