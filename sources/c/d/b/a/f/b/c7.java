package c.d.b.a.f.b;

import c.d.b.a.e.d.hc;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: loaded from: classes.dex */
public final class c7 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hc f9337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f9340e;
    public final /* synthetic */ AppMeasurementDynamiteService f;

    public c7(AppMeasurementDynamiteService appMeasurementDynamiteService, hc hcVar, String str, String str2, boolean z) {
        this.f = appMeasurementDynamiteService;
        this.f9337b = hcVar;
        this.f9338c = str;
        this.f9339d = str2;
        this.f9340e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s7 s7VarX = this.f.f10667b.x();
        hc hcVar = this.f9337b;
        String str = this.f9338c;
        String str2 = this.f9339d;
        boolean z = this.f9340e;
        s7VarX.b();
        s7VarX.t();
        s7VarX.z(new u7(s7VarX, str, str2, z, s7VarX.I(false), hcVar));
    }
}
