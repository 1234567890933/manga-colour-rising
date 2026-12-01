package c.d.b.a.f.b;

import android.content.SharedPreferences;
import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class f4 extends t5 {
    public static final Pair<String, Long> D = new Pair<>("", 0L);
    public final l4 A;
    public final j4 B;
    public final k4 C;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f9399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m4 f9400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j4 f9401e;
    public final j4 f;
    public final j4 g;
    public final j4 h;
    public final j4 i;
    public final j4 j;
    public final j4 k;
    public final l4 l;
    public String m;
    public boolean n;
    public long o;
    public final j4 p;
    public final j4 q;
    public final h4 r;
    public final l4 s;
    public final h4 t;
    public final j4 u;
    public boolean v;
    public h4 w;
    public h4 x;
    public j4 y;
    public final l4 z;

    public f4(w4 w4Var) {
        super(w4Var);
        this.f9401e = new j4(this, "last_upload", 0L);
        this.f = new j4(this, "last_upload_attempt", 0L);
        this.g = new j4(this, "backoff", 0L);
        this.h = new j4(this, "last_delete_stale", 0L);
        this.p = new j4(this, "time_before_start", 10000L);
        this.q = new j4(this, "session_timeout", 1800000L);
        this.r = new h4(this, "start_new_session", true);
        this.u = new j4(this, "last_pause_time", 0L);
        this.s = new l4(this, "non_personalized_ads");
        this.t = new h4(this, "allow_remote_dynamite", false);
        this.i = new j4(this, "midnight_offset", 0L);
        this.j = new j4(this, "first_open_time", 0L);
        this.k = new j4(this, "app_install_time", 0L);
        this.l = new l4(this, "app_instance_id");
        this.w = new h4(this, "app_backgrounded", false);
        this.x = new h4(this, "deep_link_retrieval_complete", false);
        this.y = new j4(this, "deep_link_retrieval_attempts", 0L);
        this.z = new l4(this, "firebase_feature_rollouts");
        this.A = new l4(this, "deferred_attribution_cache");
        this.B = new j4(this, "deferred_attribution_cache_timestamp", 0L);
        this.C = new k4(this, "default_event_parameters");
    }

    @Override // c.d.b.a.f.b.t5
    public final void h() {
        SharedPreferences sharedPreferences = this.f9757a.f9794a.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f9399c = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("has_been_opened", false);
        this.v = z;
        if (!z) {
            SharedPreferences.Editor editorEdit = this.f9399c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.f9400d = new m4(this, "health_monitor", Math.max(0L, r.f9691c.a(null).longValue()), null);
    }

    @Override // c.d.b.a.f.b.t5
    public final boolean r() {
        return true;
    }

    public final void s(Boolean bool) {
        b();
        SharedPreferences.Editor editorEdit = w().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    public final boolean t(int i) {
        return d.e(i, w().getInt("consent_source", 100));
    }

    public final boolean u(long j) {
        return j - this.q.a() > this.u.a();
    }

    public final void v(boolean z) {
        b();
        l().n.b("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = w().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    public final SharedPreferences w() {
        b();
        j();
        return this.f9399c;
    }

    public final Boolean x() {
        b();
        if (w().contains("measurement_enabled")) {
            return Boolean.valueOf(w().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    public final d y() {
        b();
        return d.b(w().getString("consent_settings", "G1"));
    }
}
