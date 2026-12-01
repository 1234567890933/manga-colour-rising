package c.d.b.a.e.a;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import c.d.b.a.e.a.fa;
import c.d.b.a.e.a.fs;
import c.d.b.a.e.a.ir;
import c.d.b.a.e.a.ks;
import c.d.b.a.e.a.ns;
import c.d.b.a.e.a.ps;
import c.d.b.a.e.a.rs;
import c.d.b.a.e.a.tr2;
import c.d.b.a.e.a.zq;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class p8<T extends tr2 & zq & ir & fa & fs & ks & ns & ps & rs> implements f8<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.b.a.a.v.d f6625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xm0 f6626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mk1 f6627c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final of f6629e;
    public final uu0 f;
    public c.d.b.a.a.v.a.w g = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final sm f6628d = new sm(null);

    public p8(c.d.b.a.a.v.d dVar, of ofVar, uu0 uu0Var, xm0 xm0Var, mk1 mk1Var) {
        this.f6625a = dVar;
        this.f6629e = ofVar;
        this.f = uu0Var;
        this.f6626b = xm0Var;
        this.f6627c = mk1Var;
    }

    public static int b(Map<String, String> map) {
        String str = map.get("o");
        if (str == null) {
            return -1;
        }
        if ("p".equalsIgnoreCase(str)) {
            return 7;
        }
        if ("l".equalsIgnoreCase(str)) {
            return 6;
        }
        if ("c".equalsIgnoreCase(str)) {
            return c.d.b.a.a.v.u.B.f3186e.h();
        }
        return -1;
    }

    public static Uri c(Context context, ga2 ga2Var, Uri uri, View view, Activity activity) {
        if (ga2Var == null) {
            return uri;
        }
        try {
            boolean z = false;
            if (ga2Var.a(uri)) {
                String[] strArr = ga2.f4731c;
                for (int i = 0; i < 3; i++) {
                    if (uri.getPath().endsWith(strArr[i])) {
                        z = true;
                        break;
                    }
                }
            }
            return z ? ga2Var.b(uri, context, view, activity) : uri;
        } catch (ha2 unused) {
            return uri;
        } catch (Exception e2) {
            am amVar = c.d.b.a.a.v.u.B.g;
            ih.c(amVar.f3527e, amVar.f).a(e2, "OpenGmsgHandler.maybeAddClickSignalsToUri");
            return uri;
        }
    }

    public static Uri d(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") != null) {
                return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
            }
        } catch (UnsupportedOperationException e2) {
            String strValueOf = String.valueOf(uri.toString());
            b.v.c.p1(strValueOf.length() != 0 ? "Error adding click uptime parameter to url: ".concat(strValueOf) : new String("Error adding click uptime parameter to url: "), e2);
        }
        return uri;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:109:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:162:0x0411  */
    /* JADX WARN: Code duplicated, block: B:82:0x0276  */
    /* JADX WARN: Code duplicated, block: B:85:0x0286  */
    /* JADX WARN: Code duplicated, block: B:86:0x028c  */
    /* JADX WARN: Code duplicated, block: B:91:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:94:0x02af  */
    /* JADX WARN: Code duplicated, block: B:95:0x02b1 A[ADDED_TO_REGION] */
    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map map) {
        String str;
        boolean z;
        Intent uri;
        ns nsVar;
        c.d.b.a.a.v.a.f fVar;
        String str2;
        Uri uriBuild;
        Uri.Builder builderScheme;
        ArrayList arrayList;
        Intent intentI0;
        Intent intentI1;
        ResolveInfo resolveInfoQ0;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ResolveInfo resolveInfoQ1;
        tr2 tr2Var = (tr2) obj;
        Boolean bool = Boolean.TRUE;
        ir irVar = (ir) tr2Var;
        boolean z2 = true;
        String strQ0 = b.v.c.q0((String) map.get("u"), irVar.getContext(), true);
        String str3 = (String) map.get("a");
        if (str3 == null) {
            str2 = "Action missing from an open GMSG.";
        } else {
            c.d.b.a.a.v.d dVar = this.f6625a;
            if (dVar != null && !dVar.a()) {
                this.f6625a.b(strQ0);
                return;
            }
            wf1 wf1VarX = irVar.x();
            zf1 zf1VarR = irVar.r();
            if (wf1VarX == null || zf1VarR == null) {
                str = "";
                z = false;
            } else {
                z = wf1VarX.d0;
                str = zf1VarR.f8746b;
            }
            if (!"expand".equalsIgnoreCase(str3)) {
                if ("webapp".equalsIgnoreCase(str3)) {
                    f(false);
                    ns nsVar2 = (ns) tr2Var;
                    if (strQ0 != null) {
                        nsVar2.E0("1".equals(map.get("custom_close")), b(map), strQ0);
                        return;
                    } else {
                        nsVar2.Z("1".equals(map.get("custom_close")), b(map), (String) map.get("html"), (String) map.get("baseurl"));
                        return;
                    }
                }
                if ("chrome_custom_tab".equalsIgnoreCase(str3)) {
                    Context context = irVar.getContext();
                    o2<Boolean> o2Var = w2.p2;
                    ct2 ct2Var = ct2.j;
                    if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                        if (!((Boolean) ct2Var.f.a(w2.v2)).booleanValue()) {
                            if (((Boolean) ct2Var.f.a(w2.t2)).booleanValue()) {
                                String str4 = (String) ct2Var.f.a(w2.u2);
                                if (!str4.isEmpty() && context != null) {
                                    String packageName = context.getPackageName();
                                    Iterator<String> it = ((zp1) bq1.a(new rp1(';')).b(str4)).iterator();
                                    while (true) {
                                        aq1 aq1Var = (aq1) it;
                                        if (aq1Var.hasNext()) {
                                            if (((String) aq1Var.next()).equals(packageName)) {
                                            }
                                        }
                                    }
                                }
                            }
                            f(true);
                            if (TextUtils.isEmpty(strQ0)) {
                                b.v.c.t1("Cannot open browser with null or empty url");
                                g(7);
                                return;
                            }
                            Uri uriD = d(c(irVar.getContext(), irVar.D(), Uri.parse(strQ0), irVar.J(), irVar.h()));
                            if (z && this.f != null && e(tr2Var, irVar.getContext(), uriD.toString(), str)) {
                                return;
                            }
                            this.g = new n8(this);
                            nsVar = (ns) tr2Var;
                            fVar = new c.d.b.a.a.v.a.f(null, uriD.toString(), null, null, null, null, null, null, new c.d.b.a.c.b(this.g), true);
                            nsVar.z0(fVar);
                            return;
                        }
                        b.v.c.w0("User opt out chrome custom tab.");
                    }
                }
                Intent intentC1 = null;
                if (!"app".equalsIgnoreCase(str3) || !"true".equalsIgnoreCase((String) map.get("system_browser"))) {
                    if (!"open_app".equalsIgnoreCase(str3)) {
                        f(true);
                        String str5 = (String) map.get("intent_url");
                        if (TextUtils.isEmpty(str5)) {
                            uri = null;
                        } else {
                            try {
                                uri = Intent.parseUri(str5, 0);
                            } catch (URISyntaxException e2) {
                                String strValueOf = String.valueOf(str5);
                                b.v.c.p1(strValueOf.length() != 0 ? "Error parsing the url: ".concat(strValueOf) : new String("Error parsing the url: "), e2);
                                uri = null;
                            }
                        }
                        if (uri != null && uri.getData() != null) {
                            Uri data = uri.getData();
                            if (!Uri.EMPTY.equals(data)) {
                                Uri uriD2 = d(c(irVar.getContext(), irVar.D(), data, irVar.J(), irVar.h()));
                                if (TextUtils.isEmpty(uri.getType())) {
                                    uri.setData(uriD2);
                                } else if (((Boolean) ct2.j.f.a(w2.K4)).booleanValue()) {
                                    uri.setDataAndType(uriD2, uri.getType());
                                } else {
                                    uri.setData(uriD2);
                                }
                            }
                        }
                        boolean z3 = ((Boolean) ct2.j.f.a(w2.V4)).booleanValue() && "intent_async".equalsIgnoreCase(str3) && map.containsKey("event_id");
                        HashMap map2 = new HashMap();
                        if (z3) {
                            this.g = new o8(map2, map, tr2Var);
                        }
                        if (uri == null) {
                            if (!TextUtils.isEmpty(strQ0)) {
                                strQ0 = d(c(irVar.getContext(), irVar.D(), Uri.parse(strQ0), irVar.J(), irVar.h())).toString();
                            }
                            if (!z || this.f == null || !e(tr2Var, irVar.getContext(), strQ0, str)) {
                                ((ns) tr2Var).z0(new c.d.b.a.a.v.a.f((String) map.get("i"), strQ0, (String) map.get("m"), (String) map.get("p"), (String) map.get("c"), (String) map.get("f"), (String) map.get("e"), this.g));
                                return;
                            } else if (!z3) {
                                return;
                            }
                        } else if (!z || this.f == null || !e(tr2Var, irVar.getContext(), uri.getData().toString(), str)) {
                            nsVar = (ns) tr2Var;
                            fVar = new c.d.b.a.a.v.a.f(uri, this.g);
                        } else if (!z3) {
                            return;
                        }
                        map2.put((String) map.get("event_id"), bool);
                        ((fa) tr2Var).c("openIntentAsync", map2);
                        return;
                    }
                    if (!((Boolean) ct2.j.f.a(w2.J4)).booleanValue()) {
                        return;
                    }
                    f(true);
                    String str6 = (String) map.get("p");
                    if (str6 == null) {
                        str2 = "Package name missing from open app action.";
                    } else {
                        if (z && this.f != null && e(tr2Var, irVar.getContext(), str6, str)) {
                            return;
                        }
                        PackageManager packageManager = irVar.getContext().getPackageManager();
                        if (packageManager == null) {
                            str2 = "Cannot get package manager from open app action.";
                        } else {
                            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str6);
                            if (launchIntentForPackage == null) {
                                return;
                            }
                            nsVar = (ns) tr2Var;
                            fVar = new c.d.b.a.a.v.a.f(launchIntentForPackage, this.g);
                        }
                    }
                    nsVar.z0(fVar);
                    return;
                }
                f(true);
                Context context2 = irVar.getContext();
                ga2 ga2VarD = irVar.D();
                View viewJ = irVar.J();
                ActivityManager activityManager = (ActivityManager) context2.getSystemService("activity");
                String str7 = (String) map.get("u");
                if (!TextUtils.isEmpty(str7)) {
                    Uri uriD3 = d(c(context2, ga2VarD, Uri.parse(str7), viewJ, null));
                    boolean z4 = Boolean.parseBoolean((String) map.get("use_first_package"));
                    boolean z5 = Boolean.parseBoolean((String) map.get("use_running_process"));
                    if (!Boolean.parseBoolean((String) map.get("use_custom_tabs"))) {
                        if (!((Boolean) ct2.j.f.a(w2.n2)).booleanValue()) {
                            z2 = false;
                        }
                    }
                    if ("http".equalsIgnoreCase(uriD3.getScheme())) {
                        builderScheme = uriD3.buildUpon().scheme("https");
                    } else {
                        if ("https".equalsIgnoreCase(uriD3.getScheme())) {
                            builderScheme = uriD3.buildUpon().scheme("http");
                        } else {
                            uriBuild = null;
                        }
                        arrayList = new ArrayList();
                        intentI0 = b.v.c.i0(uriD3, context2);
                        intentI1 = b.v.c.i0(uriBuild, context2);
                        if (z2) {
                            c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                            c.d.b.a.a.v.b.g1.G(context2, intentI0);
                            c.d.b.a.a.v.b.g1.G(context2, intentI1);
                        }
                        resolveInfoQ0 = b.v.c.Q0(intentI0, arrayList, context2, ga2VarD, viewJ);
                        if (resolveInfoQ0 != null) {
                            intentC1 = b.v.c.c1(intentI0, resolveInfoQ0, context2);
                        } else if (intentI1 == null && (resolveInfoQ1 = b.v.c.Q0(intentI1, new ArrayList(), context2, ga2VarD, viewJ)) != null) {
                            intentC1 = b.v.c.c1(intentI0, resolveInfoQ1, context2);
                            if (b.v.c.Q0(intentC1, new ArrayList(), context2, ga2VarD, viewJ) == null) {
                                if (arrayList.size() != 0) {
                                    intentC1 = intentI0;
                                } else if (!z5) {
                                    if (z4) {
                                        intentC1 = b.v.c.c1(intentI0, (ResolveInfo) arrayList.get(0), context2);
                                    } else {
                                        intentC1 = intentI0;
                                    }
                                } else if (z4) {
                                    intentC1 = b.v.c.c1(intentI0, (ResolveInfo) arrayList.get(0), context2);
                                } else {
                                    intentC1 = intentI0;
                                }
                            }
                        } else if (arrayList.size() != 0) {
                            intentC1 = intentI0;
                        } else if (!z5 && activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                            int size = arrayList.size();
                            int i = 0;
                            while (true) {
                                if (i < size) {
                                    ResolveInfo resolveInfo = (ResolveInfo) arrayList.get(i);
                                    Iterator<ActivityManager.RunningAppProcessInfo> it2 = runningAppProcesses.iterator();
                                    while (true) {
                                        int i2 = i + 1;
                                        if (!it2.hasNext()) {
                                            i = i2;
                                        } else if (it2.next().processName.equals(resolveInfo.activityInfo.packageName)) {
                                            intentC1 = b.v.c.c1(intentI0, resolveInfo, context2);
                                        }
                                    }
                                } else if (z4) {
                                    intentC1 = b.v.c.c1(intentI0, (ResolveInfo) arrayList.get(0), context2);
                                } else {
                                    intentC1 = intentI0;
                                }
                            }
                        } else if (z4) {
                            intentC1 = b.v.c.c1(intentI0, (ResolveInfo) arrayList.get(0), context2);
                        } else {
                            intentC1 = intentI0;
                        }
                    }
                    uriBuild = builderScheme.build();
                    arrayList = new ArrayList();
                    intentI0 = b.v.c.i0(uriD3, context2);
                    intentI1 = b.v.c.i0(uriBuild, context2);
                    if (z2) {
                        c.d.b.a.a.v.b.g1 g1Var2 = c.d.b.a.a.v.u.B.f3184c;
                        c.d.b.a.a.v.b.g1.G(context2, intentI0);
                        c.d.b.a.a.v.b.g1.G(context2, intentI1);
                    }
                    resolveInfoQ0 = b.v.c.Q0(intentI0, arrayList, context2, ga2VarD, viewJ);
                    if (resolveInfoQ0 != null) {
                        intentC1 = b.v.c.c1(intentI0, resolveInfoQ0, context2);
                    } else if (intentI1 == null) {
                        if (arrayList.size() != 0) {
                            intentC1 = intentI0;
                        } else if (!z5) {
                            if (z4) {
                                intentC1 = b.v.c.c1(intentI0, (ResolveInfo) arrayList.get(0), context2);
                            } else {
                                intentC1 = intentI0;
                            }
                        } else if (z4) {
                            intentC1 = b.v.c.c1(intentI0, (ResolveInfo) arrayList.get(0), context2);
                        } else {
                            intentC1 = intentI0;
                        }
                    } else if (arrayList.size() != 0) {
                        intentC1 = intentI0;
                    } else if (!z5) {
                        if (z4) {
                            intentC1 = b.v.c.c1(intentI0, (ResolveInfo) arrayList.get(0), context2);
                        } else {
                            intentC1 = intentI0;
                        }
                    } else if (z4) {
                        intentC1 = b.v.c.c1(intentI0, (ResolveInfo) arrayList.get(0), context2);
                    } else {
                        intentC1 = intentI0;
                    }
                }
                if (!z || this.f == null || intentC1 == null || !e(tr2Var, irVar.getContext(), intentC1.getData().toString(), str)) {
                    try {
                        ((ns) tr2Var).z0(new c.d.b.a.a.v.a.f(intentC1, this.g));
                        return;
                    } catch (ActivityNotFoundException e3) {
                        b.v.c.t1(e3.getMessage());
                        return;
                    }
                }
                return;
            }
            if (!irVar.M()) {
                f(false);
                ((ns) tr2Var).N0("1".equals(map.get("custom_close")), b(map));
                return;
            }
            str2 = "Cannot expand WebView that is already expanded.";
        }
        b.v.c.t1(str2);
    }

    public final boolean e(T t, Context context, String str, final String str2) {
        String str3;
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        c.d.b.a.a.v.b.g1 g1Var = uVar.f3184c;
        boolean zF = c.d.b.a.a.v.b.g1.f(context);
        c.d.b.a.a.v.b.g0 g0VarB = c.d.b.a.a.v.b.g1.b(context);
        xm0 xm0Var = this.f6626b;
        if (xm0Var != null) {
            dv0.E3(context, xm0Var, this.f6627c, this.f, str2, "offline_open");
        }
        T t2 = t;
        boolean z = t2.q().d() && t2.h() == null;
        if (zF) {
            final uu0 uu0Var = this.f;
            final sm smVar = this.f6628d;
            uu0Var.a(new gj1(uu0Var, smVar, str2) { // from class: c.d.b.a.e.a.qu0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final uu0 f6951a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final sm f6952b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final String f6953c;

                {
                    this.f6951a = uu0Var;
                    this.f6952b = smVar;
                    this.f6953c = str2;
                }

                @Override // c.d.b.a.e.a.gj1
                public final Object a(Object obj) {
                    uu0 uu0Var2 = this.f6951a;
                    sm smVar2 = this.f6952b;
                    uu0Var2.f7793c.execute(new pu0((SQLiteDatabase) obj, this.f6953c, smVar2));
                    return null;
                }
            });
            return false;
        }
        if (new b.i.b.j(context).a() && g0VarB != null && !z) {
            if (((Boolean) ct2.j.f.a(w2.R4)).booleanValue()) {
                if (t2.q().d()) {
                    dv0.D3(t2.h(), null, g0VarB, this.f, this.f6626b, this.f6627c, str2, str);
                } else {
                    t.b(g0VarB, this.f, this.f6626b, this.f6627c, str2, str, uVar.f3186e.h());
                }
                xm0 xm0Var2 = this.f6626b;
                if (xm0Var2 != null) {
                    dv0.E3(context, xm0Var2, this.f6627c, this.f, str2, "dialog_impression");
                }
                t.z();
                return true;
            }
        }
        uu0 uu0Var2 = this.f;
        uu0Var2.a(new ru0(uu0Var2, str2));
        if (this.f6626b != null) {
            HashMap map = new HashMap();
            if (!new b.i.b.j(context).a()) {
                str3 = "notifications_disabled";
            } else if (g0VarB == null) {
                str3 = "work_manager_unavailable";
            } else {
                if (((Boolean) ct2.j.f.a(w2.R4)).booleanValue()) {
                    if (z) {
                        str3 = "fullscreen_no_activity";
                    }
                    dv0.F3(context, this.f6626b, this.f6627c, this.f, str2, "dialog_not_shown", map);
                } else {
                    str3 = "notification_flow_disabled";
                }
            }
            map.put("dialog_not_shown_reason", str3);
            dv0.F3(context, this.f6626b, this.f6627c, this.f, str2, "dialog_not_shown", map);
        }
        return false;
    }

    public final void f(boolean z) {
        of ofVar = this.f6629e;
        if (ofVar != null) {
            ofVar.f(z);
        }
    }

    public final void g(int i) {
        if (this.f6626b == null) {
            return;
        }
        if (((Boolean) ct2.j.f.a(w2.Z4)).booleanValue()) {
            mk1 mk1Var = this.f6627c;
            lk1 lk1VarA = lk1.a("cct_action");
            lk1VarA.f5877a.put("cct_open_status", b.v.c.p0(i));
            mk1Var.b(lk1VarA);
            return;
        }
        wm0 wm0VarA = this.f6626b.a();
        wm0VarA.f8189a.put("action", "cct_action");
        wm0VarA.f8189a.put("cct_open_status", b.v.c.p0(i));
        wm0VarA.b();
    }
}
