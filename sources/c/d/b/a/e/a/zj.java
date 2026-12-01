package c.d.b.a.e.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* JADX INFO: loaded from: classes.dex */
public final class zj implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f8769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.d.b.a.a.v.b.v0 f8770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final yk f8771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8772e = "";

    public zj(Context context, c.d.b.a.a.v.b.v0 v0Var, yk ykVar) {
        this.f8769b = PreferenceManager.getDefaultSharedPreferences(context);
        this.f8770c = v0Var;
        this.f8768a = context;
        this.f8771d = ykVar;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        Context context;
        if ("IABTCF_PurposeConsents".equals(str)) {
            String string = sharedPreferences.getString("IABTCF_PurposeConsents", "");
            if (string.isEmpty() || this.f8772e.equals(string)) {
                return;
            }
            this.f8772e = string;
            boolean z = string.charAt(0) != '1';
            o2<Boolean> o2Var = w2.k0;
            ct2 ct2Var = ct2.j;
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                this.f8770c.k0(z);
                if (((Boolean) ct2Var.f.a(w2.I3)).booleanValue() && z && (context = this.f8768a) != null) {
                    context.deleteDatabase("OfflineUpload.db");
                }
            }
            if (((Boolean) ct2Var.f.a(w2.g0)).booleanValue()) {
                synchronized (this.f8771d.l) {
                }
            }
        }
    }
}
