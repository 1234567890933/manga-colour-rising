package b.a0.y.q.f;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import b.a0.m;

/* JADX INFO: loaded from: classes.dex */
public class b extends c<Boolean> {
    public static final String i = m.e("BatteryNotLowTracker");

    public b(Context context, b.a0.y.t.t.a aVar) {
        super(context, aVar);
    }

    @Override // b.a0.y.q.f.d
    public Object a() {
        Intent intentRegisterReceiver = this.f540b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            return Boolean.valueOf(intentRegisterReceiver.getIntExtra("status", -1) == 1 || ((float) intentRegisterReceiver.getIntExtra("level", -1)) / ((float) intentRegisterReceiver.getIntExtra("scale", -1)) > 0.15f);
        }
        m.c().b(i, "getInitialState - null intent received", new Throwable[0]);
        return null;
    }

    @Override // b.a0.y.q.f.c
    public IntentFilter f() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        return intentFilter;
    }

    @Override // b.a0.y.q.f.c
    public void g(Context context, Intent intent) {
        Boolean bool;
        if (intent.getAction() == null) {
            return;
        }
        m.c().a(i, String.format("Received %s", intent.getAction()), new Throwable[0]);
        String action = intent.getAction();
        action.hashCode();
        if (action.equals("android.intent.action.BATTERY_OKAY")) {
            bool = Boolean.TRUE;
        } else if (!action.equals("android.intent.action.BATTERY_LOW")) {
            return;
        } else {
            bool = Boolean.FALSE;
        }
        c(bool);
    }
}
