package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;
import b.o.a.a;
import c.d.b.a.f.b.b5;
import c.d.b.a.f.b.m9;
import c.d.b.a.f.b.r8;
import c.d.b.a.f.b.s3;
import c.d.b.a.f.b.v8;
import c.d.b.a.f.b.w4;
import c.d.b.a.f.b.w8;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementService extends Service implements v8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r8<AppMeasurementService> f10666b;

    @Override // c.d.b.a.f.b.v8
    public final void a(Intent intent) {
        SparseArray<PowerManager.WakeLock> sparseArray = a.f1865a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra == 0) {
            return;
        }
        SparseArray<PowerManager.WakeLock> sparseArray2 = a.f1865a;
        synchronized (sparseArray2) {
            PowerManager.WakeLock wakeLock = sparseArray2.get(intExtra);
            if (wakeLock != null) {
                wakeLock.release();
                sparseArray2.remove(intExtra);
            } else {
                Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
            }
        }
    }

    @Override // c.d.b.a.f.b.v8
    public final boolean b(int i) {
        return stopSelfResult(i);
    }

    @Override // c.d.b.a.f.b.v8
    public final void c(JobParameters jobParameters, boolean z) {
        throw new UnsupportedOperationException();
    }

    public final r8<AppMeasurementService> d() {
        if (this.f10666b == null) {
            this.f10666b = new r8<>(this);
        }
        return this.f10666b;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        r8<AppMeasurementService> r8VarD = d();
        Objects.requireNonNull(r8VarD);
        if (intent == null) {
            r8VarD.b().f.a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new b5(m9.b(r8VarD.f9707a));
        }
        r8VarD.b().i.b("onBind received unknown action", action);
        return null;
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

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i, final int i2) {
        final r8<AppMeasurementService> r8VarD = d();
        final s3 s3VarL = w4.b(r8VarD.f9707a, null, null).l();
        if (intent == null) {
            s3VarL.i.a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        s3VarL.n.c("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        Runnable runnable = new Runnable(r8VarD, i2, s3VarL, intent) { // from class: c.d.b.a.f.b.u8

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final r8 f9764b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f9765c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final s3 f9766d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final Intent f9767e;

            {
                this.f9764b = r8VarD;
                this.f9765c = i2;
                this.f9766d = s3VarL;
                this.f9767e = intent;
            }

            @Override // java.lang.Runnable
            public final void run() {
                r8 r8Var = this.f9764b;
                int i3 = this.f9765c;
                s3 s3Var = this.f9766d;
                Intent intent2 = this.f9767e;
                if (r8Var.f9707a.b(i3)) {
                    s3Var.n.b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i3));
                    r8Var.b().n.a("Completed wakeful intent.");
                    r8Var.f9707a.a(intent2);
                }
            }
        };
        m9 m9VarB = m9.b(r8VarD.f9707a);
        m9VarB.n().v(new w8(m9VarB, runnable));
        return 2;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        d().a(intent);
        return true;
    }
}
