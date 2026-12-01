package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o7 implements f8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f8 f6420a = new o7();

    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map map) {
        ks ksVar = (ks) obj;
        f8<ir> f8Var = e8.f4270a;
        if (!((Boolean) ct2.j.f.a(w2.J4)).booleanValue()) {
            b.v.c.t1("canOpenAppGmsgHandler disabled.");
            return;
        }
        String str = (String) map.get("package_name");
        if (TextUtils.isEmpty(str)) {
            b.v.c.t1("Package name missing in canOpenApp GMSG.");
            return;
        }
        HashMap map2 = new HashMap();
        Boolean boolValueOf = Boolean.valueOf(ksVar.getContext().getPackageManager().getLaunchIntentForPackage(str) != null);
        map2.put(str, boolValueOf);
        String strValueOf = String.valueOf(boolValueOf);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 13 + strValueOf.length());
        sb.append("/canOpenApp;");
        sb.append(str);
        sb.append(";");
        sb.append(strValueOf);
        b.v.c.w0(sb.toString());
        ((fa) ksVar).c("openableApp", map2);
    }
}
