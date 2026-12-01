package c.d.b.a.e.d;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class s2 implements b2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map<String, s2> f9157e = new b.f.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f9158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences.OnSharedPreferenceChangeListener f9159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Map<String, ?> f9161d;

    public static s2 a(Context context) {
        s2 s2Var;
        if (w1.a()) {
            throw null;
        }
        synchronized (s2.class) {
            s2Var = (s2) ((b.f.h) f9157e).get(null);
            if (s2Var == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    throw null;
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th;
                }
            }
        }
        return s2Var;
    }

    public static synchronized void b() {
        Object obj = f9157e;
        synchronized (s2.class) {
            for (s2 s2Var : (b.f.g.e) ((b.f.a) obj).values()) {
                s2Var.f9158a.unregisterOnSharedPreferenceChangeListener(s2Var.f9159b);
            }
            ((b.f.h) obj).clear();
        }
    }

    @Override // c.d.b.a.e.d.b2
    public final Object g(String str) {
        Map<String, ?> map = this.f9161d;
        if (map == null) {
            synchronized (this.f9160c) {
                map = this.f9161d;
                if (map == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        Map<String, ?> all = this.f9158a.getAll();
                        this.f9161d = all;
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        map = all;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th;
                    }
                }
            }
        }
        if (map != null) {
            return map.get(str);
        }
        return null;
    }
}
