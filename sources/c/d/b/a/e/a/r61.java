package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class r61 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vf1 f7020a;

    public r61(vf1 vf1Var) {
        this.f7020a = vf1Var;
    }

    @Override // c.d.b.a.e.a.n81
    public final void c(Bundle bundle) {
        boolean z;
        boolean z2;
        Bundle bundle2 = bundle;
        vf1 vf1Var = this.f7020a;
        if (vf1Var != null) {
            synchronized (vf1Var.f7918b) {
                vf1Var.a();
                z = true;
                z2 = vf1Var.f7920d == 2;
            }
            bundle2.putBoolean("render_in_browser", z2);
            vf1 vf1Var2 = this.f7020a;
            synchronized (vf1Var2.f7918b) {
                vf1Var2.a();
                if (vf1Var2.f7920d != 3) {
                    z = false;
                }
            }
            bundle2.putBoolean("disable_ml", z);
        }
    }
}
