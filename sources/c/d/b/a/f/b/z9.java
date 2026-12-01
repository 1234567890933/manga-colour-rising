package c.d.b.a.f.b;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: loaded from: classes.dex */
public final class z9 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService.a f9870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f9871c;

    public z9(AppMeasurementDynamiteService appMeasurementDynamiteService, AppMeasurementDynamiteService.a aVar) {
        this.f9871c = appMeasurementDynamiteService;
        this.f9870b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9871c.f10667b.s().B(this.f9870b);
    }
}
