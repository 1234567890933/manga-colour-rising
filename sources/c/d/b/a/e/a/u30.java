package c.d.b.a.e.a;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class u30 implements e60, l50 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wf1 f7615b;

    public u30(Context context, wf1 wf1Var, rg rgVar) {
        this.f7615b = wf1Var;
    }

    @Override // c.d.b.a.e.a.l50
    public final void k(Context context) {
    }

    @Override // c.d.b.a.e.a.e60
    public final void m() {
        sg sgVar = this.f7615b.X;
        if (sgVar == null || !sgVar.f7274a) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f7615b.X.f7275b.isEmpty()) {
            return;
        }
        arrayList.add(this.f7615b.X.f7275b);
    }

    @Override // c.d.b.a.e.a.l50
    public final void n(Context context) {
    }

    @Override // c.d.b.a.e.a.l50
    public final void s(Context context) {
    }
}
