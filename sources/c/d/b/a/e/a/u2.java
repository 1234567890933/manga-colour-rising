package c.d.b.a.e.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.ConditionVariable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class u2 implements SharedPreferences.OnSharedPreferenceChangeListener {
    public Context g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7605a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConditionVariable f7606b = new ConditionVariable();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f7607c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f7608d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SharedPreferences f7609e = null;
    public Bundle f = new Bundle();
    public JSONObject h = new JSONObject();

    public final <T> T a(final o2<T> o2Var) {
        if (!this.f7606b.block(5000L)) {
            synchronized (this.f7605a) {
                if (!this.f7608d) {
                    throw new IllegalStateException("Flags.initialize() was not called!");
                }
            }
        }
        if (!this.f7607c || this.f7609e == null) {
            synchronized (this.f7605a) {
                if (this.f7607c && this.f7609e != null) {
                }
                return o2Var.f6395c;
            }
        }
        int i = o2Var.f6393a;
        if (i != 2) {
            return (i == 1 && this.h.has(o2Var.f6394b)) ? o2Var.c(this.h) : (T) b.v.c.J0(new dq1(this, o2Var) { // from class: c.d.b.a.e.a.r2

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final u2 f6993a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final o2 f6994b;

                {
                    this.f6993a = this;
                    this.f6994b = o2Var;
                }

                @Override // c.d.b.a.e.a.dq1
                public final Object zza() {
                    return this.f6994b.d(this.f6993a.f7609e);
                }
            });
        }
        Bundle bundle = this.f;
        return bundle == null ? o2Var.f6395c : o2Var.a(bundle);
    }

    public final void b() {
        if (this.f7609e == null) {
            return;
        }
        try {
            this.h = new JSONObject((String) b.v.c.J0(new dq1(this) { // from class: c.d.b.a.e.a.s2

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final u2 f7201a;

                {
                    this.f7201a = this;
                }

                @Override // c.d.b.a.e.a.dq1
                public final Object zza() {
                    return this.f7201a.f7609e.getString("flag_configuration", "{}");
                }
            }));
        } catch (JSONException unused) {
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if ("flag_configuration".equals(str)) {
            b();
        }
    }
}
