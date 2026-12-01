package c.d.b.a.f.b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class d4 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m9 f9353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9355c;

    public d4(m9 m9Var) {
        this.f9353a = m9Var;
    }

    public final void a() {
        this.f9353a.P();
        this.f9353a.n().b();
        this.f9353a.n().b();
        if (this.f9354b) {
            this.f9353a.l().n.a("Unregistering connectivity change receiver");
            this.f9354b = false;
            this.f9355c = false;
            try {
                this.f9353a.j.f9794a.unregisterReceiver(this);
            } catch (IllegalArgumentException e2) {
                this.f9353a.l().f.b("Failed to unregister the network broadcast receiver", e2);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.f9353a.P();
        String action = intent.getAction();
        this.f9353a.l().n.b("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            this.f9353a.l().i.b("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        boolean zU = this.f9353a.J().u();
        if (this.f9355c != zU) {
            this.f9355c = zU;
            this.f9353a.n().v(new g4(this, zU));
        }
    }
}
