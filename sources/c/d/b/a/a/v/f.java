package c.d.b.a.a.v;

import android.content.SharedPreferences;
import c.d.b.a.a.v.b.y0;
import c.d.b.a.e.a.ct1;
import c.d.b.a.e.a.hu0;
import c.d.b.a.e.a.is1;
import c.d.b.a.e.a.wl;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements is1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final is1 f3155a = new f();

    @Override // c.d.b.a.e.a.is1
    public final ct1 a(Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject.optBoolean("isSuccessful", false)) {
            String string = jSONObject.getString("appSettingsJson");
            u uVar = u.B;
            y0 y0Var = (y0) uVar.g.e();
            y0Var.a();
            synchronized (y0Var.f3142a) {
                long jA = uVar.j.a();
                if (string == null || string.equals(y0Var.l.f8183e)) {
                    y0Var.l.f = jA;
                } else {
                    y0Var.l = new wl(string, jA);
                    SharedPreferences.Editor editor = y0Var.g;
                    if (editor != null) {
                        editor.putString("app_settings_json", string);
                        y0Var.g.putLong("app_settings_last_update_ms", jA);
                        y0Var.g.apply();
                    }
                    y0Var.b();
                    Iterator<Runnable> it = y0Var.f3144c.iterator();
                    while (it.hasNext()) {
                        it.next().run();
                    }
                }
            }
        }
        return hu0.a(null);
    }
}
