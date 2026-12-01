package c.d.b.a.e.a;

import android.os.Build;
import android.webkit.WebView;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pm1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6709b = System.nanoTime();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6710c = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kn1 f6708a = new kn1(null);

    public void a() {
    }

    public void b() {
        this.f6708a.clear();
    }

    public final WebView c() {
        return this.f6708a.get();
    }

    public void d(ql1 ql1Var, ol1 ol1Var) {
        e(ql1Var, ol1Var, null);
    }

    public final void e(ql1 ql1Var, ol1 ol1Var, JSONObject jSONObject) {
        String str = ql1Var.g;
        JSONObject jSONObject2 = new JSONObject();
        tm1.b(jSONObject2, "environment", "app");
        tm1.b(jSONObject2, "adSessionType", ol1Var.g);
        JSONObject jSONObject3 = new JSONObject();
        String str2 = Build.MANUFACTURER;
        String str3 = Build.MODEL;
        tm1.b(jSONObject3, "deviceType", c.a.a.a.a.g(new StringBuilder(String.valueOf(str2).length() + 2 + String.valueOf(str3).length()), str2, "; ", str3));
        tm1.b(jSONObject3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        tm1.b(jSONObject3, "os", "Android");
        tm1.b(jSONObject2, "deviceInfo", jSONObject3);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        tm1.b(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        tm1.b(jSONObject4, "partnerName", ol1Var.f6500a.f7966a);
        tm1.b(jSONObject4, "partnerVersion", ol1Var.f6500a.f7967b);
        tm1.b(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        tm1.b(jSONObject5, "libraryVersion", "1.3.3-google_20200416");
        tm1.b(jSONObject5, "appId", fm1.f4593b.f4594a.getApplicationContext().getPackageName());
        tm1.b(jSONObject2, "app", jSONObject5);
        String str4 = ol1Var.f;
        if (str4 != null) {
            tm1.b(jSONObject2, "contentUrl", str4);
        }
        tm1.b(jSONObject2, "customReferenceData", ol1Var.f6504e);
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = Collections.unmodifiableList(ol1Var.f6502c).iterator();
        if (it.hasNext()) {
            throw null;
        }
        hm1.a(c(), "startSession", str, jSONObject2, jSONObject6, jSONObject);
    }

    public final void f(float f) {
        hm1.a(c(), "setDeviceVolume", Float.valueOf(f));
    }
}
