package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import b.a0.m;
import b.a0.y.p.b.e;
import b.p.j;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends j implements e.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f349e = m.e("SystemAlarmService");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f351d;

    public final void c() {
        e eVar = new e(this);
        this.f350c = eVar;
        if (eVar.k != null) {
            m.c().b(e.l, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            eVar.k = this;
        }
    }

    public void e() {
        this.f351d = true;
        m.c().a(f349e, "All commands completed in dispatcher", new Throwable[0]);
        String str = b.a0.y.t.m.f632a;
        HashMap map = new HashMap();
        WeakHashMap<PowerManager.WakeLock, String> weakHashMap = b.a0.y.t.m.f633b;
        synchronized (weakHashMap) {
            map.putAll(weakHashMap);
        }
        for (PowerManager.WakeLock wakeLock : map.keySet()) {
            if (wakeLock != null && wakeLock.isHeld()) {
                m.c().f(b.a0.y.t.m.f632a, String.format("WakeLock held for %s", map.get(wakeLock)), new Throwable[0]);
            }
        }
        stopSelf();
    }

    @Override // b.p.j, android.app.Service
    public void onCreate() {
        super.onCreate();
        c();
        this.f351d = false;
    }

    @Override // b.p.j, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f351d = true;
        this.f350c.d();
    }

    @Override // b.p.j, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.f351d) {
            m.c().d(f349e, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.f350c.d();
            c();
            this.f351d = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f350c.b(intent, i2);
        return 3;
    }
}
