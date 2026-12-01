package c.d.b.b.o;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class p implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f10141b;

    public p(o oVar) {
        this.f10141b = oVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        o oVar = this.f10141b;
        oVar.A0.setEnabled(oVar.p0.m());
        this.f10141b.y0.toggle();
        o oVar2 = this.f10141b;
        oVar2.I0(oVar2.y0);
        this.f10141b.G0();
    }
}
