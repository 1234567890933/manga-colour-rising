package c.d.b.a.a.v.b;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.WebResourceResponse;
import c.d.b.a.e.a.am;
import c.d.b.a.e.a.ih;
import c.d.b.a.e.a.ir;
import c.d.b.a.e.a.ms;
import c.d.b.a.e.a.pr;
import c.d.b.a.e.a.yn2;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
public class m1 extends l1 {
    @Override // c.d.b.a.a.v.b.d
    public final CookieManager k(Context context) {
        if (!d.r()) {
            try {
                return CookieManager.getInstance();
            } catch (Throwable th) {
                b.v.c.p1("Failed to obtain CookieManager.", th);
                am amVar = c.d.b.a.a.v.u.B.g;
                ih.c(amVar.f3527e, amVar.f).a(th, "ApiLevelUtil.getCookieManager");
            }
        }
        return null;
    }

    @Override // c.d.b.a.a.v.b.d
    public final pr l(ir irVar, yn2 yn2Var, boolean z) {
        return new ms(irVar, yn2Var, z);
    }

    @Override // c.d.b.a.a.v.b.d
    public final int m() {
        return R.style.Theme.Material.Dialog.Alert;
    }

    @Override // c.d.b.a.a.v.b.d
    public final WebResourceResponse n(String str, String str2, int i, String str3, Map<String, String> map, InputStream inputStream) {
        return new WebResourceResponse(str, str2, i, str3, map, inputStream);
    }
}
