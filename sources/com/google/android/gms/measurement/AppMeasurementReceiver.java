package com.google.android.gms.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import b.o.a.a;
import c.d.b.a.f.b.p4;
import c.d.b.a.f.b.s3;
import c.d.b.a.f.b.s4;
import c.d.b.a.f.b.u3;
import c.d.b.a.f.b.w4;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementReceiver extends a implements s4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p4 f10665c;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        u3 u3Var;
        String str;
        if (this.f10665c == null) {
            this.f10665c = new p4(this);
        }
        p4 p4Var = this.f10665c;
        Objects.requireNonNull(p4Var);
        s3 s3VarL = w4.b(context, null, null).l();
        if (intent == null) {
            u3Var = s3VarL.i;
            str = "Receiver called with null intent";
        } else {
            String action = intent.getAction();
            s3VarL.n.b("Local receiver got", action);
            if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
                Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
                className.setAction("com.google.android.gms.measurement.UPLOAD");
                s3VarL.n.a("Starting wakeful intent.");
                Objects.requireNonNull((AppMeasurementReceiver) p4Var.f9659a);
                SparseArray<PowerManager.WakeLock> sparseArray = a.f1865a;
                synchronized (sparseArray) {
                    int i = a.f1866b;
                    int i2 = i + 1;
                    a.f1866b = i2;
                    if (i2 <= 0) {
                        a.f1866b = 1;
                    }
                    className.putExtra("androidx.contentpager.content.wakelockid", i);
                    ComponentName componentNameStartService = context.startService(className);
                    if (componentNameStartService != null) {
                        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + componentNameStartService.flattenToShortString());
                        wakeLockNewWakeLock.setReferenceCounted(false);
                        wakeLockNewWakeLock.acquire(60000L);
                        sparseArray.put(i, wakeLockNewWakeLock);
                    }
                }
                return;
            }
            if (!"com.android.vending.INSTALL_REFERRER".equals(action)) {
                return;
            }
            u3Var = s3VarL.i;
            str = "Install Referrer Broadcasts are deprecated";
        }
        u3Var.a(str);
    }
}
