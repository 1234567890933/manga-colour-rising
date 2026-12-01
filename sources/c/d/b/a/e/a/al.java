package c.d.b.a.e.a;

import android.content.SharedPreferences;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class al implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cl f3514b;

    public al(cl clVar, String str) {
        this.f3514b = clVar;
        this.f3513a = str;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        synchronized (this.f3514b) {
            Iterator<bl> it = this.f3514b.f3917b.iterator();
            while (it.hasNext()) {
                it.next().a(sharedPreferences, this.f3513a, str);
            }
        }
    }
}
