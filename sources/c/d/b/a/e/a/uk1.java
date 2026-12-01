package c.d.b.a.e.a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class uk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7723c;

    public uk1(Context context, tm tmVar) {
        this.f7721a = context;
        this.f7722b = context.getPackageName();
        this.f7723c = tmVar.f7519b;
    }

    public final void a(Map<String, String> map) {
        map.put("s", "gmob_sdk");
        map.put("v", "3");
        map.put("os", Build.VERSION.RELEASE);
        map.put("api_v", Build.VERSION.SDK);
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        c.d.b.a.a.v.b.g1 g1Var = uVar.f3184c;
        map.put("device", c.d.b.a.a.v.b.g1.J());
        map.put("app", this.f7722b);
        c.d.b.a.a.v.b.g1 g1Var2 = uVar.f3184c;
        map.put("is_lite_sdk", true != c.d.b.a.a.v.b.g1.e(this.f7721a) ? "0" : "1");
        List<String> listC = w2.c();
        if (((Boolean) ct2.j.f.a(w2.m4)).booleanValue()) {
            ((ArrayList) listC).addAll(((c.d.b.a.a.v.b.y0) uVar.g.e()).p().i);
        }
        map.put("e", TextUtils.join(",", listC));
        map.put("sdkVersion", this.f7723c);
    }
}
