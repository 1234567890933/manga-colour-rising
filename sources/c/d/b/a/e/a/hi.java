package c.d.b.a.e.a;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class hi extends ii {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5004a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f5006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ec<JSONObject, JSONObject> f5007d;

    public hi(Context context, ec<JSONObject, JSONObject> ecVar) {
        this.f5005b = context.getApplicationContext();
        this.f5007d = ecVar;
    }

    public static JSONObject a(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("js", tm.t().f7519b);
            jSONObject.put("mf", h4.f4917a.d());
            jSONObject.put("cl", "366527430");
            jSONObject.put("rapid_rc", "dev");
            jSONObject.put("rapid_rollup", "HEAD");
            jSONObject.put("admob_module_version", 12451000);
            jSONObject.put("dynamite_local_version", ModuleDescriptor.MODULE_VERSION);
            jSONObject.put("dynamite_version", DynamiteModule.b(context, ModuleDescriptor.MODULE_ID));
            jSONObject.put("container_version", 12451000);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
