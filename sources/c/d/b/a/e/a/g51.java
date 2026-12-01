package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class g51 implements o81<n81<Bundle>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yc1 f4702a;

    public g51(yc1 yc1Var) {
        this.f4702a = yc1Var;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<n81<Bundle>> zza() {
        String str;
        yc1 yc1Var = this.f4702a;
        n81 n81Var = null;
        if (yc1Var != null && (str = yc1Var.f8532a) != null && !str.isEmpty()) {
            n81Var = new n81(this) { // from class: c.d.b.a.e.a.f51

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final g51 f4490a;

                {
                    this.f4490a = this;
                }

                @Override // c.d.b.a.e.a.n81
                public final void c(Object obj) {
                    ((Bundle) obj).putString("key_schema", this.f4490a.f4702a.f8532a);
                }
            };
        }
        return hu0.a(n81Var);
    }
}
