package c.d.b.b.o;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class h extends RecyclerView.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f10126a = a0.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Calendar f10127b = a0.e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f10128c;

    public h(g gVar) {
        this.f10128c = gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void d(Canvas canvas, RecyclerView recyclerView, RecyclerView.x xVar) {
        if ((recyclerView.getAdapter() instanceof c0) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            c0 c0Var = (c0) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            for (b.i.i.b<Long, Long> bVar : this.f10128c.W.j()) {
                Long l = bVar.f1494a;
                if (l != null && bVar.f1495b != null) {
                    this.f10126a.setTimeInMillis(l.longValue());
                    this.f10127b.setTimeInMillis(bVar.f1495b.longValue());
                    int iE = c0Var.e(this.f10126a.get(1));
                    int iE2 = c0Var.e(this.f10127b.get(1));
                    View viewT = gridLayoutManager.t(iE);
                    View viewT2 = gridLayoutManager.t(iE2);
                    int i = gridLayoutManager.H;
                    int i2 = iE / i;
                    int i3 = iE2 / i;
                    for (int i4 = i2; i4 <= i3; i4++) {
                        View viewT3 = gridLayoutManager.t(gridLayoutManager.H * i4);
                        if (viewT3 != null) {
                            int top = viewT3.getTop() + this.f10128c.a0.f10112d.f10102a.top;
                            int bottom = viewT3.getBottom() - this.f10128c.a0.f10112d.f10102a.bottom;
                            canvas.drawRect(i4 == i2 ? (viewT.getWidth() / 2) + viewT.getLeft() : 0, top, i4 == i3 ? (viewT2.getWidth() / 2) + viewT2.getLeft() : recyclerView.getWidth(), bottom, this.f10128c.a0.h);
                        }
                    }
                }
            }
        }
    }
}
