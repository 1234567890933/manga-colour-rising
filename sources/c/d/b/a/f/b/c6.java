package c.d.b.a.f.b;

import c.d.b.a.e.d.hc;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: loaded from: classes.dex */
public final class c6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hc f9335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f9336c;

    public c6(AppMeasurementDynamiteService appMeasurementDynamiteService, hc hcVar) {
        this.f9336c = appMeasurementDynamiteService;
        this.f9335b = hcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s7 s7VarX = this.f9336c.f10667b.x();
        hc hcVar = this.f9335b;
        s7VarX.b();
        s7VarX.t();
        s7VarX.z(new w7(s7VarX, s7VarX.I(false), hcVar));
    }
}
