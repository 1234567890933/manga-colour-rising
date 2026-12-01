package c.d.b.a.e.a;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class cm2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f3938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gm2 f3939c;

    public cm2(gm2 gm2Var, View view) {
        this.f3939c = gm2Var;
        this.f3938b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        gm2 gm2Var = this.f3939c;
        View view = this.f3938b;
        Objects.requireNonNull(gm2Var);
        try {
            vl2 vl2Var = new vl2(gm2Var.g, gm2Var.h, gm2Var.i, gm2Var.j, gm2Var.k, gm2Var.l, gm2Var.m, gm2Var.p);
            Context contextE = c.d.b.a.a.v.u.B.f.e();
            if (contextE != null && !TextUtils.isEmpty(gm2Var.n)) {
                String str = (String) view.getTag(contextE.getResources().getIdentifier((String) ct2.j.f.a(w2.N), "id", contextE.getPackageName()));
                if (str != null && str.equals(gm2Var.n)) {
                    return;
                }
            }
            fm2 fm2VarA = gm2Var.a(view, vl2Var);
            vl2Var.b();
            if (fm2VarA.f4595a == 0 && fm2VarA.f4596b == 0) {
                return;
            }
            int i = fm2VarA.f4596b;
            if (i == 0 && vl2Var.k == 0) {
                return;
            }
            if (i == 0) {
                wl2 wl2Var = gm2Var.f4814e;
                synchronized (wl2Var.f8184a) {
                    z = wl2Var.f8186c.contains(vl2Var);
                }
                if (z) {
                    return;
                }
            }
            gm2Var.f4814e.b(vl2Var);
        } catch (Exception e2) {
            b.v.c.p1("Exception in fetchContentOnUIThread", e2);
            am amVar = c.d.b.a.a.v.u.B.g;
            ih.c(amVar.f3527e, amVar.f).a(e2, "ContentFetchTask.fetchContent");
        }
    }
}
