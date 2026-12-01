package c.d.b.a.e.a;

import android.content.Context;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class qr0 implements j70 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yk f6942c;

    public qr0(Context context, yk ykVar) {
        this.f6941b = context;
        this.f6942c = ykVar;
    }

    @Override // c.d.b.a.e.a.j70
    public final void R(hg1 hg1Var) {
        if (TextUtils.isEmpty(hg1Var.f4989b.f4770b.f8748d)) {
            return;
        }
        yk ykVar = this.f6942c;
        Context context = this.f6941b;
        ds2 ds2Var = hg1Var.f4988a.f4324a.f6045d;
        Objects.requireNonNull(ykVar);
        if (((Boolean) ct2.j.f.a(w2.e0)).booleanValue() && ykVar.f(context) && yk.m(context)) {
            synchronized (ykVar.l) {
            }
        }
        this.f6942c.n(this.f6941b, "_aq", hg1Var.f4989b.f4770b.f8748d, null);
    }

    @Override // c.d.b.a.e.a.j70
    public final void z0(xh xhVar) {
    }
}
