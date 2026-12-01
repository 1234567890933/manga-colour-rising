package c.d.b.a.f.b;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class h6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e6 f9454b;

    public h6(e6 e6Var) {
        this.f9454b = e6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ca caVar = this.f9454b.n;
        caVar.f9345a.n().b();
        if (caVar.c()) {
            if (caVar.b()) {
                caVar.f9345a.j().A.b(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                caVar.f9345a.s().H("auto", "_cmpx", bundle);
            } else {
                String strA = caVar.f9345a.j().A.a();
                if (TextUtils.isEmpty(strA)) {
                    caVar.f9345a.l().g.a("Cache still valid but referrer not found");
                } else {
                    long jA = ((caVar.f9345a.j().B.a() / 3600000) - 1) * 3600000;
                    Uri uri = Uri.parse(strA);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", jA);
                    caVar.f9345a.s().H((String) pair.first, "_cmp", (Bundle) pair.second);
                }
                caVar.f9345a.j().A.b(null);
            }
            caVar.f9345a.j().B.b(0L);
        }
    }
}
