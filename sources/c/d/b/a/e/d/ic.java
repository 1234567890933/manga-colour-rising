package c.d.b.a.e.d;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class ic extends a implements gc {
    public ic(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // c.d.b.a.e.d.gc
    public final void beginAdUnitExposure(String str, long j) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeLong(j);
        J1(23, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        v.c(parcelX, bundle);
        J1(9, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void endAdUnitExposure(String str, long j) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeLong(j);
        J1(24, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void generateEventId(hc hcVar) {
        Parcel parcelX = X();
        v.b(parcelX, hcVar);
        J1(22, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void getCachedAppInstanceId(hc hcVar) {
        Parcel parcelX = X();
        v.b(parcelX, hcVar);
        J1(19, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void getConditionalUserProperties(String str, String str2, hc hcVar) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        v.b(parcelX, hcVar);
        J1(10, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void getCurrentScreenClass(hc hcVar) {
        Parcel parcelX = X();
        v.b(parcelX, hcVar);
        J1(17, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void getCurrentScreenName(hc hcVar) {
        Parcel parcelX = X();
        v.b(parcelX, hcVar);
        J1(16, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void getGmpAppId(hc hcVar) {
        Parcel parcelX = X();
        v.b(parcelX, hcVar);
        J1(21, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void getMaxUserProperties(String str, hc hcVar) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        v.b(parcelX, hcVar);
        J1(6, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void getUserProperties(String str, String str2, boolean z, hc hcVar) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        ClassLoader classLoader = v.f9206a;
        parcelX.writeInt(z ? 1 : 0);
        v.b(parcelX, hcVar);
        J1(5, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void initialize(c.d.b.a.c.a aVar, e eVar, long j) {
        Parcel parcelX = X();
        v.b(parcelX, aVar);
        v.c(parcelX, eVar);
        parcelX.writeLong(j);
        J1(1, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        v.c(parcelX, bundle);
        parcelX.writeInt(z ? 1 : 0);
        parcelX.writeInt(z2 ? 1 : 0);
        parcelX.writeLong(j);
        J1(2, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void logHealthData(int i, String str, c.d.b.a.c.a aVar, c.d.b.a.c.a aVar2, c.d.b.a.c.a aVar3) {
        Parcel parcelX = X();
        parcelX.writeInt(i);
        parcelX.writeString(str);
        v.b(parcelX, aVar);
        v.b(parcelX, aVar2);
        v.b(parcelX, aVar3);
        J1(33, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void onActivityCreated(c.d.b.a.c.a aVar, Bundle bundle, long j) {
        Parcel parcelX = X();
        v.b(parcelX, aVar);
        v.c(parcelX, bundle);
        parcelX.writeLong(j);
        J1(27, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void onActivityDestroyed(c.d.b.a.c.a aVar, long j) {
        Parcel parcelX = X();
        v.b(parcelX, aVar);
        parcelX.writeLong(j);
        J1(28, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void onActivityPaused(c.d.b.a.c.a aVar, long j) {
        Parcel parcelX = X();
        v.b(parcelX, aVar);
        parcelX.writeLong(j);
        J1(29, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void onActivityResumed(c.d.b.a.c.a aVar, long j) {
        Parcel parcelX = X();
        v.b(parcelX, aVar);
        parcelX.writeLong(j);
        J1(30, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void onActivitySaveInstanceState(c.d.b.a.c.a aVar, hc hcVar, long j) {
        Parcel parcelX = X();
        v.b(parcelX, aVar);
        v.b(parcelX, hcVar);
        parcelX.writeLong(j);
        J1(31, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void onActivityStarted(c.d.b.a.c.a aVar, long j) {
        Parcel parcelX = X();
        v.b(parcelX, aVar);
        parcelX.writeLong(j);
        J1(25, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void onActivityStopped(c.d.b.a.c.a aVar, long j) {
        Parcel parcelX = X();
        v.b(parcelX, aVar);
        parcelX.writeLong(j);
        J1(26, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void performAction(Bundle bundle, hc hcVar, long j) {
        Parcel parcelX = X();
        v.c(parcelX, bundle);
        v.b(parcelX, hcVar);
        parcelX.writeLong(j);
        J1(32, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel parcelX = X();
        v.c(parcelX, bundle);
        parcelX.writeLong(j);
        J1(8, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void setConsent(Bundle bundle, long j) {
        Parcel parcelX = X();
        v.c(parcelX, bundle);
        parcelX.writeLong(j);
        J1(44, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void setCurrentScreen(c.d.b.a.c.a aVar, String str, String str2, long j) {
        Parcel parcelX = X();
        v.b(parcelX, aVar);
        parcelX.writeString(str);
        parcelX.writeString(str2);
        parcelX.writeLong(j);
        J1(15, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void setDataCollectionEnabled(boolean z) {
        Parcel parcelX = X();
        ClassLoader classLoader = v.f9206a;
        parcelX.writeInt(z ? 1 : 0);
        J1(39, parcelX);
    }

    @Override // c.d.b.a.e.d.gc
    public final void setUserProperty(String str, String str2, c.d.b.a.c.a aVar, boolean z, long j) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        v.b(parcelX, aVar);
        parcelX.writeInt(z ? 1 : 0);
        parcelX.writeLong(j);
        J1(4, parcelX);
    }
}
