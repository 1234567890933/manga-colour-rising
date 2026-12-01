package c.d.b.a.f.b;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class q4 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.d.b.a.e.d.e2 f9673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ServiceConnection f9674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n4 f9675d;

    public q4(n4 n4Var, c.d.b.a.e.d.e2 e2Var, ServiceConnection serviceConnection) {
        this.f9675d = n4Var;
        this.f9673b = e2Var;
        this.f9674c = serviceConnection;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005f  */
    /* JADX WARN: Code duplicated, block: B:17:0x006e  */
    /* JADX WARN: Code duplicated, block: B:18:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x010e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0119  */
    /* JADX WARN: Code duplicated, block: B:52:0x013b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0168  */
    /* JADX WARN: Code duplicated, block: B:56:0x0177  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleI;
        long j;
        String string;
        u3 u3Var;
        String str;
        n4 n4Var = this.f9675d;
        o4 o4Var = n4Var.f9617b;
        String str2 = n4Var.f9616a;
        c.d.b.a.e.d.e2 e2Var = this.f9673b;
        ServiceConnection serviceConnection = this.f9674c;
        o4Var.f9638a.n().b();
        if (e2Var != null) {
            Bundle bundle = new Bundle();
            bundle.putString("package_name", str2);
            try {
                bundleI = e2Var.I(bundle);
                if (bundleI == null) {
                    o4Var.f9638a.l().f.a("Install Referrer Service returned a null response");
                }
            } catch (Exception e2) {
                o4Var.f9638a.l().f.b("Exception occurred while retrieving the Install Referrer", e2.getMessage());
            }
            o4Var.f9638a.n().b();
            if (bundleI != null) {
                j = bundleI.getLong("install_begin_timestamp_seconds", 0L) * 1000;
                if (j == 0) {
                    u3Var = o4Var.f9638a.l().i;
                    str = "Service response is missing Install Referrer install timestamp";
                } else {
                    string = bundleI.getString("install_referrer");
                    if (string != null || string.isEmpty()) {
                        u3Var = o4Var.f9638a.l().f;
                        str = "No referrer defined in Install Referrer response";
                    } else {
                        o4Var.f9638a.l().n.b("InstallReferrer API result", string);
                        Bundle bundleX = o4Var.f9638a.t().x(Uri.parse(string.length() != 0 ? "?".concat(string) : new String("?")));
                        if (bundleX == null) {
                            u3Var = o4Var.f9638a.l().f;
                            str = "No campaign params defined in Install Referrer result";
                        } else {
                            String string2 = bundleX.getString("medium");
                            if ((string2 == null || "(not set)".equalsIgnoreCase(string2) || "organic".equalsIgnoreCase(string2)) ? false : true) {
                                long j2 = bundleI.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                                if (j2 == 0) {
                                    u3Var = o4Var.f9638a.l().f;
                                    str = "Install Referrer is missing click timestamp for ad campaign";
                                } else {
                                    bundleX.putLong("click_timestamp", j2);
                                    if (j == o4Var.f9638a.j().k.a()) {
                                        u3Var = o4Var.f9638a.l().n;
                                        str = "Install Referrer campaign has already been logged";
                                    } else if (((c.d.b.a.e.d.l9) c.d.b.a.e.d.i9.f9009c.zza()).zza() || !o4Var.f9638a.g.j(r.t0) || o4Var.f9638a.d()) {
                                        o4Var.f9638a.j().k.b(j);
                                        o4Var.f9638a.l().n.b("Logging Install Referrer campaign from sdk with ", "referrer API");
                                        bundleX.putString("_cis", "referrer API");
                                        o4Var.f9638a.s().H("auto", "_cmp", bundleX);
                                    }
                                }
                            } else if (j == o4Var.f9638a.j().k.a()) {
                                u3Var = o4Var.f9638a.l().n;
                                str = "Install Referrer campaign has already been logged";
                            } else if (((c.d.b.a.e.d.l9) c.d.b.a.e.d.i9.f9009c.zza()).zza()) {
                                o4Var.f9638a.j().k.b(j);
                                o4Var.f9638a.l().n.b("Logging Install Referrer campaign from sdk with ", "referrer API");
                                bundleX.putString("_cis", "referrer API");
                                o4Var.f9638a.s().H("auto", "_cmp", bundleX);
                            } else {
                                o4Var.f9638a.j().k.b(j);
                                o4Var.f9638a.l().n.b("Logging Install Referrer campaign from sdk with ", "referrer API");
                                bundleX.putString("_cis", "referrer API");
                                o4Var.f9638a.s().H("auto", "_cmp", bundleX);
                            }
                        }
                    }
                }
                u3Var.a(str);
            }
            if (serviceConnection != null) {
                c.d.b.a.b.j.a.b().c(o4Var.f9638a.f9794a, serviceConnection);
            }
        }
        o4Var.f9638a.l().i.a("Attempting to use Install Referrer Service while it is not initialized");
        bundleI = null;
        o4Var.f9638a.n().b();
        if (bundleI != null) {
            j = bundleI.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j == 0) {
                u3Var = o4Var.f9638a.l().i;
                str = "Service response is missing Install Referrer install timestamp";
            } else {
                string = bundleI.getString("install_referrer");
                if (string != null) {
                    u3Var = o4Var.f9638a.l().f;
                    str = "No referrer defined in Install Referrer response";
                } else {
                    u3Var = o4Var.f9638a.l().f;
                    str = "No referrer defined in Install Referrer response";
                }
            }
            u3Var.a(str);
        }
        if (serviceConnection != null) {
            c.d.b.a.b.j.a.b().c(o4Var.f9638a.f9794a, serviceConnection);
        }
    }
}
