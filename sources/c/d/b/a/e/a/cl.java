package c.d.b.a.e.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, al> f3916a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<bl> f3917b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f3918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dk f3919d;

    public cl(Context context, dk dkVar) {
        this.f3918c = context;
        this.f3919d = dkVar;
    }

    public final synchronized void a(String str) {
        if (this.f3916a.containsKey(str)) {
            return;
        }
        SharedPreferences defaultSharedPreferences = "__default__".equals(str) ? PreferenceManager.getDefaultSharedPreferences(this.f3918c) : this.f3918c.getSharedPreferences(str, 0);
        al alVar = new al(this, str);
        this.f3916a.put(str, alVar);
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(alVar);
    }
}
