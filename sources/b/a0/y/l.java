package b.a0.y;

import android.app.ActivityManager;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.utils.ForceStopRunnable;
import b.a0.u;
import b.a0.y.s.r;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class l extends u {
    public static l j;
    public static l k;
    public static final Object l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b.a0.c f466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WorkDatabase f467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b.a0.y.t.t.a f468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<e> f469e;
    public d f;
    public b.a0.y.t.h g;
    public boolean h;
    public BroadcastReceiver.PendingResult i;

    static {
        b.a0.m.e("WorkManagerImpl");
        j = null;
        k = null;
        l = new Object();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:34:0x011f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0154  */
    /* JADX WARN: Code duplicated, block: B:42:0x017d  */
    /* JADX WARN: Code duplicated, block: B:43:0x017f A[Catch: InstantiationException -> 0x025b, IllegalAccessException -> 0x0272, ClassNotFoundException -> 0x0289, TryCatch #3 {ClassNotFoundException -> 0x0289, IllegalAccessException -> 0x0272, InstantiationException -> 0x025b, blocks: (B:40:0x0177, B:44:0x0193, B:43:0x017f), top: B:81:0x0177 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:51:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x017f, please report this as an issue */
    public l(Context context, b.a0.c cVar, b.a0.y.t.t.a aVar) {
        b.s.f.a aVar2;
        Executor executor;
        b.s.a aVar3;
        ActivityManager activityManager;
        b.s.f.c cVar2;
        Class<T> cls;
        String name;
        String str;
        String str2;
        b.u.a.c cVarF;
        boolean z;
        b.a0.m.a aVar4;
        Context applicationContext;
        boolean z2 = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        Context applicationContext2 = context.getApplicationContext();
        b.a0.y.t.j jVar = ((b.a0.y.t.t.b) aVar).f690a;
        int i = WorkDatabase.k;
        if (z2) {
            aVar2 = new b.s.f.a(applicationContext2, WorkDatabase.class, null);
            aVar2.h = true;
        } else {
            String str3 = k.f463a;
            aVar2 = new b.s.f.a(applicationContext2, WorkDatabase.class, "androidx.work.workdb");
            aVar2.g = new h(applicationContext2);
        }
        aVar2.f2039e = jVar;
        i iVar = new i();
        if (aVar2.f2038d == null) {
            aVar2.f2038d = new ArrayList<>();
        }
        aVar2.f2038d.add(iVar);
        aVar2.a(j.f456a);
        aVar2.a(new j.h(applicationContext2, 2, 3));
        aVar2.a(j.f457b);
        aVar2.a(j.f458c);
        aVar2.a(new j.h(applicationContext2, 5, 6));
        aVar2.a(j.f459d);
        aVar2.a(j.f460e);
        aVar2.a(j.f);
        aVar2.a(new j.i(applicationContext2));
        aVar2.a(new j.h(applicationContext2, 10, 11));
        aVar2.a(j.g);
        aVar2.i = false;
        aVar2.j = true;
        b.s.f.c cVar3 = b.s.f.c.WRITE_AHEAD_LOGGING;
        Context context2 = aVar2.f2037c;
        if (context2 == null) {
            throw new IllegalArgumentException("Cannot provide null context for the database.");
        }
        if (aVar2.f2035a == null) {
            throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
        }
        Executor executor2 = aVar2.f2039e;
        try {
            if (executor2 != null || aVar2.f != null) {
                if (executor2 != null && aVar2.f == null) {
                    aVar2.f = executor2;
                } else if (executor2 == null && (executor = aVar2.f) != null) {
                }
                if (aVar2.g == null) {
                    aVar2.g = new b.u.a.f.d();
                }
                String str4 = aVar2.f2036b;
                b.u.a.c.InterfaceC0045c interfaceC0045c = aVar2.g;
                b.s.f.d dVar = aVar2.k;
                ArrayList<b.s.f.b> arrayList = aVar2.f2038d;
                boolean z3 = aVar2.h;
                activityManager = (ActivityManager) context2.getSystemService("activity");
                if (activityManager != null || activityManager.isLowRamDevice()) {
                    cVar2 = b.s.f.c.TRUNCATE;
                } else {
                    cVar2 = cVar3;
                }
                aVar3 = new b.s.a(context2, str4, interfaceC0045c, dVar, arrayList, z3, cVar2, aVar2.f2039e, aVar2.f, false, aVar2.i, aVar2.j, null, null, null);
                cls = aVar2.f2035a;
                name = cls.getPackage().getName();
                String canonicalName = cls.getCanonicalName();
                str = (name.isEmpty() ? canonicalName : canonicalName.substring(name.length() + 1)).replace('.', '_') + "_Impl";
                if (name.isEmpty()) {
                    str2 = str;
                } else {
                    str2 = name + "." + str;
                }
                b.s.f fVar = (b.s.f) Class.forName(str2).newInstance();
                cVarF = fVar.f(aVar3);
                fVar.f2032c = cVarF;
                if (cVarF instanceof b.s.i) {
                    ((b.s.i) cVarF).g = aVar3;
                }
                if (aVar3.g == cVar3) {
                    z = true;
                } else {
                    z = false;
                }
                cVarF.setWriteAheadLoggingEnabled(z);
                fVar.g = aVar3.f2013e;
                fVar.f2031b = aVar3.h;
                new ArrayDeque();
                fVar.f2034e = aVar3.f;
                fVar.f = z;
                WorkDatabase workDatabase = (WorkDatabase) fVar;
                Context applicationContext3 = context.getApplicationContext();
                aVar4 = new b.a0.m.a(cVar.f);
                synchronized (b.a0.m.class) {
                    b.a0.m.f416a = aVar4;
                }
                String str5 = f.f449a;
                b.a0.y.p.c.b bVar = new b.a0.y.p.c.b(applicationContext3, this);
                b.a0.y.t.g.a(applicationContext3, SystemJobService.class, true);
                b.a0.m.c().a(f.f449a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
                List<e> listAsList = Arrays.asList(bVar, new b.a0.y.p.a.c(applicationContext3, cVar, aVar, this));
                d dVar2 = new d(context, cVar, aVar, workDatabase, listAsList);
                applicationContext = context.getApplicationContext();
                this.f465a = applicationContext;
                this.f466b = cVar;
                this.f468d = aVar;
                this.f467c = workDatabase;
                this.f469e = listAsList;
                this.f = dVar2;
                this.g = new b.a0.y.t.h(workDatabase);
                this.h = false;
                if (Build.VERSION.SDK_INT < 24 && applicationContext.isDeviceProtectedStorage()) {
                    throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
                }
                ((b.a0.y.t.t.b) this.f468d).f690a.execute(new ForceStopRunnable(applicationContext, this));
                return;
            }
            executor = b.c.a.a.a.f1111d;
            aVar2.f = executor;
            if (name.isEmpty()) {
                str2 = str;
            } else {
                str2 = name + "." + str;
            }
            b.s.f fVar2 = (b.s.f) Class.forName(str2).newInstance();
            cVarF = fVar2.f(aVar3);
            fVar2.f2032c = cVarF;
            if (cVarF instanceof b.s.i) {
                ((b.s.i) cVarF).g = aVar3;
            }
            if (aVar3.g == cVar3) {
                z = true;
            } else {
                z = false;
            }
            cVarF.setWriteAheadLoggingEnabled(z);
            fVar2.g = aVar3.f2013e;
            fVar2.f2031b = aVar3.h;
            new ArrayDeque();
            fVar2.f2034e = aVar3.f;
            fVar2.f = z;
            WorkDatabase workDatabase2 = (WorkDatabase) fVar2;
            Context applicationContext4 = context.getApplicationContext();
            aVar4 = new b.a0.m.a(cVar.f);
            synchronized (b.a0.m.class) {
                b.a0.m.f416a = aVar4;
                String str6 = f.f449a;
                b.a0.y.p.c.b bVar2 = new b.a0.y.p.c.b(applicationContext4, this);
                b.a0.y.t.g.a(applicationContext4, SystemJobService.class, true);
                b.a0.m.c().a(f.f449a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
                List<e> listAsList2 = Arrays.asList(bVar2, new b.a0.y.p.a.c(applicationContext4, cVar, aVar, this));
                d dVar3 = new d(context, cVar, aVar, workDatabase2, listAsList2);
                applicationContext = context.getApplicationContext();
                this.f465a = applicationContext;
                this.f466b = cVar;
                this.f468d = aVar;
                this.f467c = workDatabase2;
                this.f469e = listAsList2;
                this.f = dVar3;
                this.g = new b.a0.y.t.h(workDatabase2);
                this.h = false;
                if (Build.VERSION.SDK_INT < 24) {
                }
                ((b.a0.y.t.t.b) this.f468d).f690a.execute(new ForceStopRunnable(applicationContext, this));
                return;
            }
        } catch (ClassNotFoundException unused) {
            StringBuilder sbJ = c.a.a.a.a.j("cannot find implementation for ");
            sbJ.append(cls.getCanonicalName());
            sbJ.append(". ");
            sbJ.append(str);
            sbJ.append(" does not exist");
            throw new RuntimeException(sbJ.toString());
        } catch (IllegalAccessException unused2) {
            StringBuilder sbJ2 = c.a.a.a.a.j("Cannot access the constructor");
            sbJ2.append(cls.getCanonicalName());
            throw new RuntimeException(sbJ2.toString());
        } catch (InstantiationException unused3) {
            StringBuilder sbJ3 = c.a.a.a.a.j("Failed to create an instance of ");
            sbJ3.append(cls.getCanonicalName());
            throw new RuntimeException(sbJ3.toString());
        }
        aVar2.f2039e = executor;
        if (aVar2.g == null) {
            aVar2.g = new b.u.a.f.d();
        }
        String str7 = aVar2.f2036b;
        b.u.a.c.InterfaceC0045c interfaceC0045c2 = aVar2.g;
        b.s.f.d dVar4 = aVar2.k;
        ArrayList<b.s.f.b> arrayList2 = aVar2.f2038d;
        boolean z4 = aVar2.h;
        activityManager = (ActivityManager) context2.getSystemService("activity");
        if (activityManager != null) {
            cVar2 = b.s.f.c.TRUNCATE;
        } else {
            cVar2 = b.s.f.c.TRUNCATE;
        }
        aVar3 = new b.s.a(context2, str7, interfaceC0045c2, dVar4, arrayList2, z4, cVar2, aVar2.f2039e, aVar2.f, false, aVar2.i, aVar2.j, null, null, null);
        cls = aVar2.f2035a;
        name = cls.getPackage().getName();
        String canonicalName2 = cls.getCanonicalName();
        if (name.isEmpty()) {
        }
        str = (name.isEmpty() ? canonicalName2 : canonicalName2.substring(name.length() + 1)).replace('.', '_') + "_Impl";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static l b(Context context) {
        l lVarB;
        Object obj = l;
        synchronized (obj) {
            synchronized (obj) {
                lVarB = j;
                if (lVarB == null) {
                    lVarB = k;
                }
            }
            return lVarB;
        }
        if (lVarB == null) {
            Context applicationContext = context.getApplicationContext();
            if (!(applicationContext instanceof b.a0.c.b)) {
                throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
            }
            c(applicationContext, ((b.a0.c.b) applicationContext).a());
            lVarB = b(applicationContext);
        }
        return lVarB;
    }

    public static void c(Context context, b.a0.c cVar) {
        synchronized (l) {
            l lVar = j;
            if (lVar != null && k != null) {
                throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
            }
            if (lVar == null) {
                Context applicationContext = context.getApplicationContext();
                if (k == null) {
                    k = new l(applicationContext, cVar, new b.a0.y.t.t.b(cVar.f390b));
                }
                j = k;
            }
        }
    }

    public void d() {
        synchronized (l) {
            this.h = true;
            BroadcastReceiver.PendingResult pendingResult = this.i;
            if (pendingResult != null) {
                pendingResult.finish();
                this.i = null;
            }
        }
    }

    public void e() {
        List<JobInfo> listE;
        Context context = this.f465a;
        String str = b.a0.y.p.c.b.f;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (listE = b.a0.y.p.c.b.e(context, jobScheduler)) != null && !listE.isEmpty()) {
            Iterator<JobInfo> it = listE.iterator();
            while (it.hasNext()) {
                b.a0.y.p.c.b.a(jobScheduler, it.next().getId());
            }
        }
        r rVar = (r) this.f467c.q();
        rVar.f595a.b();
        b.u.a.f.f fVarA = rVar.i.a();
        rVar.f595a.c();
        try {
            fVarA.a();
            rVar.f595a.k();
            rVar.f595a.g();
            b.s.j jVar = rVar.i;
            if (fVarA == jVar.f2060c) {
                jVar.f2058a.set(false);
            }
            f.a(this.f466b, this.f467c, this.f469e);
        } catch (Throwable th) {
            rVar.f595a.g();
            rVar.i.c(fVarA);
            throw th;
        }
    }

    public void f(String str) {
        b.a0.y.t.t.a aVar = this.f468d;
        ((b.a0.y.t.t.b) aVar).f690a.execute(new b.a0.y.t.l(this, str, false));
    }
}
