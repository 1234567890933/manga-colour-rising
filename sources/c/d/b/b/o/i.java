package c.d.b.b.o;

import android.view.View;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class i extends b.i.j.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f10129d;

    public i(g gVar) {
        this.f10129d = gVar;
    }

    @Override // b.i.j.a
    public void d(View view, b.i.j.b0.b bVar) {
        g gVar;
        int i;
        this.f1500a.onInitializeAccessibilityNodeInfo(view, bVar.f1521a);
        if (this.f10129d.e0.getVisibility() == 0) {
            gVar = this.f10129d;
            i = R.string.mtrl_picker_toggle_to_year_selection;
        } else {
            gVar = this.f10129d;
            i = R.string.mtrl_picker_toggle_to_day_selection;
        }
        bVar.k(gVar.C(i));
    }
}
