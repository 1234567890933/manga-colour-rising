package c.d.b.a.f.b;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import c.d.b.a.e.a.wh1;
import c.d.b.a.e.d.kb;
import c.d.b.a.e.d.nb;
import com.google.android.gms.common.api.Status;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public final class p3 extends c5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9658e;
    public String f;
    public long g;
    public long h;
    public List<String> i;
    public int j;
    public String k;
    public String l;
    public String m;

    public p3(w4 w4Var, long j) {
        super(w4Var);
        this.h = j;
    }

    @Override // c.d.b.a.f.b.c5
    public final boolean v() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0260  */
    /* JADX WARN: Code duplicated, block: B:119:0x026c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0274  */
    /* JADX WARN: Code duplicated, block: B:127:0x0291  */
    /* JADX WARN: Code duplicated, block: B:128:0x0292 A[Catch: NotFoundException -> 0x0297, TRY_LEAVE, TryCatch #0 {NotFoundException -> 0x0297, blocks: (B:125:0x027f, B:128:0x0292), top: B:152:0x027f }] */
    /* JADX WARN: Code duplicated, block: B:133:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:135:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:136:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:139:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:143:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:145:0x02da  */
    /* JADX WARN: Code duplicated, block: B:147:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:152:0x027f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x02d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:? A[LOOP:0: B:137:0x02bb->B:164:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x0149  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    public final void w() {
        Status status;
        ?? r2;
        ?? r0;
        c cVar;
        Bundle bundleC;
        Integer numValueOf;
        String[] stringArray;
        Iterator<String> it;
        String string;
        u3 u3Var;
        String str;
        String installerPackageName = "unknown";
        String str2 = "Unknown";
        String string2 = "Unknown";
        String packageName = this.f9757a.f9794a.getPackageName();
        PackageManager packageManager = this.f9757a.f9794a.getPackageManager();
        int i = Integer.MIN_VALUE;
        if (packageManager == null) {
            l().f.b("PackageManager is null, app identity information might be inaccurate. appId", s3.s(packageName));
        } else {
            try {
                installerPackageName = packageManager.getInstallerPackageName(packageName);
            } catch (IllegalArgumentException unused) {
                l().f.b("Error retrieving app installer package name. appId", s3.s(packageName));
            }
            if (installerPackageName == null) {
                installerPackageName = "manual_install";
            } else if ("com.android.vending".equals(installerPackageName)) {
                installerPackageName = "";
            }
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(this.f9757a.f9794a.getPackageName(), 0);
                if (packageInfo != null) {
                    CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                    string2 = TextUtils.isEmpty(applicationLabel) ? "Unknown" : applicationLabel.toString();
                    str2 = packageInfo.versionName;
                    i = packageInfo.versionCode;
                }
            } catch (PackageManager.NameNotFoundException unused2) {
                l().f.c("Error retrieving package info. appId, appName", s3.s(packageName), string2);
            }
        }
        this.f9656c = packageName;
        this.f = installerPackageName;
        this.f9657d = str2;
        this.f9658e = i;
        this.g = 0L;
        Context context = this.f9757a.f9794a;
        Object obj = c.d.b.a.b.h.a.b.f3283d;
        b.v.c.h(context, "Context must not be null.");
        synchronized (c.d.b.a.b.h.a.b.f3283d) {
            if (c.d.b.a.b.h.a.b.f3284e == null) {
                c.d.b.a.b.h.a.b.f3284e = new c.d.b.a.b.h.a.b(context);
            }
            status = c.d.b.a.b.h.a.b.f3284e.f3286b;
        }
        boolean z = true;
        if (status == null) {
            r2 = false;
        } else {
            if ((status.f10649c <= 0) == true) {
                r2 = true;
            } else {
                r2 = false;
            }
        }
        ?? r6 = !TextUtils.isEmpty(this.f9757a.f9795b) && "am".equals(this.f9757a.f9796c);
        ?? r3 = r2 | r6;
        if (r3 == false) {
            if (status == null) {
                l().g.a("GoogleService failed to initialize (no status)");
            } else {
                l().g.c("GoogleService failed to initialize, status", Integer.valueOf(status.f10649c), status.f10650d);
            }
        }
        if (r3 == true) {
            int iE = this.f9757a.e();
            s3 s3VarL = l();
            switch (iE) {
                case 0:
                    u3Var = s3VarL.n;
                    str = "App measurement collection enabled";
                    break;
                case 1:
                    u3Var = s3VarL.l;
                    str = "App measurement deactivated via the manifest";
                    break;
                case 2:
                    u3Var = s3VarL.n;
                    str = "App measurement deactivated via the init parameters";
                    break;
                case 3:
                    u3Var = s3VarL.l;
                    str = "App measurement disabled by setAnalyticsCollectionEnabled(false)";
                    break;
                case 4:
                    u3Var = s3VarL.l;
                    str = "App measurement disabled via the manifest";
                    break;
                case 5:
                    u3Var = s3VarL.n;
                    str = "App measurement disabled via the init parameters";
                    break;
                case 6:
                    u3Var = s3VarL.k;
                    str = "App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics";
                    break;
                case 7:
                    u3Var = s3VarL.l;
                    str = "App measurement disabled via the global data collection setting";
                    break;
                case 8:
                    u3Var = s3VarL.l;
                    str = "App measurement disabled due to denied storage consent";
                    break;
                default:
                    s3VarL.l.a("App measurement disabled");
                    u3Var = l().g;
                    str = "Invalid scion state in identity";
                    break;
            }
            u3Var.a(str);
            if (iE == 0) {
                r0 = true;
            } else {
                r0 = false;
            }
        } else {
            r0 = false;
        }
        this.k = "";
        this.l = "";
        this.m = "";
        if (r6 != false) {
            this.l = this.f9757a.f9795b;
        }
        List<String> listAsList = null;
        try {
            String strC = (((nb) kb.f9041c.zza()).zza() && this.f9757a.g.j(r.C0)) ? wh1.C(this.f9757a.f9794a, "google_app_id") : c.d.b.a.b.h.a.b.a("getGoogleAppId").f3285a;
            this.k = TextUtils.isEmpty(strC) ? "" : strC;
            if (!c.d.b.a.e.d.fa.a() || !this.f9757a.g.j(r.j0)) {
                if (!TextUtils.isEmpty(strC)) {
                    Context context2 = this.f9757a.f9794a;
                    Objects.requireNonNull(context2, "null reference");
                    Resources resources = context2.getResources();
                    int identifier = resources.getIdentifier("admob_app_id", "string", resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
                    string = identifier == 0 ? null : resources.getString(identifier);
                    this.l = string;
                }
                this.i = null;
                cVar = this.f9757a.g;
                Objects.requireNonNull(cVar);
                b.v.c.f("analytics.safelisted_events");
                bundleC = cVar.C();
                if (bundleC != null) {
                    if (bundleC.containsKey("analytics.safelisted_events")) {
                        numValueOf = Integer.valueOf(bundleC.getInt("analytics.safelisted_events"));
                    }
                    if (numValueOf != null) {
                        try {
                            stringArray = cVar.f9757a.f9794a.getResources().getStringArray(numValueOf.intValue());
                            if (stringArray == null) {
                                listAsList = Arrays.asList(stringArray);
                            }
                        } catch (Resources.NotFoundException e2) {
                            cVar.l().f.b("Failed to load string array from metadata: resource not found", e2);
                        }
                    }
                    if (listAsList != null) {
                        if (listAsList.size() == 0) {
                            l().k.a("Safelisted event list is empty. Ignoring");
                        } else {
                            it = listAsList.iterator();
                            while (it.hasNext()) {
                                if (!f().m0("safelisted event", it.next())) {
                                }
                            }
                        }
                        z = false;
                    }
                    if (z) {
                        this.i = listAsList;
                    }
                    if (packageManager != null) {
                        this.j = b.v.c.J(this.f9757a.f9794a) ? 1 : 0;
                    } else {
                        this.j = 0;
                    }
                }
                cVar.l().f.a("Failed to load metadata: Metadata bundle is null");
                numValueOf = null;
                if (numValueOf != null) {
                    stringArray = cVar.f9757a.f9794a.getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        listAsList = Arrays.asList(stringArray);
                    }
                }
                if (listAsList != null) {
                    if (listAsList.size() == 0) {
                        l().k.a("Safelisted event list is empty. Ignoring");
                    } else {
                        it = listAsList.iterator();
                        while (it.hasNext()) {
                            if (!f().m0("safelisted event", it.next())) {
                            }
                        }
                    }
                    z = false;
                }
                if (z) {
                    this.i = listAsList;
                }
                if (packageManager != null) {
                    this.j = b.v.c.J(this.f9757a.f9794a) ? 1 : 0;
                } else {
                    this.j = 0;
                }
            }
            Context context3 = this.f9757a.f9794a;
            Objects.requireNonNull(context3, "null reference");
            Resources resources2 = context3.getResources();
            String resourcePackageName = resources2.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
            int identifier2 = resources2.getIdentifier("ga_app_id", "string", resourcePackageName);
            String string3 = identifier2 == 0 ? null : resources2.getString(identifier2);
            this.m = TextUtils.isEmpty(string3) ? "" : string3;
            if (!TextUtils.isEmpty(strC) || !TextUtils.isEmpty(string3)) {
                int identifier3 = resources2.getIdentifier("admob_app_id", "string", resourcePackageName);
                if (identifier3 != 0) {
                    string = resources2.getString(identifier3);
                }
                this.l = string;
            }
            this.i = null;
            cVar = this.f9757a.g;
            Objects.requireNonNull(cVar);
            b.v.c.f("analytics.safelisted_events");
            bundleC = cVar.C();
            if (bundleC != null) {
                if (bundleC.containsKey("analytics.safelisted_events")) {
                    numValueOf = Integer.valueOf(bundleC.getInt("analytics.safelisted_events"));
                }
                if (numValueOf != null) {
                    stringArray = cVar.f9757a.f9794a.getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        listAsList = Arrays.asList(stringArray);
                    }
                }
                if (listAsList != null) {
                    if (listAsList.size() == 0) {
                        l().k.a("Safelisted event list is empty. Ignoring");
                    } else {
                        it = listAsList.iterator();
                        while (it.hasNext()) {
                            if (!f().m0("safelisted event", it.next())) {
                            }
                        }
                    }
                    z = false;
                }
                if (z) {
                    this.i = listAsList;
                }
                if (packageManager != null) {
                    this.j = b.v.c.J(this.f9757a.f9794a) ? 1 : 0;
                } else {
                    this.j = 0;
                }
            }
            cVar.l().f.a("Failed to load metadata: Metadata bundle is null");
            numValueOf = null;
            if (numValueOf != null) {
                stringArray = cVar.f9757a.f9794a.getResources().getStringArray(numValueOf.intValue());
                if (stringArray == null) {
                    listAsList = Arrays.asList(stringArray);
                }
            }
            if (listAsList != null) {
                if (listAsList.size() == 0) {
                    l().k.a("Safelisted event list is empty. Ignoring");
                } else {
                    it = listAsList.iterator();
                    while (it.hasNext()) {
                        if (!f().m0("safelisted event", it.next())) {
                        }
                    }
                }
                z = false;
            }
            if (z) {
                this.i = listAsList;
            }
            if (packageManager != null) {
                this.j = b.v.c.J(this.f9757a.f9794a) ? 1 : 0;
            } else {
                this.j = 0;
            }
            if (r0 != false) {
                l().n.c("App measurement enabled for app package, google app id", this.f9656c, TextUtils.isEmpty(this.k) ? this.l : this.k);
            }
        } catch (IllegalStateException e3) {
            l().f.c("Fetching Google App Id failed with exception. appId", s3.s(packageName), e3);
        }
        this.i = null;
        cVar = this.f9757a.g;
        Objects.requireNonNull(cVar);
        b.v.c.f("analytics.safelisted_events");
        bundleC = cVar.C();
        if (bundleC != null) {
            if (bundleC.containsKey("analytics.safelisted_events")) {
                numValueOf = Integer.valueOf(bundleC.getInt("analytics.safelisted_events"));
            }
            if (numValueOf != null) {
                stringArray = cVar.f9757a.f9794a.getResources().getStringArray(numValueOf.intValue());
                if (stringArray == null) {
                    listAsList = Arrays.asList(stringArray);
                }
            }
            if (listAsList != null) {
                if (listAsList.size() == 0) {
                    l().k.a("Safelisted event list is empty. Ignoring");
                } else {
                    it = listAsList.iterator();
                    while (it.hasNext()) {
                        if (!f().m0("safelisted event", it.next())) {
                        }
                    }
                }
                z = false;
            }
            if (z) {
                this.i = listAsList;
            }
            if (packageManager != null) {
                this.j = b.v.c.J(this.f9757a.f9794a) ? 1 : 0;
            } else {
                this.j = 0;
            }
        }
        cVar.l().f.a("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf != null) {
            stringArray = cVar.f9757a.f9794a.getResources().getStringArray(numValueOf.intValue());
            if (stringArray == null) {
                listAsList = Arrays.asList(stringArray);
            }
        }
        if (listAsList != null) {
            if (listAsList.size() == 0) {
                l().k.a("Safelisted event list is empty. Ignoring");
            } else {
                it = listAsList.iterator();
                while (it.hasNext()) {
                    if (!f().m0("safelisted event", it.next())) {
                    }
                }
            }
            z = false;
        }
        if (z) {
            this.i = listAsList;
        }
        if (packageManager != null) {
            this.j = b.v.c.J(this.f9757a.f9794a) ? 1 : 0;
        } else {
            this.j = 0;
        }
    }
}
