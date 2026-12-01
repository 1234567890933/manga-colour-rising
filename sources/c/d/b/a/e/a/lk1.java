package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class lk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, String> f5877a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rk1 f5878b = new rk1(c.d.b.a.a.v.u.B.j);

    public static lk1 a(String str) {
        lk1 lk1Var = new lk1();
        lk1Var.f5877a.put("action", str);
        return lk1Var;
    }

    public final lk1 b(String str) {
        rk1 rk1Var = this.f5878b;
        if (rk1Var.f7114c.containsKey(str)) {
            long jC = rk1Var.f7112a.c();
            long jLongValue = rk1Var.f7114c.remove(str).longValue();
            StringBuilder sb = new StringBuilder(20);
            sb.append(jC - jLongValue);
            rk1Var.a(str, sb.toString());
        } else {
            rk1Var.f7114c.put(str, Long.valueOf(rk1Var.f7112a.c()));
        }
        return this;
    }

    public final lk1 c(String str, String str2) {
        rk1 rk1Var = this.f5878b;
        if (rk1Var.f7114c.containsKey(str)) {
            long jC = rk1Var.f7112a.c();
            long jLongValue = rk1Var.f7114c.remove(str).longValue();
            StringBuilder sb = new StringBuilder(str2.length() + 20);
            sb.append(str2);
            sb.append(jC - jLongValue);
            rk1Var.a(str, sb.toString());
        } else {
            rk1Var.f7114c.put(str, Long.valueOf(rk1Var.f7112a.c()));
        }
        return this;
    }

    public final lk1 d(hg1 hg1Var, em emVar) {
        HashMap<String, String> map;
        String str;
        gg1 gg1Var = hg1Var.f4989b;
        e(gg1Var.f4770b);
        if (!gg1Var.f4769a.isEmpty()) {
            String str2 = "ad_format";
            switch (gg1Var.f4769a.get(0).f8144b) {
                case 1:
                    map = this.f5877a;
                    str = "banner";
                    map.put(str2, str);
                    break;
                case 2:
                    map = this.f5877a;
                    str = "interstitial";
                    map.put(str2, str);
                    break;
                case 3:
                    map = this.f5877a;
                    str = "native_express";
                    map.put(str2, str);
                    break;
                case 4:
                    map = this.f5877a;
                    str = "native_advanced";
                    map.put(str2, str);
                    break;
                case 5:
                    map = this.f5877a;
                    str = "rewarded";
                    map.put(str2, str);
                    break;
                case 6:
                    this.f5877a.put("ad_format", "app_open_ad");
                    if (emVar != null) {
                        map = this.f5877a;
                        str = true != emVar.g ? "0" : "1";
                        str2 = "as";
                        map.put(str2, str);
                    }
                    break;
                default:
                    map = this.f5877a;
                    str = "unknown";
                    map.put(str2, str);
                    break;
            }
        }
        return this;
    }

    public final lk1 e(zf1 zf1Var) {
        if (!TextUtils.isEmpty(zf1Var.f8746b)) {
            this.f5877a.put("gqi", zf1Var.f8746b);
        }
        return this;
    }

    public final Map<String, String> f() {
        HashMap map = new HashMap(this.f5877a);
        rk1 rk1Var = this.f5878b;
        Objects.requireNonNull(rk1Var);
        ArrayList<qk1> arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : rk1Var.f7113b.entrySet()) {
            int i = 0;
            if (entry.getValue().size() > 1) {
                for (String str : entry.getValue()) {
                    String key = entry.getKey();
                    i++;
                    StringBuilder sb = new StringBuilder(String.valueOf(key).length() + 12);
                    sb.append(key);
                    sb.append(".");
                    sb.append(i);
                    arrayList.add(new qk1(sb.toString(), str));
                }
            } else {
                arrayList.add(new qk1(entry.getKey(), entry.getValue().get(0)));
            }
        }
        for (qk1 qk1Var : arrayList) {
            map.put(qk1Var.f6900a, qk1Var.f6901b);
        }
        return map;
    }
}
