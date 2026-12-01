package b.a0.y.q.f;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import b.a0.m;

/* JADX INFO: loaded from: classes.dex */
public class e extends d<b.a0.y.q.b> {
    public static final String j = m.e("NetworkStateTracker");
    public final ConnectivityManager g;
    public b h;
    public a i;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            m.c().a(e.j, "Network broadcast received", new Throwable[0]);
            e eVar = e.this;
            eVar.c(eVar.f());
        }
    }

    public class b extends ConnectivityManager.NetworkCallback {
        public b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            m.c().a(e.j, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            e eVar = e.this;
            eVar.c(eVar.f());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            m.c().a(e.j, "Network connection lost", new Throwable[0]);
            e eVar = e.this;
            eVar.c(eVar.f());
        }
    }

    public e(Context context, b.a0.y.t.t.a aVar) {
        super(context, aVar);
        this.g = (ConnectivityManager) this.f540b.getSystemService("connectivity");
        if (g()) {
            this.h = new b();
        } else {
            this.i = new a();
        }
    }

    public static boolean g() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @Override // b.a0.y.q.f.d
    public b.a0.y.q.b a() {
        return f();
    }

    @Override // b.a0.y.q.f.d
    public void d() {
        if (!g()) {
            m.c().a(j, "Registering broadcast receiver", new Throwable[0]);
            this.f540b.registerReceiver(this.i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            return;
        }
        try {
            m.c().a(j, "Registering network callback", new Throwable[0]);
            this.g.registerDefaultNetworkCallback(this.h);
        } catch (IllegalArgumentException | SecurityException e2) {
            m.c().b(j, "Received exception while registering network callback", e2);
        }
    }

    @Override // b.a0.y.q.f.d
    public void e() {
        if (!g()) {
            m.c().a(j, "Unregistering broadcast receiver", new Throwable[0]);
            this.f540b.unregisterReceiver(this.i);
            return;
        }
        try {
            m.c().a(j, "Unregistering network callback", new Throwable[0]);
            this.g.unregisterNetworkCallback(this.h);
        } catch (IllegalArgumentException | SecurityException e2) {
            m.c().b(j, "Received exception while unregistering network callback", e2);
        }
    }

    public b.a0.y.q.b f() {
        boolean z;
        NetworkInfo activeNetworkInfo = this.g.getActiveNetworkInfo();
        boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        try {
            NetworkCapabilities networkCapabilities = this.g.getNetworkCapabilities(this.g.getActiveNetwork());
            z = networkCapabilities != null && networkCapabilities.hasCapability(16);
        } catch (SecurityException e2) {
            m.c().b(j, "Unable to validate active network", e2);
        }
        return new b.a0.y.q.b(z2, z, this.g.isActiveNetworkMetered(), (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) ? false : true);
    }
}
