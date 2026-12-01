package c.d.b.a.f.b;

import c.d.b.a.e.d.hc;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: loaded from: classes.dex */
public final class b9 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hc f9313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f9316e;

    public b9(AppMeasurementDynamiteService appMeasurementDynamiteService, hc hcVar, String str, String str2) {
        this.f9316e = appMeasurementDynamiteService;
        this.f9313b = hcVar;
        this.f9314c = str;
        this.f9315d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s7 s7VarX = this.f9316e.f10667b.x();
        hc hcVar = this.f9313b;
        String str = this.f9314c;
        String str2 = this.f9315d;
        s7VarX.b();
        s7VarX.t();
        s7VarX.z(new k8(s7VarX, str, str2, s7VarX.I(false), hcVar));
    }
}
