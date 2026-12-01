package b.a0.y.p.b;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import b.a0.m;
import b.a0.y.l;
import b.a0.y.t.j;
import b.a0.y.t.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class e implements b.a0.y.b {
    public static final String l = m.e("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b.a0.y.t.t.a f510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b.a0.y.d f512e;
    public final l f;
    public final b.a0.y.p.b.b g;
    public final Handler h;
    public final List<Intent> i;
    public Intent j;
    public c k;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar;
            d dVar;
            synchronized (e.this.i) {
                e eVar2 = e.this;
                eVar2.j = eVar2.i.get(0);
            }
            Intent intent = e.this.j;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = e.this.j.getIntExtra("KEY_START_ID", 0);
                m mVarC = m.c();
                String str = e.l;
                mVarC.a(str, String.format("Processing command %s, %s", e.this.j, Integer.valueOf(intExtra)), new Throwable[0]);
                PowerManager.WakeLock wakeLockA = b.a0.y.t.m.a(e.this.f509b, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                try {
                    m.c().a(str, String.format("Acquiring operation wake lock (%s) %s", action, wakeLockA), new Throwable[0]);
                    wakeLockA.acquire();
                    e eVar3 = e.this;
                    eVar3.g.e(eVar3.j, intExtra, eVar3);
                    m.c().a(str, String.format("Releasing operation wake lock (%s) %s", action, wakeLockA), new Throwable[0]);
                    wakeLockA.release();
                    eVar = e.this;
                    dVar = new d(eVar);
                } catch (Throwable th) {
                    try {
                        m mVarC2 = m.c();
                        String str2 = e.l;
                        mVarC2.b(str2, "Unexpected error in onHandleIntent", th);
                        m.c().a(str2, String.format("Releasing operation wake lock (%s) %s", action, wakeLockA), new Throwable[0]);
                        wakeLockA.release();
                        eVar = e.this;
                        dVar = new d(eVar);
                    } catch (Throwable th2) {
                        m.c().a(e.l, String.format("Releasing operation wake lock (%s) %s", action, wakeLockA), new Throwable[0]);
                        wakeLockA.release();
                        e eVar4 = e.this;
                        eVar4.h.post(new d(eVar4));
                        throw th2;
                    }
                }
                eVar.h.post(dVar);
            }
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e f514b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Intent f515c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f516d;

        public b(e eVar, Intent intent, int i) {
            this.f514b = eVar;
            this.f515c = intent;
            this.f516d = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f514b.b(this.f515c, this.f516d);
        }
    }

    public interface c {
    }

    public static class d implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e f517b;

        public d(e eVar) {
            this.f517b = eVar;
        }

        /* JADX WARN: Code duplicated, block: B:37:0x0098 A[Catch: all -> 0x00a8, TryCatch #2 {, blocks: (B:4:0x0019, B:6:0x001e, B:8:0x0043, B:9:0x0047, B:10:0x004e, B:11:0x004f, B:12:0x0059, B:19:0x0068, B:21:0x0070, B:22:0x0072, B:29:0x0080, B:32:0x0091, B:40:0x00a3, B:36:0x0097, B:37:0x0098, B:39:0x00a0, B:44:0x00a7, B:23:0x0073, B:27:0x007d, B:13:0x005a, B:17:0x0065), top: B:52:0x0019, inners: #0, #1 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00a0 A[Catch: all -> 0x00a8, TryCatch #2 {, blocks: (B:4:0x0019, B:6:0x001e, B:8:0x0043, B:9:0x0047, B:10:0x004e, B:11:0x004f, B:12:0x0059, B:19:0x0068, B:21:0x0070, B:22:0x0072, B:29:0x0080, B:32:0x0091, B:40:0x00a3, B:36:0x0097, B:37:0x0098, B:39:0x00a0, B:44:0x00a7, B:23:0x0073, B:27:0x007d, B:13:0x005a, B:17:0x0065), top: B:52:0x0019, inners: #0, #1 }] */
        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            e eVar = this.f517b;
            Objects.requireNonNull(eVar);
            m mVarC = m.c();
            String str = e.l;
            mVarC.a(str, "Checking if commands are complete.", new Throwable[0]);
            eVar.c();
            synchronized (eVar.i) {
                boolean z2 = true;
                if (eVar.j != null) {
                    m.c().a(str, String.format("Removing command %s", eVar.j), new Throwable[0]);
                    if (!eVar.i.remove(0).equals(eVar.j)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    eVar.j = null;
                }
                j jVar = ((b.a0.y.t.t.b) eVar.f510c).f690a;
                b.a0.y.p.b.b bVar = eVar.g;
                synchronized (bVar.f499d) {
                    z = !bVar.f498c.isEmpty();
                }
                if (!z && eVar.i.isEmpty()) {
                    synchronized (jVar.f621d) {
                        if (jVar.f619b.isEmpty()) {
                            z2 = false;
                        }
                    }
                    if (!z2) {
                        m.c().a(str, "No more commands & intents.", new Throwable[0]);
                        c cVar = eVar.k;
                        if (cVar != null) {
                            ((SystemAlarmService) cVar).e();
                        }
                    } else if (!eVar.i.isEmpty()) {
                        eVar.e();
                    }
                } else if (!eVar.i.isEmpty()) {
                    eVar.e();
                }
            }
        }
    }

    public e(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f509b = applicationContext;
        this.g = new b.a0.y.p.b.b(applicationContext);
        this.f511d = new r();
        l lVarB = l.b(context);
        this.f = lVarB;
        b.a0.y.d dVar = lVarB.f;
        this.f512e = dVar;
        this.f510c = lVarB.f468d;
        dVar.b(this);
        this.i = new ArrayList();
        this.j = null;
        this.h = new Handler(Looper.getMainLooper());
    }

    @Override // b.a0.y.b
    public void a(String str, boolean z) {
        Context context = this.f509b;
        String str2 = b.a0.y.p.b.b.f496e;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        this.h.post(new b(this, intent, 0));
    }

    public boolean b(Intent intent, int i) {
        boolean z;
        m mVarC = m.c();
        String str = l;
        mVarC.a(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i)), new Throwable[0]);
        c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            m.c().f(str, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            c();
            synchronized (this.i) {
                Iterator<Intent> it = this.i.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if ("ACTION_CONSTRAINTS_CHANGED".equals(it.next().getAction())) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                return false;
            }
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.i) {
            boolean z2 = this.i.isEmpty() ? false : true;
            this.i.add(intent);
            if (!z2) {
                e();
            }
        }
        return true;
    }

    public final void c() {
        if (this.h.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    public void d() {
        m.c().a(l, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.f512e.e(this);
        r rVar = this.f511d;
        if (!rVar.f657b.isShutdown()) {
            rVar.f657b.shutdownNow();
        }
        this.k = null;
    }

    public final void e() {
        c();
        PowerManager.WakeLock wakeLockA = b.a0.y.t.m.a(this.f509b, "ProcessCommand");
        try {
            wakeLockA.acquire();
            b.a0.y.t.t.a aVar = this.f.f468d;
            ((b.a0.y.t.t.b) aVar).f690a.execute(new a());
        } finally {
            wakeLockA.release();
        }
    }
}
