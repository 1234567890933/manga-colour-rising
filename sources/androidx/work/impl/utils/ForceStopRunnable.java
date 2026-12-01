package androidx.work.impl.utils;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import b.a0.c;
import b.a0.m;
import b.a0.t;
import b.a0.y.k;
import b.a0.y.l;
import b.a0.y.p.c.b;
import b.a0.y.s.d;
import b.a0.y.s.f;
import b.a0.y.s.i;
import b.a0.y.s.n;
import b.a0.y.s.o;
import b.a0.y.s.p;
import b.a0.y.s.q;
import b.a0.y.s.r;
import b.i.b.e;
import b.s.h;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f363e = m.e("ForceStopRunnable");
    public static final long f = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f366d = 0;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f367a = m.e("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            m mVarC = m.c();
            String str = f367a;
            if (((m.a) mVarC).f417b <= 2) {
                Log.v(str, "Rescheduling alarm that keeps track of force-stops.");
            }
            ForceStopRunnable.d(context);
        }
    }

    public ForceStopRunnable(Context context, l lVar) {
        this.f364b = context.getApplicationContext();
        this.f365c = lVar;
    }

    public static PendingIntent b(Context context, int i) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return PendingIntent.getBroadcast(context, -1, intent, i);
    }

    @SuppressLint({"ClassVerificationFailure"})
    public static void d(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentB = b(context, e.A() ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentB);
        }
    }

    /* JADX WARN: Code duplicated, block: B:92:0x01d1 A[EDGE_INSN: B:92:0x01d1->B:97:0x01e5 BREAK  A[LOOP:5: B:83:0x01b1->B:88:0x01c6]] */
    public void a() {
        boolean z;
        boolean z2;
        Context context = this.f364b;
        l lVar = this.f365c;
        String str = b.f;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listE = b.e(context, jobScheduler);
        i iVar = (i) lVar.f467c.n();
        Objects.requireNonNull(iVar);
        h hVarD = h.d("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        iVar.f575a.b();
        Cursor cursorA = b.s.l.b.a(iVar.f575a, hVarD, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(cursorA.getString(0));
            }
            cursorA.close();
            hVarD.i();
            HashSet hashSet = new HashSet(listE != null ? listE.size() : 0);
            if (listE != null && !listE.isEmpty()) {
                for (JobInfo jobInfo : listE) {
                    String strG = b.g(jobInfo);
                    if (TextUtils.isEmpty(strG)) {
                        b.a(jobScheduler, jobInfo.getId());
                    } else {
                        hashSet.add(strG);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                z = true;
                if (it.hasNext()) {
                    if (!hashSet.contains((String) it.next())) {
                        m.c().a(b.f, "Reconciling jobs", new Throwable[0]);
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            if (z2) {
                WorkDatabase workDatabase = lVar.f467c;
                workDatabase.c();
                try {
                    q qVarQ = workDatabase.q();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((r) qVarQ).l((String) it2.next(), -1L);
                    }
                    workDatabase.k();
                    workDatabase.g();
                } catch (Throwable th) {
                    workDatabase.g();
                    throw th;
                }
            }
            WorkDatabase workDatabase2 = this.f365c.f467c;
            q qVarQ2 = workDatabase2.q();
            n nVarP = workDatabase2.p();
            workDatabase2.c();
            r rVar = (r) qVarQ2;
            try {
                ArrayList<p> arrayList2 = (ArrayList) rVar.d();
                boolean z3 = !arrayList2.isEmpty();
                if (z3) {
                    for (p pVar : arrayList2) {
                        rVar.p(t.ENQUEUED, pVar.f588a);
                        rVar.l(pVar.f588a, -1L);
                    }
                }
                ((o) nVarP).b();
                workDatabase2.k();
                workDatabase2.g();
                boolean z4 = z3 || z2;
                Long lA = ((f) this.f365c.g.f617a.m()).a("reschedule_needed");
                if (lA != null && lA.longValue() == 1) {
                    m.c().a(f363e, "Rescheduling Workers.", new Throwable[0]);
                    this.f365c.e();
                    b.a0.y.t.h hVar = this.f365c.g;
                    Objects.requireNonNull(hVar);
                    ((f) hVar.f617a.m()).b(new d("reschedule_needed", false));
                    return;
                }
                try {
                    PendingIntent pendingIntentB = b(this.f364b, e.A() ? 570425344 : 536870912);
                    if (Build.VERSION.SDK_INT >= 30) {
                        if (pendingIntentB != null) {
                            pendingIntentB.cancel();
                        }
                        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f364b.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                        if (historicalProcessExitReasons == null || historicalProcessExitReasons.isEmpty()) {
                            z = false;
                            break;
                        }
                        int i = 0;
                        while (true) {
                            if (i >= historicalProcessExitReasons.size()) {
                                z = false;
                                break;
                            } else if (historicalProcessExitReasons.get(i).getReason() == 10) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    } else {
                        if (pendingIntentB != null) {
                            z = false;
                            break;
                        }
                        d(this.f364b);
                    }
                } catch (IllegalArgumentException | SecurityException e2) {
                    m.c().f(f363e, "Ignoring exception", e2);
                }
                if (z) {
                    m.c().a(f363e, "Application was force-stopped, rescheduling.", new Throwable[0]);
                    this.f365c.e();
                } else if (z4) {
                    m.c().a(f363e, "Found unfinished work, scheduling it.", new Throwable[0]);
                    l lVar2 = this.f365c;
                    b.a0.y.f.a(lVar2.f466b, lVar2.f467c, lVar2.f469e);
                }
            } catch (Throwable th2) {
                workDatabase2.g();
                throw th2;
            }
        } catch (Throwable th3) {
            cursorA.close();
            hVarD.i();
            throw th3;
        }
    }

    public boolean c() {
        c cVar = this.f365c.f466b;
        Objects.requireNonNull(cVar);
        if (TextUtils.isEmpty(null)) {
            m.c().a(f363e, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean zA = b.a0.y.t.i.a(this.f364b, cVar);
        m.c().a(f363e, String.format("Is default app process = %s", Boolean.valueOf(zA)), new Throwable[0]);
        return zA;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!c()) {
                this.f365c.d();
                return;
            }
            while (true) {
                k.a(this.f364b);
                m.c().a(f363e, "Performing cleanup operations.", new Throwable[0]);
                try {
                    a();
                    this.f365c.d();
                    return;
                } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e2) {
                    int i = this.f366d + 1;
                    this.f366d = i;
                    if (i >= 3) {
                        m.c().b(f363e, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e2);
                        IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e2);
                        Objects.requireNonNull(this.f365c.f466b);
                        throw illegalStateException;
                    }
                    m.c().a(f363e, String.format("Retrying after %s", Long.valueOf(((long) i) * 300)), e2);
                    try {
                        Thread.sleep(((long) this.f366d) * 300);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        } catch (Throwable th) {
            this.f365c.d();
            throw th;
        }
    }
}
