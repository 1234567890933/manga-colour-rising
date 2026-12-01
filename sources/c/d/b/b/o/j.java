package c.d.b.b.o;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: classes.dex */
public class j extends RecyclerView.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f10130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f10131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f10132c;

    public j(g gVar, v vVar, MaterialButton materialButton) {
        this.f10132c = gVar;
        this.f10130a = vVar;
        this.f10131b = materialButton;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.f10131b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public void b(RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManagerZ0 = this.f10132c.z0();
        int iK1 = i < 0 ? linearLayoutManagerZ0.k1() : linearLayoutManagerZ0.m1();
        this.f10132c.Y = this.f10130a.e(iK1);
        MaterialButton materialButton = this.f10131b;
        v vVar = this.f10130a;
        materialButton.setText(vVar.f10154d.f10092b.u(iK1).t(vVar.f10153c));
    }
}
