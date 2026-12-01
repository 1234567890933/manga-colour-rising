package c.d.b.a.a.v.b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.w2;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class q0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f3112e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3110c = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public final Map<BroadcastReceiver, IntentFilter> f3109b = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    public final BroadcastReceiver f3108a = new p0(this);

    public final synchronized void a(Context context) {
        if (this.f3110c) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        this.f3112e = applicationContext;
        if (applicationContext == null) {
            this.f3112e = context;
        }
        w2.a(this.f3112e);
        this.f3111d = ((Boolean) ct2.j.f.a(w2.P1)).booleanValue();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        this.f3112e.registerReceiver(this.f3108a, intentFilter);
        this.f3110c = true;
    }

    public final synchronized void b(Context context, BroadcastReceiver broadcastReceiver) {
        if (this.f3111d) {
            this.f3109b.remove(broadcastReceiver);
        } else {
            context.unregisterReceiver(broadcastReceiver);
        }
    }
}
