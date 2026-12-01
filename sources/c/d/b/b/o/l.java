package c.d.b.b.o;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class l implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f10134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f10135c;

    public l(g gVar, v vVar) {
        this.f10135c = gVar;
        this.f10134b = vVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iK1 = this.f10135c.z0().k1() + 1;
        if (iK1 < this.f10135c.c0.getAdapter().a()) {
            this.f10135c.B0(this.f10134b.e(iK1));
        }
    }
}
