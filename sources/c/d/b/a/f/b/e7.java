package c.d.b.a.f.b;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class e7 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Uri f9380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f9382e;
    public final /* synthetic */ a7 f;

    public e7(a7 a7Var, boolean z, Uri uri, String str, String str2) {
        this.f = a7Var;
        this.f9379b = z;
        this.f9380c = uri;
        this.f9381d = str;
        this.f9382e = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleX;
        boolean z;
        Bundle bundleX2;
        e6 e6Var;
        a7 a7Var = this.f;
        boolean z2 = this.f9379b;
        Uri uri = this.f9380c;
        String str = this.f9381d;
        String str2 = this.f9382e;
        a7Var.f9292b.b();
        try {
            if (a7Var.f9292b.f9757a.g.j(r.e0) || a7Var.f9292b.f9757a.g.j(r.g0) || a7Var.f9292b.f9757a.g.j(r.f0)) {
                w9 w9VarF = a7Var.f9292b.f();
                if (!TextUtils.isEmpty(str2)) {
                    if (str2.contains("gclid") || str2.contains("utm_campaign") || str2.contains("utm_source") || str2.contains("utm_medium")) {
                        bundleX = w9VarF.x(Uri.parse(str2.length() != 0 ? "https://google.com/search?".concat(str2) : new String("https://google.com/search?")));
                        if (bundleX != null) {
                            bundleX.putString("_cis", "referrer");
                        }
                    } else {
                        w9VarF.l().m.a("Activity created with data 'referrer' without required params");
                    }
                }
                bundleX = null;
            } else {
                bundleX = null;
            }
            boolean z3 = true;
            if (z2) {
                bundleX2 = a7Var.f9292b.f().x(uri);
                if (bundleX2 != null) {
                    bundleX2.putString("_cis", "intent");
                    if (!a7Var.f9292b.f9757a.g.j(r.e0) || bundleX2.containsKey("gclid") || bundleX == null || !bundleX.containsKey("gclid")) {
                        z = false;
                    } else {
                        z = false;
                        bundleX2.putString("_cer", String.format("gclid=%s", bundleX.getString("gclid")));
                    }
                    a7Var.f9292b.H(str, "_cmp", bundleX2);
                    if (a7Var.f9292b.f9757a.g.j(r.D0)) {
                        a7Var.f9292b.n.a(str, bundleX2);
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
                bundleX2 = null;
            }
            if (a7Var.f9292b.f9757a.g.j(r.g0) && !a7Var.f9292b.f9757a.g.j(r.f0) && bundleX != null && bundleX.containsKey("gclid") && (bundleX2 == null || !bundleX2.containsKey("gclid"))) {
                a7Var.f9292b.J("auto", "_lgclid", bundleX.getString("gclid"));
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            a7Var.f9292b.l().m.b("Activity created with referrer", str2);
            if (a7Var.f9292b.f9757a.g.j(r.f0)) {
                if (bundleX != null) {
                    a7Var.f9292b.H(str, "_cmp", bundleX);
                    if (a7Var.f9292b.f9757a.g.j(r.D0)) {
                        a7Var.f9292b.n.a(str, bundleX);
                    }
                } else {
                    a7Var.f9292b.l().m.b("Referrer does not contain valid parameters", str2);
                }
                e6Var = a7Var.f9292b;
                str2 = null;
            } else {
                if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                    z3 = z;
                }
                if (!z3) {
                    a7Var.f9292b.l().m.a("Activity created with data 'referrer' without required params");
                    return;
                } else if (TextUtils.isEmpty(str2)) {
                    return;
                } else {
                    e6Var = a7Var.f9292b;
                }
            }
            e6Var.J("auto", "_ldl", str2);
        } catch (Exception e2) {
            a7Var.f9292b.l().f.b("Throwable caught in handleReferrerForOnActivityCreated", e2);
        }
    }
}
