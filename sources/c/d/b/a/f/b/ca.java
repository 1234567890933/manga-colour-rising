package c.d.b.a.f.b;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class ca {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w4 f9345a;

    public ca(w4 w4Var) {
        this.f9345a = w4Var;
    }

    public final void a(String str, Bundle bundle) {
        String string;
        this.f9345a.n().b();
        if (this.f9345a.d()) {
            return;
        }
        if (bundle == null || bundle.isEmpty()) {
            string = null;
        } else {
            if (str == null || str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f9345a.j().A.b(string);
        this.f9345a.j().B.b(this.f9345a.n.a());
    }

    public final boolean b() {
        return c() && this.f9345a.n.a() - this.f9345a.j().B.a() > this.f9345a.g.i(null, r.E0);
    }

    public final boolean c() {
        return this.f9345a.j().B.a() > 0;
    }
}
