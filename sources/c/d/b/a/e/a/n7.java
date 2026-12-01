package c.d.b.a.e.a;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n7 implements f8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f8 f6206a = new n7();

    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map map) {
        ks ksVar = (ks) obj;
        f8<ir> f8Var = e8.f4270a;
        String str = (String) map.get("urls");
        if (TextUtils.isEmpty(str)) {
            b.v.c.t1("URLs missing in canOpenURLs GMSG.");
            return;
        }
        String[] strArrSplit = str.split(",");
        HashMap map2 = new HashMap();
        PackageManager packageManager = ksVar.getContext().getPackageManager();
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split(";", 2);
            boolean z = true;
            if (packageManager.resolveActivity(new Intent(strArrSplit2.length > 1 ? strArrSplit2[1].trim() : "android.intent.action.VIEW", Uri.parse(strArrSplit2[0].trim())), 65536) == null) {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            map2.put(str2, boolValueOf);
            String strValueOf = String.valueOf(boolValueOf);
            StringBuilder sb = new StringBuilder(str2.length() + 14 + strValueOf.length());
            sb.append("/canOpenURLs;");
            sb.append(str2);
            sb.append(";");
            sb.append(strValueOf);
            b.v.c.w0(sb.toString());
        }
        ((fa) ksVar).c("openableURLs", map2);
    }
}
