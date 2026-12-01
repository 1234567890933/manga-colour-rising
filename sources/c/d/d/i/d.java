package c.d.d.i;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d f10410b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f10411a;

    public d(Context context) {
        this.f10411a = context.getSharedPreferences("FirebaseAppHeartBeat", 0);
    }

    public synchronized boolean a(String str, long j) {
        if (!this.f10411a.contains(str)) {
            this.f10411a.edit().putLong(str, j).apply();
            return true;
        }
        if (j - this.f10411a.getLong(str, -1L) < 86400000) {
            return false;
        }
        this.f10411a.edit().putLong(str, j).apply();
        return true;
    }
}
