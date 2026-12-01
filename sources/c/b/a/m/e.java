package c.b.a.m;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.a f2804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2806e;
    public final BroadcastReceiver f = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            e eVar = e.this;
            boolean z = eVar.f2805d;
            eVar.f2805d = eVar.k(context);
            if (z != e.this.f2805d) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    StringBuilder sbJ = c.a.a.a.a.j("connectivity changed, isConnected: ");
                    sbJ.append(e.this.f2805d);
                    Log.d("ConnectivityMonitor", sbJ.toString());
                }
                e eVar2 = e.this;
                c.a aVar = eVar2.f2804c;
                boolean z2 = eVar2.f2805d;
                c.b.a.h.b bVar = (c.b.a.h.b) aVar;
                Objects.requireNonNull(bVar);
                if (z2) {
                    synchronized (c.b.a.h.this) {
                        n nVar = bVar.f2279a;
                        for (c.b.a.p.b bVar2 : (ArrayList) c.b.a.r.j.e(nVar.f2817a)) {
                            if (!bVar2.d() && !bVar2.a()) {
                                bVar2.clear();
                                if (nVar.f2819c) {
                                    nVar.f2818b.add(bVar2);
                                } else {
                                    bVar2.c();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public e(Context context, c.a aVar) {
        this.f2803b = context.getApplicationContext();
        this.f2804c = aVar;
    }

    @Override // c.b.a.m.i
    public void d() {
        if (this.f2806e) {
            this.f2803b.unregisterReceiver(this.f);
            this.f2806e = false;
        }
    }

    @Override // c.b.a.m.i
    public void i() {
        if (this.f2806e) {
            return;
        }
        this.f2805d = k(this.f2803b);
        try {
            this.f2803b.registerReceiver(this.f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f2806e = true;
        } catch (SecurityException e2) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register", e2);
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    public boolean k(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        Objects.requireNonNull(connectivityManager, "Argument must not be null");
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e2) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e2);
            }
            return true;
        }
    }

    @Override // c.b.a.m.i
    public void onDestroy() {
    }
}
