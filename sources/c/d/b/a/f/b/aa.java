package c.d.b.a.f.b;

import c.d.b.a.e.d.hc;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: loaded from: classes.dex */
public final class aa implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hc f9299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f9300c;

    public aa(AppMeasurementDynamiteService appMeasurementDynamiteService, hc hcVar) {
        this.f9300c = appMeasurementDynamiteService;
        this.f9299b = hcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9300c.f10667b.t().O(this.f9299b, this.f9300c.f10667b.B());
    }
}
