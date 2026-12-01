package c.d.b.a.f.b;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class j9 extends k9 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AlarmManager f9515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f9516e;
    public Integer f;

    public j9(m9 m9Var) {
        super(m9Var);
        this.f9515d = (AlarmManager) this.f9757a.f9794a.getSystemService("alarm");
        this.f9516e = new i9(this, m9Var.j, m9Var);
    }

    @Override // c.d.b.a.f.b.k9
    public final boolean p() {
        this.f9515d.cancel(u());
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        ((JobScheduler) this.f9757a.f9794a.getSystemService("jobscheduler")).cancel(t());
        return false;
    }

    public final void s() {
        i();
        l().n.a("Unscheduling upload");
        this.f9515d.cancel(u());
        this.f9516e.c();
        if (Build.VERSION.SDK_INT >= 24) {
            ((JobScheduler) this.f9757a.f9794a.getSystemService("jobscheduler")).cancel(t());
        }
    }

    public final int t() {
        if (this.f == null) {
            String strValueOf = String.valueOf(this.f9757a.f9794a.getPackageName());
            this.f = Integer.valueOf((strValueOf.length() != 0 ? "measurement".concat(strValueOf) : new String("measurement")).hashCode());
        }
        return this.f.intValue();
    }

    public final PendingIntent u() {
        Context context = this.f9757a.f9794a;
        return PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), 0);
    }
}
