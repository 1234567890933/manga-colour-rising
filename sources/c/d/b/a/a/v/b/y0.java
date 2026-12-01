package c.d.b.a.a.v.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import c.d.b.a.e.a.a4;
import c.d.b.a.e.a.ct1;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.gm2;
import c.d.b.a.e.a.w2;
import c.d.b.a.e.a.wl;
import c.d.b.a.e.a.zm;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements v0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3143b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ct1<?> f3145d;

    @GuardedBy("lock")
    public SharedPreferences f;

    @GuardedBy("lock")
    public SharedPreferences.Editor g;

    @GuardedBy("lock")
    public String i;

    @GuardedBy("lock")
    public String j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3142a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<Runnable> f3144c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("lock")
    public gm2 f3146e = null;

    @GuardedBy("lock")
    public boolean h = true;

    @GuardedBy("lock")
    public boolean k = true;

    @GuardedBy("lock")
    public wl l = new wl("", 0);

    @GuardedBy("lock")
    public long m = 0;

    @GuardedBy("lock")
    public long n = 0;

    @GuardedBy("lock")
    public int o = -1;

    @GuardedBy("lock")
    public int p = 0;

    @GuardedBy("lock")
    public Set<String> q = Collections.emptySet();

    @GuardedBy("lock")
    public JSONObject r = new JSONObject();

    @GuardedBy("lock")
    public boolean s = true;

    @GuardedBy("lock")
    public boolean t = true;

    @GuardedBy("lock")
    public String u = null;

    @GuardedBy("lock")
    public String v = "";

    @GuardedBy("lock")
    public int w = -1;

    @GuardedBy("lock")
    public int x = -1;

    @GuardedBy("lock")
    public long y = 0;

    @Override // c.d.b.a.a.v.b.v0
    public final JSONObject A() {
        JSONObject jSONObject;
        a();
        synchronized (this.f3142a) {
            jSONObject = this.r;
        }
        return jSONObject;
    }

    @Override // c.d.b.a.a.v.b.v0
    public final boolean C() {
        boolean z;
        if (!((Boolean) ct2.j.f.a(w2.k0)).booleanValue()) {
            return false;
        }
        a();
        synchronized (this.f3142a) {
            z = this.k;
        }
        return z;
    }

    @Override // c.d.b.a.a.v.b.v0
    public final void N(boolean z) {
        a();
        synchronized (this.f3142a) {
            if (this.t == z) {
                return;
            }
            this.t = z;
            SharedPreferences.Editor editor = this.g;
            if (editor != null) {
                editor.putBoolean("content_vertical_opted_out", z);
                this.g.apply();
            }
            b();
        }
    }

    @Override // c.d.b.a.a.v.b.v0
    public final void P() {
        a();
        synchronized (this.f3142a) {
            this.r = new JSONObject();
            SharedPreferences.Editor editor = this.g;
            if (editor != null) {
                editor.remove("native_advanced_settings");
                this.g.apply();
            }
            b();
        }
    }

    @Override // c.d.b.a.a.v.b.v0
    public final void R(int i) {
        a();
        synchronized (this.f3142a) {
            if (this.x == i) {
                return;
            }
            this.x = i;
            SharedPreferences.Editor editor = this.g;
            if (editor != null) {
                editor.putInt("sd_app_measure_npa", i);
                this.g.apply();
            }
            b();
        }
    }

    public final void a() {
        ct1<?> ct1Var = this.f3145d;
        if (ct1Var == null || ct1Var.isDone()) {
            return;
        }
        try {
            this.f3145d.get(1L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            Thread.currentThread().interrupt();
            b.v.c.w1("Interrupted while waiting for preferences loaded.", e2);
        } catch (CancellationException e3) {
            e = e3;
            b.v.c.p1("Fail to initialize AdSharedPreferenceManager.", e);
        } catch (ExecutionException e4) {
            e = e4;
            b.v.c.p1("Fail to initialize AdSharedPreferenceManager.", e);
        } catch (TimeoutException e5) {
            e = e5;
            b.v.c.p1("Fail to initialize AdSharedPreferenceManager.", e);
        }
    }

    public final void b() {
        zm.f8791a.execute(new Runnable(this) { // from class: c.d.b.a.a.v.b.x0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final y0 f3141b;

            {
                this.f3141b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f3141b.d();
            }
        });
    }

    public final void c(final Context context) {
        synchronized (this.f3142a) {
            if (this.f != null) {
                return;
            }
            this.f3145d = zm.f8791a.f(new Runnable(this, context) { // from class: c.d.b.a.a.v.b.w0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final y0 f3137b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final Context f3138c;

                {
                    this.f3137b = this;
                    this.f3138c = context;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    y0 y0Var = this.f3137b;
                    Context context2 = this.f3138c;
                    Objects.requireNonNull(y0Var);
                    SharedPreferences sharedPreferences = context2.getSharedPreferences("admob", 0);
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    synchronized (y0Var.f3142a) {
                        y0Var.f = sharedPreferences;
                        y0Var.g = editorEdit;
                        NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
                        y0Var.h = y0Var.f.getBoolean("use_https", y0Var.h);
                        y0Var.s = y0Var.f.getBoolean("content_url_opted_out", y0Var.s);
                        y0Var.i = y0Var.f.getString("content_url_hashes", y0Var.i);
                        y0Var.k = y0Var.f.getBoolean("gad_idless", y0Var.k);
                        y0Var.t = y0Var.f.getBoolean("content_vertical_opted_out", y0Var.t);
                        y0Var.j = y0Var.f.getString("content_vertical_hashes", y0Var.j);
                        y0Var.p = y0Var.f.getInt("version_code", y0Var.p);
                        y0Var.l = new wl(y0Var.f.getString("app_settings_json", y0Var.l.f8183e), y0Var.f.getLong("app_settings_last_update_ms", y0Var.l.f));
                        y0Var.m = y0Var.f.getLong("app_last_background_time_ms", y0Var.m);
                        y0Var.o = y0Var.f.getInt("request_in_session_count", y0Var.o);
                        y0Var.n = y0Var.f.getLong("first_ad_req_time_ms", y0Var.n);
                        y0Var.q = y0Var.f.getStringSet("never_pool_slots", y0Var.q);
                        y0Var.u = y0Var.f.getString("display_cutout", y0Var.u);
                        y0Var.w = y0Var.f.getInt("app_measurement_npa", y0Var.w);
                        y0Var.x = y0Var.f.getInt("sd_app_measure_npa", y0Var.x);
                        y0Var.y = y0Var.f.getLong("sd_app_measure_npa_ts", y0Var.y);
                        y0Var.v = y0Var.f.getString("inspector_info", y0Var.v);
                        try {
                            y0Var.r = new JSONObject(y0Var.f.getString("native_advanced_settings", "{}"));
                        } catch (JSONException e2) {
                            b.v.c.w1("Could not convert native advanced settings to json object", e2);
                        }
                        y0Var.b();
                    }
                }
            });
            this.f3143b = true;
        }
    }

    @Override // c.d.b.a.a.v.b.v0
    public final void c0(int i) {
        a();
        synchronized (this.f3142a) {
            if (this.p == i) {
                return;
            }
            this.p = i;
            SharedPreferences.Editor editor = this.g;
            if (editor != null) {
                editor.putInt("version_code", i);
                this.g.apply();
            }
            b();
        }
    }

    public final gm2 d() {
        if (!this.f3143b) {
            return null;
        }
        if ((e() && g()) || !a4.f3406b.d().booleanValue()) {
            return null;
        }
        synchronized (this.f3142a) {
            if (Looper.getMainLooper() == null) {
                return null;
            }
            if (this.f3146e == null) {
                this.f3146e = new gm2();
            }
            gm2 gm2Var = this.f3146e;
            synchronized (gm2Var.f4813d) {
                if (gm2Var.f4811b) {
                    b.v.c.h1("Content hash thread already started, quiting...");
                } else {
                    gm2Var.f4811b = true;
                    gm2Var.start();
                }
            }
            b.v.c.s1("start fetching content...");
            return this.f3146e;
        }
    }

    @Override // c.d.b.a.a.v.b.v0
    public final long d0() {
        long j;
        a();
        synchronized (this.f3142a) {
            j = this.y;
        }
        return j;
    }

    public final boolean e() {
        boolean z;
        a();
        synchronized (this.f3142a) {
            z = this.s;
        }
        return z;
    }

    public final void f(String str) {
        a();
        synchronized (this.f3142a) {
            if (str.equals(this.i)) {
                return;
            }
            this.i = str;
            SharedPreferences.Editor editor = this.g;
            if (editor != null) {
                editor.putString("content_url_hashes", str);
                this.g.apply();
            }
            b();
        }
    }

    public final boolean g() {
        boolean z;
        a();
        synchronized (this.f3142a) {
            z = this.t;
        }
        return z;
    }

    public final void h(String str) {
        a();
        synchronized (this.f3142a) {
            if (str.equals(this.j)) {
                return;
            }
            this.j = str;
            SharedPreferences.Editor editor = this.g;
            if (editor != null) {
                editor.putString("content_vertical_hashes", str);
                this.g.apply();
            }
            b();
        }
    }

    public final String i() {
        String str;
        a();
        synchronized (this.f3142a) {
            str = this.j;
        }
        return str;
    }

    public final String j() {
        String str;
        a();
        synchronized (this.f3142a) {
            str = this.u;
        }
        return str;
    }

    @Override // c.d.b.a.a.v.b.v0
    public final int k() {
        int i;
        a();
        synchronized (this.f3142a) {
            i = this.p;
        }
        return i;
    }

    @Override // c.d.b.a.a.v.b.v0
    public final void k0(boolean z) {
        a();
        synchronized (this.f3142a) {
            if (z == this.k) {
                return;
            }
            this.k = z;
            SharedPreferences.Editor editor = this.g;
            if (editor != null) {
                editor.putBoolean("gad_idless", z);
                this.g.apply();
            }
            b();
        }
    }

    @Override // c.d.b.a.a.v.b.v0
    public final long l() {
        long j;
        a();
        synchronized (this.f3142a) {
            j = this.m;
        }
        return j;
    }

    @Override // c.d.b.a.a.v.b.v0
    public final void l0(boolean z) {
        a();
        synchronized (this.f3142a) {
            if (this.s == z) {
                return;
            }
            this.s = z;
            SharedPreferences.Editor editor = this.g;
            if (editor != null) {
                editor.putBoolean("content_url_opted_out", z);
                this.g.apply();
            }
            b();
        }
    }

    public final void m(String str) {
        a();
        synchronized (this.f3142a) {
            if (TextUtils.equals(this.u, str)) {
                return;
            }
            this.u = str;
            SharedPreferences.Editor editor = this.g;
            if (editor != null) {
                editor.putString("display_cutout", str);
                this.g.apply();
            }
            b();
        }
    }

    @Override // c.d.b.a.a.v.b.v0
    public final void m0(String str, String str2, boolean z) {
        a();
        synchronized (this.f3142a) {
            JSONArray jSONArrayOptJSONArray = this.r.optJSONArray(str);
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject == null) {
                    return;
                }
                if (str2.equals(jSONObjectOptJSONObject.optString("template_id"))) {
                    if (z && jSONObjectOptJSONObject.optBoolean("uses_media_view", false)) {
                        return;
                    }
                    length = i;
                    break;
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("template_id", str2);
                jSONObject.put("uses_media_view", z);
                jSONObject.put("timestamp_ms", c.d.b.a.a.v.u.B.j.a());
                jSONArrayOptJSONArray.put(length, jSONObject);
                this.r.put(str, jSONArrayOptJSONArray);
            } catch (JSONException e2) {
                b.v.c.w1("Could not update native advanced settings", e2);
            }
            SharedPreferences.Editor editor = this.g;
            if (editor != null) {
                editor.putString("native_advanced_settings", this.r.toString());
                this.g.apply();
            }
            b();
        }
    }

    @Override // c.d.b.a.a.v.b.v0
    public final void n0(int i) {
        a();
        synchronized (this.f3142a) {
            if (this.o == i) {
                return;
            }
            this.o = i;
            SharedPreferences.Editor editor = this.g;
            if (editor != null) {
                editor.putInt("request_in_session_count", i);
                this.g.apply();
            }
            b();
        }
    }

    @Override // c.d.b.a.a.v.b.v0
    public final void o0(long j) {
        a();
        synchronized (this.f3142a) {
            if (this.y == j) {
                return;
            }
            this.y = j;
            SharedPreferences.Editor editor = this.g;
            if (editor != null) {
                editor.putLong("sd_app_measure_npa_ts", j);
                this.g.apply();
            }
            b();
        }
    }

    @Override // c.d.b.a.a.v.b.v0
    public final wl p() {
        wl wlVar;
        a();
        synchronized (this.f3142a) {
            wlVar = this.l;
        }
        return wlVar;
    }

    @Override // c.d.b.a.a.v.b.v0
    public final void p0(long j) {
        a();
        synchronized (this.f3142a) {
            if (this.n == j) {
                return;
            }
            this.n = j;
            SharedPreferences.Editor editor = this.g;
            if (editor != null) {
                editor.putLong("first_ad_req_time_ms", j);
                this.g.apply();
            }
            b();
        }
    }

    @Override // c.d.b.a.a.v.b.v0
    public final long q() {
        long j;
        a();
        synchronized (this.f3142a) {
            j = this.n;
        }
        return j;
    }

    @Override // c.d.b.a.a.v.b.v0
    public final void q0(long j) {
        a();
        synchronized (this.f3142a) {
            if (this.m == j) {
                return;
            }
            this.m = j;
            SharedPreferences.Editor editor = this.g;
            if (editor != null) {
                editor.putLong("app_last_background_time_ms", j);
                this.g.apply();
            }
            b();
        }
    }

    @Override // c.d.b.a.a.v.b.v0
    public final int r() {
        int i;
        a();
        synchronized (this.f3142a) {
            i = this.o;
        }
        return i;
    }
}
