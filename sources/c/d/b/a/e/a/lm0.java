package c.d.b.a.e.a;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class lm0 implements j70, e60, u40 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tm0 f5888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cn0 f5889c;

    public lm0(tm0 tm0Var, cn0 cn0Var) {
        this.f5888b = tm0Var;
        this.f5889c = cn0Var;
    }

    @Override // c.d.b.a.e.a.u40
    public final void Q(xr2 xr2Var) {
        this.f5888b.f7523a.put("action", "ftl");
        this.f5888b.f7523a.put("ftl", String.valueOf(xr2Var.f8422b));
        this.f5888b.f7523a.put("ed", xr2Var.f8424d);
        this.f5889c.a(this.f5888b.f7523a);
    }

    @Override // c.d.b.a.e.a.j70
    public final void R(hg1 hg1Var) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        String str;
        tm0 tm0Var = this.f5888b;
        Objects.requireNonNull(tm0Var);
        if (hg1Var.f4989b.f4769a.size() > 0) {
            switch (hg1Var.f4989b.f4769a.get(0).f8144b) {
                case 1:
                    concurrentHashMap = tm0Var.f7523a;
                    str = "banner";
                    concurrentHashMap.put("ad_format", str);
                    break;
                case 2:
                    concurrentHashMap = tm0Var.f7523a;
                    str = "interstitial";
                    concurrentHashMap.put("ad_format", str);
                    break;
                case 3:
                    concurrentHashMap = tm0Var.f7523a;
                    str = "native_express";
                    concurrentHashMap.put("ad_format", str);
                    break;
                case 4:
                    concurrentHashMap = tm0Var.f7523a;
                    str = "native_advanced";
                    concurrentHashMap.put("ad_format", str);
                    break;
                case 5:
                    concurrentHashMap = tm0Var.f7523a;
                    str = "rewarded";
                    concurrentHashMap.put("ad_format", str);
                    break;
                case 6:
                    tm0Var.f7523a.put("ad_format", "app_open_ad");
                    tm0Var.f7523a.put("as", true != tm0Var.f7524b.g ? "0" : "1");
                    break;
                default:
                    concurrentHashMap = tm0Var.f7523a;
                    str = "unknown";
                    concurrentHashMap.put("ad_format", str);
                    break;
            }
        }
        if (TextUtils.isEmpty(hg1Var.f4989b.f4770b.f8746b)) {
            return;
        }
        tm0Var.f7523a.put("gqi", hg1Var.f4989b.f4770b.f8746b);
    }

    @Override // c.d.b.a.e.a.e60
    public final void m() {
        this.f5888b.f7523a.put("action", "loaded");
        this.f5889c.a(this.f5888b.f7523a);
    }

    @Override // c.d.b.a.e.a.j70
    public final void z0(xh xhVar) {
        tm0 tm0Var = this.f5888b;
        Bundle bundle = xhVar.f8371b;
        Objects.requireNonNull(tm0Var);
        if (bundle.containsKey("cnt")) {
            tm0Var.f7523a.put("network_coarse", Integer.toString(bundle.getInt("cnt")));
        }
        if (bundle.containsKey("gnt")) {
            tm0Var.f7523a.put("network_fine", Integer.toString(bundle.getInt("gnt")));
        }
    }
}
