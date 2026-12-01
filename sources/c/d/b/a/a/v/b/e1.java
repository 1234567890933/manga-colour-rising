package c.d.b.a.a.v.b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import c.d.b.a.e.a.pm;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (pm.f6701b) {
            pm.f6702c = false;
            pm.f6703d = false;
            b.v.c.t1("Ad debug logging enablement is out of date.");
        }
        b.v.c.t0(context);
    }
}
