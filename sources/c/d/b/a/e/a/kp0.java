package c.d.b.a.e.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class kp0 implements up0, xo0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final tp0 f5687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vp0 f5688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yo0 f5689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gp0 f5690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wo0 f5691e;
    public final String f;
    public boolean k;
    public int l;
    public boolean m;
    public String h = "{}";
    public long i = Long.MAX_VALUE;
    public hp0 j = hp0.NONE;
    public final Map<String, List<ap0>> g = new HashMap();

    public kp0(tp0 tp0Var, vp0 vp0Var, yo0 yo0Var, Context context, tm tmVar, gp0 gp0Var) {
        this.f5687a = tp0Var;
        this.f5688b = vp0Var;
        this.f5689c = yo0Var;
        this.f5691e = new wo0(context);
        this.f = tmVar.f7519b;
        this.f5690d = gp0Var;
    }

    public final void a() {
        String str;
        if (((Boolean) ct2.j.f.a(w2.g5)).booleanValue()) {
            c.d.b.a.a.v.b.y0 y0Var = (c.d.b.a.a.v.b.y0) c.d.b.a.a.v.u.B.g.e();
            y0Var.a();
            synchronized (y0Var.f3142a) {
                str = y0Var.v;
            }
            if (str != null) {
                try {
                    if (new JSONObject(str).optBoolean("isTestMode", false)) {
                        g();
                    }
                } catch (JSONException unused) {
                }
            }
        }
    }

    public final void b(boolean z) {
        if (!this.m && z) {
            g();
        }
        d(z, true);
    }

    public final synchronized void c(p0 p0Var) {
        if (!this.k) {
            try {
                p0Var.W(b.v.c.d1(17, null, null));
                return;
            } catch (RemoteException unused) {
                b.v.c.t1("Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.");
                return;
            }
        }
        if (((Boolean) ct2.j.f.a(w2.g5)).booleanValue()) {
            this.f5687a.b(p0Var, new g8(this));
            return;
        }
        try {
            p0Var.W(b.v.c.d1(1, null, null));
            return;
        } catch (RemoteException unused2) {
            b.v.c.t1("Ad inspector had an internal error.");
            return;
        }
        throw th;
    }

    public final synchronized void d(boolean z, boolean z2) {
        if (this.k == z) {
            return;
        }
        this.k = z;
        if (z) {
            h();
        } else {
            i();
        }
        if (z2) {
            j();
        }
    }

    public final synchronized void e(hp0 hp0Var, boolean z) {
        if (this.j == hp0Var) {
            return;
        }
        if (this.k) {
            i();
        }
        this.j = hp0Var;
        if (this.k) {
            h();
        }
        if (z) {
            j();
        }
    }

    public final synchronized JSONObject f() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        for (Map.Entry<String, List<ap0>> entry : this.g.entrySet()) {
            JSONArray jSONArray = new JSONArray();
            for (ap0 ap0Var : entry.getValue()) {
                if (ap0Var.f3546e != zo0.AD_REQUESTED) {
                    jSONArray.put(ap0Var.a());
                }
            }
            if (jSONArray.length() > 0) {
                jSONObject.put(entry.getKey(), jSONArray);
            }
        }
        return jSONObject;
    }

    public final void g() {
        String str;
        this.m = true;
        gp0 gp0Var = this.f5690d;
        uo0 uo0Var = gp0Var.f4833a;
        ep0 ep0Var = new ep0(gp0Var);
        dn<Boolean> dnVar = uo0Var.f7759e;
        dnVar.f4147b.d(new io0(uo0Var, ep0Var), uo0Var.j);
        this.f5687a.f7553d = this;
        this.f5688b.f = this;
        this.f5689c.i = this;
        c.d.b.a.a.v.b.y0 y0Var = (c.d.b.a.a.v.b.y0) c.d.b.a.a.v.u.B.g.e();
        y0Var.a();
        synchronized (y0Var.f3142a) {
            str = y0Var.v;
        }
        synchronized (this) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                d(jSONObject.optBoolean("isTestMode", false), false);
                e((hp0) Enum.valueOf(hp0.class, jSONObject.optString("gesture", "NONE")), false);
                this.h = jSONObject.optString("networkExtras", "{}");
                this.i = jSONObject.optLong("networkExtrasExpirationSecs", Long.MAX_VALUE);
            } catch (JSONException unused) {
            }
        }
    }

    public final synchronized void h() {
        int iOrdinal = this.j.ordinal();
        if (iOrdinal == 1) {
            this.f5688b.a();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.f5689c.a();
        }
    }

    public final synchronized void i() {
        SensorManager sensorManager;
        Sensor sensor;
        int iOrdinal = this.j.ordinal();
        if (iOrdinal == 1) {
            vp0 vp0Var = this.f5688b;
            synchronized (vp0Var) {
                if (vp0Var.g) {
                    SensorManager sensorManager2 = vp0Var.f7992b;
                    if (sensorManager2 != null) {
                        sensorManager2.unregisterListener(vp0Var, vp0Var.f7993c);
                        b.v.c.w0("Stopped listening for shake gestures.");
                    }
                    vp0Var.g = false;
                }
            }
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        yo0 yo0Var = this.f5689c;
        synchronized (yo0Var) {
            if (yo0Var.j && (sensorManager = yo0Var.f8593a) != null && (sensor = yo0Var.f8594b) != null) {
                sensorManager.unregisterListener(yo0Var, sensor);
                yo0Var.j = false;
                b.v.c.w0("Stopped listening for flick gestures.");
            }
        }
        return;
        throw th;
    }

    public final void j() {
        String string;
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        c.d.b.a.a.v.b.v0 v0VarE = uVar.g.e();
        synchronized (this) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("isTestMode", this.k);
                jSONObject.put("gesture", this.j);
                if (this.i > uVar.j.b() / 1000) {
                    jSONObject.put("networkExtras", this.h);
                    jSONObject.put("networkExtrasExpirationSecs", this.i);
                }
            } catch (JSONException unused) {
            }
            string = jSONObject.toString();
        }
        c.d.b.a.a.v.b.y0 y0Var = (c.d.b.a.a.v.b.y0) v0VarE;
        Objects.requireNonNull(y0Var);
        if (((Boolean) ct2.j.f.a(w2.g5)).booleanValue()) {
            y0Var.a();
            synchronized (y0Var.f3142a) {
                if (!y0Var.v.equals(string)) {
                    y0Var.v = string;
                    SharedPreferences.Editor editor = y0Var.g;
                    if (editor != null) {
                        editor.putString("inspector_info", string);
                        y0Var.g.apply();
                    }
                    y0Var.b();
                }
            }
        }
    }
}
