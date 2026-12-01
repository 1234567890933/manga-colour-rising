package c.d.b.a.f.b;

import c.d.b.a.e.d.hc;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a8 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hc f9293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f9294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f9295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppMeasurementDynamiteService f9296e;

    public a8(AppMeasurementDynamiteService appMeasurementDynamiteService, hc hcVar, p pVar, String str) {
        this.f9296e = appMeasurementDynamiteService;
        this.f9293b = hcVar;
        this.f9294c = pVar;
        this.f9295d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s7 s7VarX = this.f9296e.f10667b.x();
        hc hcVar = this.f9293b;
        p pVar = this.f9294c;
        String str = this.f9295d;
        s7VarX.b();
        s7VarX.t();
        w9 w9VarF = s7VarX.f();
        Objects.requireNonNull(w9VarF);
        if (c.d.b.a.b.d.f3267b.b(w9VarF.f9757a.f9794a, 12451000) == 0) {
            s7VarX.z(new e8(s7VarX, pVar, str, hcVar));
        } else {
            s7VarX.l().i.a("Not bundling data. Service unavailable or out of date");
            s7VarX.f().P(hcVar, new byte[0]);
        }
    }
}
