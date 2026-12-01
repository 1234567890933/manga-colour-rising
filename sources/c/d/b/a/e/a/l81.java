package c.d.b.a.e.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class l81 implements o81<n81<Bundle>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f5786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5787b;

    public l81(dt1 dt1Var, Context context) {
        this.f5786a = dt1Var;
        this.f5787b = context;
    }

    public static Bundle a(Context context, JSONArray jSONArray) {
        int i;
        SharedPreferences sharedPreferences;
        String str;
        Bundle bundle = new Bundle();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
            String strOptString = jSONObjectOptJSONObject.optString("bk");
            String strOptString2 = jSONObjectOptJSONObject.optString("sk");
            int iOptInt = jSONObjectOptJSONObject.optInt("type", -1);
            if (iOptInt == 0) {
                i = 1;
            } else if (iOptInt != 1) {
                i = iOptInt != 2 ? 0 : 3;
            } else {
                i = 2;
            }
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && i != 0) {
                String[] strArrSplit = strOptString2.split("/");
                int length = strArrSplit.length;
                Object obj = null;
                if (length <= 2 && length != 0) {
                    if (length == 1) {
                        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                        str = strArrSplit[0];
                    } else {
                        sharedPreferences = context.getSharedPreferences(strArrSplit[0], 0);
                        str = strArrSplit[1];
                    }
                    obj = sharedPreferences.getAll().get(str);
                }
                if (obj != null) {
                    int i3 = i - 1;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (obj instanceof Boolean) {
                                bundle.putBoolean(strOptString, ((Boolean) obj).booleanValue());
                            }
                        } else if (obj instanceof Integer) {
                            bundle.putInt(strOptString, ((Integer) obj).intValue());
                        } else if (obj instanceof Long) {
                            bundle.putLong(strOptString, ((Long) obj).longValue());
                        } else if (obj instanceof Float) {
                            bundle.putFloat(strOptString, ((Float) obj).floatValue());
                        }
                    } else if (obj instanceof String) {
                        bundle.putString(strOptString, (String) obj);
                    }
                }
            }
        }
        return bundle;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<n81<Bundle>> zza() {
        return this.f5786a.d(new Callable(this) { // from class: c.d.b.a.e.a.j81

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final l81 f5340a;

            {
                this.f5340a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                l81 l81Var = this.f5340a;
                Objects.requireNonNull(l81Var);
                String str = (String) ct2.j.f.a(w2.E3);
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    final Bundle bundleA = l81.a(l81Var.f5787b, new JSONArray(str));
                    return new n81(bundleA) { // from class: c.d.b.a.e.a.k81

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final Bundle f5576a;

                        {
                            this.f5576a = bundleA;
                        }

                        @Override // c.d.b.a.e.a.n81
                        public final void c(Object obj) {
                            ((Bundle) obj).putBundle("shared_pref", this.f5576a);
                        }
                    };
                } catch (JSONException e2) {
                    b.v.c.k1("JSON parsing error", e2);
                    return null;
                }
            }
        });
    }
}
