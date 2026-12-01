package c.d.b.a.e.a;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ro {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7144e;
    public final int f;
    public final int g;
    public final int h;
    public final boolean i;
    public final int j;
    public final boolean k;

    public ro(String str) {
        JSONObject jSONObject = null;
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
            }
        }
        this.f7140a = a(jSONObject, "aggressive_media_codec_release", w2.A);
        this.f7141b = b(jSONObject, "byte_buffer_precache_limit", w2.g);
        this.f7142c = b(jSONObject, "exo_cache_buffer_size", w2.p);
        this.f7143d = b(jSONObject, "exo_connect_timeout_millis", w2.f8076c);
        o2<String> o2Var = w2.f8075b;
        if (jSONObject != null) {
            try {
                jSONObject.getString("exo_player_version");
            } catch (JSONException unused2) {
            }
        }
        this.f7144e = b(jSONObject, "exo_read_timeout_millis", w2.f8077d);
        this.f = b(jSONObject, "load_check_interval_bytes", w2.f8078e);
        this.g = b(jSONObject, "player_precache_limit", w2.f);
        this.h = b(jSONObject, "socket_receive_buffer_size", w2.h);
        this.i = a(jSONObject, "use_cache_data_source", w2.e2);
        this.j = b(jSONObject, "min_retry_count", w2.j);
        this.k = a(jSONObject, "treat_load_exception_as_non_fatal", w2.m);
    }

    public static final boolean a(JSONObject jSONObject, String str, o2<Boolean> o2Var) {
        boolean zBooleanValue = ((Boolean) ct2.j.f.a(o2Var)).booleanValue();
        if (jSONObject == null) {
            return zBooleanValue;
        }
        try {
            return jSONObject.getBoolean(str);
        } catch (JSONException unused) {
            return zBooleanValue;
        }
    }

    public static final int b(JSONObject jSONObject, String str, o2<Integer> o2Var) {
        if (jSONObject != null) {
            try {
                return jSONObject.getInt(str);
            } catch (JSONException unused) {
            }
        }
        return ((Integer) ct2.j.f.a(o2Var)).intValue();
    }
}
