package c.d.b.a.e.a;

import android.os.IBinder;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ap0 implements u40, j70, i60 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kp0 f3543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3545d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public zo0 f3546e = zo0.AD_REQUESTED;
    public k40 f;
    public xr2 g;

    public ap0(kp0 kp0Var, mg1 mg1Var) {
        this.f3543b = kp0Var;
        this.f3544c = mg1Var.f;
    }

    public static JSONObject b(k40 k40Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("winningAdapterClassName", k40Var.f5547b);
        jSONObject.put("responseSecsSinceEpoch", k40Var.f5550e);
        jSONObject.put("responseId", k40Var.f5548c);
        JSONArray jSONArray = new JSONArray();
        List<ms2> listG = k40Var.g();
        if (listG != null) {
            for (ms2 ms2Var : listG) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("adapterClassName", ms2Var.f6136b);
                jSONObject2.put("latencyMillis", ms2Var.f6137c);
                xr2 xr2Var = ms2Var.f6138d;
                jSONObject2.put("error", xr2Var == null ? null : c(xr2Var));
                jSONArray.put(jSONObject2);
            }
        }
        jSONObject.put("adNetworks", jSONArray);
        return jSONObject;
    }

    public static JSONObject c(xr2 xr2Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorDomain", xr2Var.f8424d);
        jSONObject.put("errorCode", xr2Var.f8422b);
        jSONObject.put("errorDescription", xr2Var.f8423c);
        xr2 xr2Var2 = xr2Var.f8425e;
        jSONObject.put("underlyingError", xr2Var2 == null ? null : c(xr2Var2));
        return jSONObject;
    }

    @Override // c.d.b.a.e.a.i60
    public final void K(x00 x00Var) {
        this.f = x00Var.f;
        this.f3546e = zo0.AD_LOADED;
    }

    @Override // c.d.b.a.e.a.u40
    public final void Q(xr2 xr2Var) {
        this.f3546e = zo0.AD_LOAD_FAILED;
        this.g = xr2Var;
    }

    @Override // c.d.b.a.e.a.j70
    public final void R(hg1 hg1Var) {
        this.f3545d = hg1Var.f4989b.f4769a.get(0).f8144b;
    }

    public final JSONObject a() throws JSONException {
        String str;
        IBinder iBinder;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("state", this.f3546e);
        switch (this.f3545d) {
            case 1:
                str = "BANNER";
                break;
            case 2:
                str = "INTERSTITIAL";
                break;
            case 3:
                str = "NATIVE_EXPRESS";
                break;
            case 4:
                str = "NATIVE";
                break;
            case 5:
                str = "REWARDED";
                break;
            case 6:
                str = "APP_OPEN_AD";
                break;
            case 7:
                str = "REWARDED_INTERSTITIAL";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        jSONObject.put("format", str);
        k40 k40Var = this.f;
        JSONObject jSONObjectB = null;
        if (k40Var != null) {
            jSONObjectB = b(k40Var);
        } else {
            xr2 xr2Var = this.g;
            if (xr2Var != null && (iBinder = xr2Var.f) != null) {
                k40 k40Var2 = (k40) iBinder;
                jSONObjectB = b(k40Var2);
                List<ms2> listG = k40Var2.g();
                if (listG != null && listG.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(c(this.g));
                    jSONObjectB.put("errors", jSONArray);
                }
            }
        }
        jSONObject.put("responseInfo", jSONObjectB);
        return jSONObject;
    }

    @Override // c.d.b.a.e.a.j70
    public final void z0(xh xhVar) {
        kp0 kp0Var = this.f3543b;
        String str = this.f3544c;
        synchronized (kp0Var) {
            o2<Boolean> o2Var = w2.g5;
            ct2 ct2Var = ct2.j;
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue() && kp0Var.k) {
                if (kp0Var.l >= ((Integer) ct2Var.f.a(w2.i5)).intValue()) {
                    b.v.c.t1("Maximum number of ad requests stored reached. Dropping the current request.");
                } else {
                    if (!kp0Var.g.containsKey(str)) {
                        kp0Var.g.put(str, new ArrayList());
                    }
                    kp0Var.l++;
                    kp0Var.g.get(str).add(this);
                }
            }
        }
    }
}
