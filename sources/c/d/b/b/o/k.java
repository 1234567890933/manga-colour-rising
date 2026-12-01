package c.d.b.b.o;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class k implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f10133b;

    public k(g gVar) {
        this.f10133b = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        g gVar = this.f10133b;
        g.e eVar = g.e.DAY;
        g.e eVar2 = gVar.Z;
        g.e eVar3 = g.e.YEAR;
        if (eVar2 == eVar3) {
            gVar.C0(eVar);
        } else if (eVar2 == eVar) {
            gVar.C0(eVar3);
        }
    }
}
