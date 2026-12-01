package c.d.b.a.f.b;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f9523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f9525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f4 f9526e;

    public k4(f4 f4Var, String str) {
        this.f9526e = f4Var;
        b.v.c.f(str);
        this.f9522a = str;
        this.f9523b = new Bundle();
    }

    public final Bundle a() {
        if (!this.f9524c) {
            this.f9524c = true;
            String string = this.f9526e.w().getString(this.f9522a, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            byte b2 = -1;
                            int iHashCode = string3.hashCode();
                            if (iHashCode != 100) {
                                if (iHashCode != 108) {
                                    if (iHashCode == 115 && string3.equals("s")) {
                                        b2 = 0;
                                    }
                                } else if (string3.equals("l")) {
                                    b2 = 2;
                                }
                            } else if (string3.equals("d")) {
                                b2 = 1;
                            }
                            if (b2 == 0) {
                                bundle.putString(string2, jSONObject.getString("v"));
                            } else if (b2 == 1) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else if (b2 != 2) {
                                this.f9526e.l().f.b("Unrecognized persisted bundle type. Type", string3);
                            } else {
                                bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            this.f9526e.l().f.a("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.f9525d = bundle;
                } catch (JSONException unused2) {
                    this.f9526e.l().f.a("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (this.f9525d == null) {
                this.f9525d = this.f9523b;
            }
        }
        return this.f9525d;
    }

    public final void b(Bundle bundle) {
        String str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        SharedPreferences.Editor editorEdit = this.f9526e.w().edit();
        if (bundle.size() == 0) {
            editorEdit.remove(this.f9522a);
        } else {
            String str2 = this.f9522a;
            JSONArray jSONArray = new JSONArray();
            for (String str3 : bundle.keySet()) {
                Object obj = bundle.get(str3);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str3);
                        jSONObject.put("v", String.valueOf(obj));
                        if (obj instanceof String) {
                            str = "s";
                        } else if (obj instanceof Long) {
                            str = "l";
                        } else if (obj instanceof Double) {
                            str = "d";
                        } else {
                            this.f9526e.l().f.b("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                        }
                        jSONObject.put("t", str);
                        jSONArray.put(jSONObject);
                    } catch (JSONException e2) {
                        this.f9526e.l().f.b("Cannot serialize bundle value to SharedPreferences", e2);
                    }
                }
            }
            editorEdit.putString(str2, jSONArray.toString());
        }
        editorEdit.apply();
        this.f9525d = bundle;
    }
}
