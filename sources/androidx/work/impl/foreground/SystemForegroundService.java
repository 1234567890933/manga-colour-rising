package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import b.a0.m;
import b.a0.y.l;
import b.a0.y.r.c;
import b.a0.y.t.t.b;
import b.p.j;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends j implements c.a {
    public static final String g = m.e("SystemFgService");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f358e;
    public NotificationManager f;

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Notification f360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f361d;

        public a(int i, Notification notification, int i2) {
            this.f359b = i;
            this.f360c = notification;
            this.f361d = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT >= 29) {
                SystemForegroundService.this.startForeground(this.f359b, this.f360c, this.f361d);
            } else {
                SystemForegroundService.this.startForeground(this.f359b, this.f360c);
            }
        }
    }

    public final void c() {
        this.f356c = new Handler(Looper.getMainLooper());
        this.f = (NotificationManager) getApplicationContext().getSystemService("notification");
        c cVar = new c(getApplicationContext());
        this.f358e = cVar;
        if (cVar.k != null) {
            m.c().b(c.l, "A callback already exists.", new Throwable[0]);
        } else {
            cVar.k = this;
        }
    }

    public void e(int i, int i2, Notification notification) {
        this.f356c.post(new a(i, notification, i2));
    }

    @Override // b.p.j, android.app.Service
    public void onCreate() {
        super.onCreate();
        c();
    }

    @Override // b.p.j, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f358e.g();
    }

    @Override // b.p.j, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.f357d) {
            m.c().d(g, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            this.f358e.g();
            c();
            this.f357d = false;
        }
        if (intent == null) {
            return 3;
        }
        c cVar = this.f358e;
        Objects.requireNonNull(cVar);
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            m.c().d(c.l, String.format("Started foreground service %s", intent), new Throwable[0]);
            String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            WorkDatabase workDatabase = cVar.f557c.f467c;
            ((b) cVar.f558d).f690a.execute(new b.a0.y.r.b(cVar, workDatabase, stringExtra));
        } else if (!"ACTION_NOTIFY".equals(action)) {
            if ("ACTION_CANCEL_WORK".equals(action)) {
                m.c().d(c.l, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
                String stringExtra2 = intent.getStringExtra("KEY_WORKSPEC_ID");
                if (stringExtra2 == null || TextUtils.isEmpty(stringExtra2)) {
                    return 3;
                }
                l lVar = cVar.f557c;
                UUID uuidFromString = UUID.fromString(stringExtra2);
                Objects.requireNonNull(lVar);
                ((b) lVar.f468d).f690a.execute(new b.a0.y.t.a(lVar, uuidFromString));
                return 3;
            }
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            m.c().d(c.l, "Stopping foreground service", new Throwable[0]);
            c.a aVar = cVar.k;
            if (aVar == null) {
                return 3;
            }
            SystemForegroundService systemForegroundService = (SystemForegroundService) aVar;
            systemForegroundService.f357d = true;
            m.c().a(g, "All commands completed.", new Throwable[0]);
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf();
            return 3;
        }
        cVar.f(intent);
        return 3;
    }
}
