package c.d.b.a.b.i;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import java.util.HashMap;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f3318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f3319e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("connectionStatus")
    public final HashMap<d0, e0> f3317c = new HashMap<>();
    public final c.d.b.a.b.j.a f = c.d.b.a.b.j.a.b();
    public final long g = 5000;
    public final long h = 300000;

    public g0(Context context) {
        this.f3318d = context.getApplicationContext();
        this.f3319e = new c.d.b.a.e.c.d(context.getMainLooper(), new f0(this));
    }

    @Override // c.d.b.a.b.i.e
    public final boolean b(d0 d0Var, ServiceConnection serviceConnection, String str) {
        boolean z;
        b.v.c.h(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f3317c) {
            e0 e0Var = this.f3317c.get(d0Var);
            if (e0Var == null) {
                e0Var = new e0(this, d0Var);
                e0Var.f3310a.put(serviceConnection, serviceConnection);
                e0Var.a(str);
                this.f3317c.put(d0Var, e0Var);
            } else {
                this.f3319e.removeMessages(0, d0Var);
                if (e0Var.f3310a.containsKey(serviceConnection)) {
                    String strValueOf = String.valueOf(d0Var);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(strValueOf);
                    throw new IllegalStateException(sb.toString());
                }
                e0Var.f3310a.put(serviceConnection, serviceConnection);
                int i = e0Var.f3311b;
                if (i == 1) {
                    ((w) serviceConnection).onServiceConnected(e0Var.f, e0Var.f3313d);
                } else if (i == 2) {
                    e0Var.a(str);
                }
            }
            z = e0Var.f3312c;
        }
        return z;
    }
}
