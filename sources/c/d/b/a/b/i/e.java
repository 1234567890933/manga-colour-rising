package c.d.b.a.b.i;

import android.content.ServiceConnection;
import androidx.annotation.RecentlyNonNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f3308a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e f3309b;

    public final void a(@RecentlyNonNull String str, @RecentlyNonNull String str2, int i, @RecentlyNonNull ServiceConnection serviceConnection, @RecentlyNonNull String str3, boolean z) {
        d0 d0Var = new d0(str, str2, i, z);
        g0 g0Var = (g0) this;
        b.v.c.h(serviceConnection, "ServiceConnection must not be null");
        synchronized (g0Var.f3317c) {
            e0 e0Var = g0Var.f3317c.get(d0Var);
            if (e0Var == null) {
                String strValueOf = String.valueOf(d0Var);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(strValueOf);
                throw new IllegalStateException(sb.toString());
            }
            if (!e0Var.f3310a.containsKey(serviceConnection)) {
                String strValueOf2 = String.valueOf(d0Var);
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(strValueOf2);
                throw new IllegalStateException(sb2.toString());
            }
            e0Var.f3310a.remove(serviceConnection);
            if (e0Var.f3310a.isEmpty()) {
                g0Var.f3319e.sendMessageDelayed(g0Var.f3319e.obtainMessage(0, d0Var), g0Var.g);
            }
        }
    }

    public abstract boolean b(d0 d0Var, ServiceConnection serviceConnection, String str);
}
