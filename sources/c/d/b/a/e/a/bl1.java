package c.d.b.a.e.a;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class bl1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final uy0 f3741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f3745e;
    public final ig1 f;
    public final c.d.b.a.b.k.b g;
    public final ga2 h;

    public bl1(uy0 uy0Var, tm tmVar, String str, String str2, Context context, ig1 ig1Var, c.d.b.a.b.k.b bVar, ga2 ga2Var) {
        this.f3741a = uy0Var;
        this.f3742b = tmVar.f7519b;
        this.f3743c = str;
        this.f3744d = str2;
        this.f3745e = context;
        this.f = ig1Var;
        this.g = bVar;
        this.h = ga2Var;
    }

    public static String c(String str, String str2, String str3) {
        if (true == TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        return str.replaceAll(str2, str3);
    }

    public final List<String> a(hg1 hg1Var, wf1 wf1Var, List<String> list) {
        return b(hg1Var, wf1Var, false, "", "", list);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c9 A[SYNTHETIC] */
    public final List<String> b(hg1 hg1Var, wf1 wf1Var, boolean z, String str, String str2, List<String> list) {
        Uri.Builder builderBuildUpon;
        ArrayList arrayList = new ArrayList();
        String str3 = true != z ? "0" : "1";
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String strC = c(c(c(it.next(), "@gw_adlocid@", hg1Var.f4988a.f4324a.f), "@gw_adnetrefresh@", str3), "@gw_sdkver@", this.f3742b);
            if (wf1Var != null) {
                strC = b.v.c.q0(c(c(c(strC, "@gw_qdata@", wf1Var.x), "@gw_adnetid@", wf1Var.w), "@gw_allocid@", wf1Var.v), this.f3745e, wf1Var.Q);
            }
            String strC2 = c(c(c(strC, "@gw_adnetstatus@", TextUtils.join("_", this.f3741a.f7819c)), "@gw_seqnum@", this.f3743c), "@gw_sessid@", this.f3744d);
            boolean z2 = false;
            if (((Boolean) ct2.j.f.a(w2.F1)).booleanValue() && !TextUtils.isEmpty(str)) {
                z2 = true;
            }
            boolean z3 = !TextUtils.isEmpty(str2);
            if (z2) {
                if (this.h.a(Uri.parse(strC2))) {
                    builderBuildUpon = Uri.parse(strC2).buildUpon();
                    if (z2) {
                        builderBuildUpon = builderBuildUpon.appendQueryParameter("ms", str);
                    }
                    if (z3) {
                        builderBuildUpon = builderBuildUpon.appendQueryParameter("attok", str2);
                    }
                    strC2 = builderBuildUpon.build().toString();
                }
            } else if (z3) {
                z3 = true;
                if (this.h.a(Uri.parse(strC2))) {
                    builderBuildUpon = Uri.parse(strC2).buildUpon();
                    if (z2) {
                        builderBuildUpon = builderBuildUpon.appendQueryParameter("ms", str);
                    }
                    if (z3) {
                        builderBuildUpon = builderBuildUpon.appendQueryParameter("attok", str2);
                    }
                    strC2 = builderBuildUpon.build().toString();
                }
            }
            arrayList.add(strC2);
        }
        return arrayList;
    }
}
