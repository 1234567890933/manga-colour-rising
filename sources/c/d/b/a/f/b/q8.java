package c.d.b.a.f.b;

import android.content.ComponentName;

/* JADX INFO: loaded from: classes.dex */
public final class q8 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m8 f9686b;

    public q8(m8 m8Var) {
        this.f9686b = m8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s7.x(this.f9686b.f9601c, new ComponentName(this.f9686b.f9601c.f9757a.f9794a, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
