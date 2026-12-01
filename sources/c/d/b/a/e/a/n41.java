package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class n41 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final os2 f6196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tm f6197b;

    public n41(os2 os2Var, tm tmVar) {
        this.f6196a = os2Var;
        this.f6197b = tmVar;
    }

    @Override // c.d.b.a.e.a.n81
    public final void c(Bundle bundle) {
        String str;
        Bundle bundle2 = bundle;
        if (this.f6197b.f7521d >= ((Integer) ct2.j.f.a(w2.X2)).intValue()) {
            bundle2.putString("app_open_version", "2");
        }
        os2 os2Var = this.f6196a;
        if (os2Var == null) {
            return;
        }
        int i = os2Var.f6543b;
        if (i == 1) {
            str = "p";
        } else if (i != 2) {
            return;
        } else {
            str = "l";
        }
        bundle2.putString("avo", str);
    }
}
