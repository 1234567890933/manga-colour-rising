package c.d.b.a.e.a;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import java.net.URISyntaxException;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p7 implements f8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f8 f6617a = new p7();

    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map map) {
        fa faVar;
        JSONObject jSONObject;
        String str;
        Intent uri;
        ks ksVar = (ks) obj;
        f8<ir> f8Var = e8.f4270a;
        PackageManager packageManager = ksVar.getContext().getPackageManager();
        try {
            try {
                JSONArray jSONArray = new JSONObject((String) map.get("data")).getJSONArray("intents");
                JSONObject jSONObject2 = new JSONObject();
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                        String strOptString = jSONObject3.optString("id");
                        String strOptString2 = jSONObject3.optString("u");
                        String strOptString3 = jSONObject3.optString("i");
                        String strOptString4 = jSONObject3.optString("m");
                        String strOptString5 = jSONObject3.optString("p");
                        String strOptString6 = jSONObject3.optString("c");
                        String strOptString7 = jSONObject3.optString("intent_url");
                        if (TextUtils.isEmpty(strOptString7)) {
                            uri = null;
                        } else {
                            try {
                                uri = Intent.parseUri(strOptString7, 0);
                            } catch (URISyntaxException e2) {
                                String strValueOf = String.valueOf(strOptString7);
                                b.v.c.p1(strValueOf.length() != 0 ? "Error parsing the url: ".concat(strValueOf) : new String("Error parsing the url: "), e2);
                                uri = null;
                            }
                        }
                        if (uri == null) {
                            uri = new Intent();
                            if (!TextUtils.isEmpty(strOptString2)) {
                                uri.setData(Uri.parse(strOptString2));
                            }
                            if (!TextUtils.isEmpty(strOptString3)) {
                                uri.setAction(strOptString3);
                            }
                            if (!TextUtils.isEmpty(strOptString4)) {
                                uri.setType(strOptString4);
                            }
                            if (!TextUtils.isEmpty(strOptString5)) {
                                uri.setPackage(strOptString5);
                            }
                            if (!TextUtils.isEmpty(strOptString6)) {
                                String[] strArrSplit = strOptString6.split("/", 2);
                                if (strArrSplit.length == 2) {
                                    uri.setComponent(new ComponentName(strArrSplit[0], strArrSplit[1]));
                                }
                            }
                        }
                        try {
                            jSONObject2.put(strOptString, packageManager.resolveActivity(uri, 65536) != null);
                        } catch (JSONException e3) {
                            e = e3;
                            str = "Error constructing openable urls response.";
                            b.v.c.p1(str, e);
                        }
                    } catch (JSONException e4) {
                        e = e4;
                        str = "Error parsing the intent data.";
                    }
                }
                ((fa) ksVar).h0("openableIntents", jSONObject2);
            } catch (JSONException unused) {
                faVar = (fa) ksVar;
                jSONObject = new JSONObject();
                faVar.h0("openableIntents", jSONObject);
            }
        } catch (JSONException unused2) {
            faVar = (fa) ksVar;
            jSONObject = new JSONObject();
        }
    }
}
