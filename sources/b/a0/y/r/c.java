package b.a0.y.r;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.foreground.SystemForegroundService;
import b.a0.h;
import b.a0.m;
import b.a0.y.l;
import b.a0.y.s.p;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class c implements b.a0.y.q.c, b.a0.y.b {
    public static final String l = m.e("SystemFgDispatcher");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b.a0.y.t.t.a f558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f559e = new Object();
    public String f;
    public final Map<String, h> g;
    public final Map<String, p> h;
    public final Set<p> i;
    public final b.a0.y.q.d j;
    public a k;

    public interface a {
    }

    public c(Context context) {
        this.f556b = context;
        l lVarB = l.b(this.f556b);
        this.f557c = lVarB;
        b.a0.y.t.t.a aVar = lVarB.f468d;
        this.f558d = aVar;
        this.f = null;
        this.g = new LinkedHashMap();
        this.i = new HashSet();
        this.h = new HashMap();
        this.j = new b.a0.y.q.d(this.f556b, aVar, this);
        this.f557c.f.b(this);
    }

    public static Intent b(Context context, String str, h hVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", hVar.f412a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", hVar.f413b);
        intent.putExtra("KEY_NOTIFICATION", hVar.f414c);
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent c(Context context, String str, h hVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", hVar.f412a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", hVar.f413b);
        intent.putExtra("KEY_NOTIFICATION", hVar.f414c);
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    @Override // b.a0.y.b
    public void a(String str, boolean z) {
        Map.Entry<String, h> next;
        synchronized (this.f559e) {
            p pVarRemove = this.h.remove(str);
            if (pVarRemove != null ? this.i.remove(pVarRemove) : false) {
                this.j.b(this.i);
            }
        }
        h hVarRemove = this.g.remove(str);
        if (str.equals(this.f) && this.g.size() > 0) {
            Iterator<Map.Entry<String, h>> it = this.g.entrySet().iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            this.f = next.getKey();
            if (this.k != null) {
                h value = next.getValue();
                ((SystemForegroundService) this.k).e(value.f412a, value.f413b, value.f414c);
                SystemForegroundService systemForegroundService = (SystemForegroundService) this.k;
                systemForegroundService.f356c.post(new e(systemForegroundService, value.f412a));
            }
        }
        a aVar = this.k;
        if (hVarRemove == null || aVar == null) {
            return;
        }
        m.c().a(l, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(hVarRemove.f412a), str, Integer.valueOf(hVarRemove.f413b)), new Throwable[0]);
        SystemForegroundService systemForegroundService2 = (SystemForegroundService) aVar;
        systemForegroundService2.f356c.post(new e(systemForegroundService2, hVarRemove.f412a));
    }

    @Override // b.a0.y.q.c
    public void d(List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            m.c().a(l, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
            l lVar = this.f557c;
            ((b.a0.y.t.t.b) lVar.f468d).f690a.execute(new b.a0.y.t.l(lVar, str, true));
        }
    }

    @Override // b.a0.y.q.c
    public void e(List<String> list) {
    }

    public final void f(Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        m.c().a(l, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (notification == null || this.k == null) {
            return;
        }
        this.g.put(stringExtra, new h(intExtra, notification, intExtra2));
        if (TextUtils.isEmpty(this.f)) {
            this.f = stringExtra;
            ((SystemForegroundService) this.k).e(intExtra, intExtra2, notification);
            return;
        }
        SystemForegroundService systemForegroundService = (SystemForegroundService) this.k;
        systemForegroundService.f356c.post(new d(systemForegroundService, intExtra, notification));
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator<Map.Entry<String, h>> it = this.g.entrySet().iterator();
        while (it.hasNext()) {
            i |= it.next().getValue().f413b;
        }
        h hVar = this.g.get(this.f);
        if (hVar != null) {
            ((SystemForegroundService) this.k).e(hVar.f412a, i, hVar.f414c);
        }
    }

    public void g() {
        this.k = null;
        synchronized (this.f559e) {
            this.j.c();
        }
        this.f557c.f.e(this);
    }
}
