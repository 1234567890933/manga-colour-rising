package b.a0.y.p.c;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import b.a0.c;
import b.a0.d;
import b.a0.m;
import b.a0.n;
import b.a0.q;
import b.a0.t;
import b.a0.y.e;
import b.a0.y.l;
import b.a0.y.s.g;
import b.a0.y.s.i;
import b.a0.y.s.p;
import b.a0.y.s.r;
import b.a0.y.t.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b implements e {
    public static final String f = m.e("SystemJobScheduler");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JobScheduler f521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f523e;

    public b(Context context, l lVar) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        a aVar = new a(context);
        this.f520b = context;
        this.f522d = lVar;
        this.f521c = jobScheduler;
        this.f523e = aVar;
    }

    public static void a(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            m.c().b(f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    public static List<Integer> d(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listE = e(context, jobScheduler);
        if (listE == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listE) {
            if (str.equals(g(jobInfo))) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    public static List<JobInfo> e(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            m.c().b(f, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static String g(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return extras.getString("EXTRA_WORK_SPEC_ID");
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // b.a0.y.e
    public void b(String str) {
        List<Integer> listD = d(this.f520b, this.f521c, str);
        if (listD == null || listD.isEmpty()) {
            return;
        }
        Iterator<Integer> it = listD.iterator();
        while (it.hasNext()) {
            a(this.f521c, it.next().intValue());
        }
        ((i) this.f522d.f467c.n()).c(str);
    }

    @Override // b.a0.y.e
    public void c(p... pVarArr) {
        int iB;
        List<Integer> listD;
        int iB2;
        WorkDatabase workDatabase = this.f522d.f467c;
        f fVar = new f(workDatabase);
        for (p pVar : pVarArr) {
            workDatabase.c();
            try {
                p pVarI = ((r) workDatabase.q()).i(pVar.f588a);
                if (pVarI == null) {
                    m.c().f(f, "Skipping scheduling " + pVar.f588a + " because it's no longer in the DB", new Throwable[0]);
                } else if (pVarI.f589b != t.ENQUEUED) {
                    m.c().f(f, "Skipping scheduling " + pVar.f588a + " because it is no longer enqueued", new Throwable[0]);
                } else {
                    g gVarA = ((i) workDatabase.n()).a(pVar.f588a);
                    if (gVarA != null) {
                        iB = gVarA.f574b;
                    } else {
                        Objects.requireNonNull(this.f522d.f466b);
                        iB = fVar.b(0, this.f522d.f466b.g);
                    }
                    if (gVarA == null) {
                        ((i) this.f522d.f467c.n()).b(new g(pVar.f588a, iB));
                    }
                    h(pVar, iB);
                    if (Build.VERSION.SDK_INT == 23 && (listD = d(this.f520b, this.f521c, pVar.f588a)) != null) {
                        int iIndexOf = listD.indexOf(Integer.valueOf(iB));
                        if (iIndexOf >= 0) {
                            listD.remove(iIndexOf);
                        }
                        if (listD.isEmpty()) {
                            Objects.requireNonNull(this.f522d.f466b);
                            iB2 = fVar.b(0, this.f522d.f466b.g);
                        } else {
                            iB2 = listD.get(0).intValue();
                        }
                        h(pVar, iB2);
                    }
                }
                workDatabase.k();
                workDatabase.g();
            } catch (Throwable th) {
                workDatabase.g();
                throw th;
            }
        }
    }

    @Override // b.a0.y.e
    public boolean f() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0070, code lost:
    
        if (r3 < 26) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h(p pVar, int i) {
        int i2;
        char c2;
        int i3;
        int i4 = Build.VERSION.SDK_INT;
        a aVar = this.f523e;
        Objects.requireNonNull(aVar);
        d dVar = pVar.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", pVar.f588a);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", pVar.c());
        JobInfo.Builder extras = new JobInfo.Builder(i, aVar.f519a).setRequiresCharging(dVar.f395b).setRequiresDeviceIdle(dVar.f396c).setExtras(persistableBundle);
        n nVar = dVar.f394a;
        if (i4 < 30 || nVar != n.TEMPORARILY_UNMETERED) {
            int iOrdinal = nVar.ordinal();
            if (iOrdinal == 0) {
                i2 = 0;
            } else if (iOrdinal == 1) {
                i2 = 1;
            } else if (iOrdinal == 2) {
                i2 = 2;
            } else if (iOrdinal != 3) {
                i2 = 4;
                if (iOrdinal == 4) {
                }
                m.c().a(a.f518b, String.format("API version too low. Cannot convert network type value %s", nVar), new Throwable[0]);
                i2 = 1;
            } else if (i4 >= 24) {
                i2 = 3;
            } else {
                m.c().a(a.f518b, String.format("API version too low. Cannot convert network type value %s", nVar), new Throwable[0]);
                i2 = 1;
            }
            extras.setRequiredNetworkType(i2);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!dVar.f396c) {
            extras.setBackoffCriteria(pVar.m, pVar.l == b.a0.a.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(pVar.a() - System.currentTimeMillis(), 0L);
        if (i4 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!pVar.q) {
            extras.setImportantWhileForeground(true);
        }
        if (i4 >= 24 && dVar.a()) {
            for (b.a0.e.a aVar2 : dVar.h.f401a) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(aVar2.f402a, aVar2.f403b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(dVar.f);
            extras.setTriggerContentMaxDelay(dVar.g);
        }
        extras.setPersisted(false);
        if (i4 >= 26) {
            extras.setRequiresBatteryNotLow(dVar.f397d);
            extras.setRequiresStorageNotLow(dVar.f398e);
        }
        boolean z = pVar.k > 0;
        boolean z2 = jMax > 0;
        if (b.i.b.e.A() && pVar.q && !z && !z2) {
            extras.setExpedited(true);
        }
        JobInfo jobInfoBuild = extras.build();
        m mVarC = m.c();
        String str = f;
        mVarC.a(str, String.format("Scheduling work ID %s Job ID %s", pVar.f588a, Integer.valueOf(i)), new Throwable[0]);
        try {
            if (this.f521c.schedule(jobInfoBuild) == 0) {
                m.c().f(str, String.format("Unable to schedule work ID %s", pVar.f588a), new Throwable[0]);
                if (pVar.q && pVar.r == q.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    pVar.q = false;
                    m.c().a(str, String.format("Scheduling a non-expedited job (work ID %s)", pVar.f588a), new Throwable[0]);
                    h(pVar, i);
                }
            }
        } catch (IllegalStateException e2) {
            List<JobInfo> listE = e(this.f520b, this.f521c);
            int size = listE != null ? listE.size() : 0;
            Locale locale = Locale.getDefault();
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(size);
            objArr[1] = Integer.valueOf(((ArrayList) ((r) this.f522d.f467c.q()).e()).size());
            c cVar = this.f522d.f466b;
            if (i4 == 23) {
                c2 = 2;
                i3 = cVar.h / 2;
            } else {
                c2 = 2;
                i3 = cVar.h;
            }
            objArr[c2] = Integer.valueOf(i3);
            String str2 = String.format(locale, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", objArr);
            m.c().b(f, str2, new Throwable[0]);
            throw new IllegalStateException(str2, e2);
        } catch (Throwable th) {
            m.c().b(f, String.format("Unable to schedule %s", pVar), th);
        }
    }
}
