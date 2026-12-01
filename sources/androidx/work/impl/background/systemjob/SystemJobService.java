package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.WorkerParameters;
import b.a0.m;
import b.a0.y.b;
import b.a0.y.d;
import b.a0.y.l;
import b.a0.y.t.k;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f352d = m.e("SystemJobService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, JobParameters> f354c = new HashMap();

    public static String b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return extras.getString("EXTRA_WORK_SPEC_ID");
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // b.a0.y.b
    public void a(String str, boolean z) {
        JobParameters jobParametersRemove;
        m.c().a(f352d, String.format("%s executed on JobScheduler", str), new Throwable[0]);
        synchronized (this.f354c) {
            jobParametersRemove = this.f354c.remove(str);
        }
        if (jobParametersRemove != null) {
            jobFinished(jobParametersRemove, z);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            l lVarB = l.b(getApplicationContext());
            this.f353b = lVarB;
            lVarB.f.b(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            m.c().f(f352d, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        l lVar = this.f353b;
        if (lVar != null) {
            lVar.f.e(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (this.f353b == null) {
            m.c().a(f352d, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        String strB = b(jobParameters);
        if (TextUtils.isEmpty(strB)) {
            m.c().b(f352d, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.f354c) {
            if (this.f354c.containsKey(strB)) {
                m.c().a(f352d, String.format("Job is already being executed by SystemJobService: %s", strB), new Throwable[0]);
                return false;
            }
            m.c().a(f352d, String.format("onStartJob for %s", strB), new Throwable[0]);
            this.f354c.put(strB, jobParameters);
            WorkerParameters.a aVar = null;
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                aVar = new WorkerParameters.a();
                if (jobParameters.getTriggeredContentUris() != null) {
                    aVar.f340b = Arrays.asList(jobParameters.getTriggeredContentUris());
                }
                if (jobParameters.getTriggeredContentAuthorities() != null) {
                    aVar.f339a = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                }
                if (i >= 28) {
                    aVar.f341c = jobParameters.getNetwork();
                }
            }
            l lVar = this.f353b;
            ((b.a0.y.t.t.b) lVar.f468d).f690a.execute(new k(lVar, strB, aVar));
            return true;
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        if (this.f353b == null) {
            m.c().a(f352d, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        String strB = b(jobParameters);
        if (TextUtils.isEmpty(strB)) {
            m.c().b(f352d, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        m.c().a(f352d, String.format("onStopJob for %s", strB), new Throwable[0]);
        synchronized (this.f354c) {
            this.f354c.remove(strB);
        }
        this.f353b.f(strB);
        d dVar = this.f353b.f;
        synchronized (dVar.l) {
            zContains = dVar.j.contains(strB);
        }
        return !zContains;
    }
}
