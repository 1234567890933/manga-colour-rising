package b.a0.y;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public class d implements b, b.a0.y.r.a {
    public static final String m = b.a0.m.e("Processor");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b.a0.c f444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b.a0.y.t.t.a f445e;
    public WorkDatabase f;
    public List<e> i;
    public Map<String, o> h = new HashMap();
    public Map<String, o> g = new HashMap();
    public Set<String> j = new HashSet();
    public final List<b> k = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PowerManager.WakeLock f442b = null;
    public final Object l = new Object();

    public static class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b f446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f447c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c.d.c.a.a.a<Boolean> f448d;

        public a(b bVar, String str, c.d.c.a.a.a<Boolean> aVar) {
            this.f446b = bVar;
            this.f447c = str;
            this.f448d = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zBooleanValue;
            try {
                zBooleanValue = ((Boolean) ((b.a0.y.t.s.a) this.f448d).get()).booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                zBooleanValue = true;
            }
            this.f446b.a(this.f447c, zBooleanValue);
        }
    }

    public d(Context context, b.a0.c cVar, b.a0.y.t.t.a aVar, WorkDatabase workDatabase, List<e> list) {
        this.f443c = context;
        this.f444d = cVar;
        this.f445e = aVar;
        this.f = workDatabase;
        this.i = list;
    }

    public static boolean c(String str, o oVar) {
        boolean zIsDone;
        if (oVar == null) {
            b.a0.m.c().a(m, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
            return false;
        }
        oVar.t = true;
        oVar.i();
        c.d.c.a.a.a<ListenableWorker.a> aVar = oVar.s;
        if (aVar != null) {
            zIsDone = ((b.a0.y.t.s.a) aVar).isDone();
            ((b.a0.y.t.s.a) oVar.s).cancel(true);
        } else {
            zIsDone = false;
        }
        ListenableWorker listenableWorker = oVar.g;
        if (listenableWorker == null || zIsDone) {
            b.a0.m.c().a(o.u, String.format("WorkSpec %s is already done. Not interrupting.", oVar.f), new Throwable[0]);
        } else {
            listenableWorker.stop();
        }
        b.a0.m.c().a(m, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
        return true;
    }

    @Override // b.a0.y.b
    public void a(String str, boolean z) {
        synchronized (this.l) {
            this.h.remove(str);
            b.a0.m.c().a(m, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z)), new Throwable[0]);
            Iterator<b> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().a(str, z);
            }
        }
    }

    public void b(b bVar) {
        synchronized (this.l) {
            this.k.add(bVar);
        }
    }

    public boolean d(String str) {
        boolean z;
        synchronized (this.l) {
            z = this.h.containsKey(str) || this.g.containsKey(str);
        }
        return z;
    }

    public void e(b bVar) {
        synchronized (this.l) {
            this.k.remove(bVar);
        }
    }

    public void f(String str, b.a0.h hVar) {
        synchronized (this.l) {
            b.a0.m.c().d(m, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
            o oVarRemove = this.h.remove(str);
            if (oVarRemove != null) {
                if (this.f442b == null) {
                    PowerManager.WakeLock wakeLockA = b.a0.y.t.m.a(this.f443c, "ProcessorForegroundLck");
                    this.f442b = wakeLockA;
                    wakeLockA.acquire();
                }
                this.g.put(str, oVarRemove);
                Intent intentC = b.a0.y.r.c.c(this.f443c, str, hVar);
                Context context = this.f443c;
                Object obj = b.i.c.a.f1379a;
                if (Build.VERSION.SDK_INT >= 26) {
                    b.i.c.a.f.a(context, intentC);
                } else {
                    context.startService(intentC);
                }
            }
        }
    }

    public boolean g(String str, WorkerParameters.a aVar) {
        synchronized (this.l) {
            if (d(str)) {
                b.a0.m.c().a(m, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                return false;
            }
            o.a aVar2 = new o.a(this.f443c, this.f444d, this.f445e, this, this.f, str);
            aVar2.g = this.i;
            if (aVar != null) {
                aVar2.h = aVar;
            }
            o oVar = new o(aVar2);
            b.a0.y.t.s.c<Boolean> cVar = oVar.r;
            cVar.b(new a(this, str, cVar), ((b.a0.y.t.t.b) this.f445e).f692c);
            this.h.put(str, oVar);
            ((b.a0.y.t.t.b) this.f445e).f690a.execute(oVar);
            b.a0.m.c().a(m, String.format("%s: processing %s", d.class.getSimpleName(), str), new Throwable[0]);
            return true;
        }
    }

    public final void h() {
        synchronized (this.l) {
            if (!(!this.g.isEmpty())) {
                Context context = this.f443c;
                String str = b.a0.y.r.c.l;
                Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                intent.setAction("ACTION_STOP_FOREGROUND");
                try {
                    this.f443c.startService(intent);
                } catch (Throwable th) {
                    b.a0.m.c().b(m, "Unable to stop foreground service", th);
                }
                PowerManager.WakeLock wakeLock = this.f442b;
                if (wakeLock != null) {
                    wakeLock.release();
                    this.f442b = null;
                }
            }
        }
    }

    public boolean i(String str) {
        boolean zC;
        synchronized (this.l) {
            b.a0.m.c().a(m, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            zC = c(str, this.g.remove(str));
        }
        return zC;
    }

    public boolean j(String str) {
        boolean zC;
        synchronized (this.l) {
            b.a0.m.c().a(m, String.format("Processor stopping background work %s", str), new Throwable[0]);
            zC = c(str, this.h.remove(str));
        }
        return zC;
    }
}
