package b.a0.y.q.f;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import b.a0.m;

/* JADX INFO: loaded from: classes.dex */
public class a extends c<Boolean> {
    public static final String i = m.e("BatteryChrgTracker");

    public a(Context context, b.a0.y.t.t.a aVar) {
        super(context, aVar);
    }

    @Override // b.a0.y.q.f.d
    public Object a() {
        Intent intentRegisterReceiver = this.f540b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            m.c().b(i, "getInitialState - null intent received", new Throwable[0]);
            return null;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return Boolean.valueOf(intExtra == 2 || intExtra == 5);
    }

    @Override // b.a0.y.q.f.c
    public IntentFilter f() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.CHARGING");
        intentFilter.addAction("android.os.action.DISCHARGING");
        return intentFilter;
    }

    @Override // b.a0.y.q.f.c
    public void g(Context context, Intent intent) {
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = Boolean.TRUE;
        String action = intent.getAction();
        if (action == null) {
        }
        byte b2 = 1;
        m.c().a(i, String.format("Received %s", action), new Throwable[0]);
        switch (action.hashCode()) {
            case -1886648615:
                b2 = !action.equals("android.intent.action.ACTION_POWER_DISCONNECTED") ? (byte) -1 : (byte) 0;
                break;
            case -54942926:
                if (!action.equals("android.os.action.DISCHARGING")) {
                    b2 = -1;
                }
                break;
            case 948344062:
                b2 = !action.equals("android.os.action.CHARGING") ? (byte) -1 : (byte) 2;
                break;
            case 1019184907:
                b2 = !action.equals("android.intent.action.ACTION_POWER_CONNECTED") ? (byte) -1 : (byte) 3;
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
            case 1:
                c(bool);
                break;
            case 2:
            case 3:
                c(bool2);
                break;
        }
    }
}
