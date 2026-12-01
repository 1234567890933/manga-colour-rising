package b.b.c;

import android.view.View;
import b.i.j.a0;

/* JADX INFO: loaded from: classes.dex */
public class k implements b.i.j.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f739a;

    public k(j jVar) {
        this.f739a = jVar;
    }

    @Override // b.i.j.k
    public a0 a(View view, a0 a0Var) {
        int iD = a0Var.d();
        int iY = this.f739a.Y(a0Var, null);
        if (iD != iY) {
            a0Var = a0Var.g(a0Var.b(), iY, a0Var.c(), a0Var.a());
        }
        return b.i.j.p.k(view, a0Var);
    }
}
