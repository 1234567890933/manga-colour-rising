package c.d.b.b.o;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class b0 implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f10108c;

    public b0(c0 c0Var, int i) {
        this.f10108c = c0Var;
        this.f10107b = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        s sVarL = s.l(this.f10107b, this.f10108c.f10114c.Y.f10144c);
        a aVar = this.f10108c.f10114c.X;
        if (sVarL.compareTo(aVar.f10092b) < 0) {
            sVarL = aVar.f10092b;
        } else if (sVarL.compareTo(aVar.f10093c) > 0) {
            sVarL = aVar.f10093c;
        }
        this.f10108c.f10114c.B0(sVarL);
        this.f10108c.f10114c.C0(g.e.DAY);
    }
}
