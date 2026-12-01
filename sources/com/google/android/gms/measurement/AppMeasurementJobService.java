package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import c.d.b.a.f.b.m9;
import c.d.b.a.f.b.r8;
import c.d.b.a.f.b.s3;
import c.d.b.a.f.b.v8;
import c.d.b.a.f.b.w4;
import c.d.b.a.f.b.w8;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(24)
public final class AppMeasurementJobService extends JobService implements v8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r8<AppMeasurementJobService> f10664b;

    @Override // c.d.b.a.f.b.v8
    public final void a(Intent intent) {
    }

    @Override // c.d.b.a.f.b.v8
    public final boolean b(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // c.d.b.a.f.b.v8
    @TargetApi(24)
    public final void c(JobParameters jobParameters, boolean z) {
        jobFinished(jobParameters, false);
    }

    public final r8<AppMeasurementJobService> d() {
        if (this.f10664b == null) {
            this.f10664b = new r8<>(this);
        }
        return this.f10664b;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        w4.b(d().f9707a, null, null).l().n.a("Local AppMeasurementService is starting up");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        w4.b(d().f9707a, null, null).l().n.a("Local AppMeasurementService is shutting down");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        d().c(intent);
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(final JobParameters jobParameters) {
        final r8<AppMeasurementJobService> r8VarD = d();
        final s3 s3VarL = w4.b(r8VarD.f9707a, null, null).l();
        String string = jobParameters.getExtras().getString("action");
        s3VarL.n.b("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        Runnable runnable = new Runnable(r8VarD, s3VarL, jobParameters) { // from class: c.d.b.a.f.b.t8

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final r8 f9741b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final s3 f9742c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final JobParameters f9743d;

            {
                this.f9741b = r8VarD;
                this.f9742c = s3VarL;
                this.f9743d = jobParameters;
            }

            @Override // java.lang.Runnable
            public final void run() {
                r8 r8Var = this.f9741b;
                s3 s3Var = this.f9742c;
                JobParameters jobParameters2 = this.f9743d;
                Objects.requireNonNull(r8Var);
                s3Var.n.a("AppMeasurementJobService processed last upload request.");
                r8Var.f9707a.c(jobParameters2, false);
            }
        };
        m9 m9VarB = m9.b(r8VarD.f9707a);
        m9VarB.n().v(new w8(m9VarB, runnable));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        d().a(intent);
        return true;
    }
}
