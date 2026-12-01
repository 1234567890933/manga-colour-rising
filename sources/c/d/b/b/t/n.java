package c.d.b.b.t;

import android.view.View;
import b.i.j.a0;

/* JADX INFO: loaded from: classes.dex */
public final class n implements b.i.j.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f10229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f10230b;

    public n(p pVar, q qVar) {
        this.f10229a = pVar;
        this.f10230b = qVar;
    }

    @Override // b.i.j.k
    public a0 a(View view, a0 a0Var) {
        return this.f10229a.a(view, a0Var, new q(this.f10230b));
    }
}
