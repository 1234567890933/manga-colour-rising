package c.d.b.a.e.d;

import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface gc extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j);

    void endAdUnitExposure(String str, long j);

    void generateEventId(hc hcVar);

    void getAppInstanceId(hc hcVar);

    void getCachedAppInstanceId(hc hcVar);

    void getConditionalUserProperties(String str, String str2, hc hcVar);

    void getCurrentScreenClass(hc hcVar);

    void getCurrentScreenName(hc hcVar);

    void getGmpAppId(hc hcVar);

    void getMaxUserProperties(String str, hc hcVar);

    void getTestFlag(hc hcVar, int i);

    void getUserProperties(String str, String str2, boolean z, hc hcVar);

    void initForTests(Map map);

    void initialize(c.d.b.a.c.a aVar, e eVar, long j);

    void isDataCollectionEnabled(hc hcVar);

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, hc hcVar, long j);

    void logHealthData(int i, String str, c.d.b.a.c.a aVar, c.d.b.a.c.a aVar2, c.d.b.a.c.a aVar3);

    void onActivityCreated(c.d.b.a.c.a aVar, Bundle bundle, long j);

    void onActivityDestroyed(c.d.b.a.c.a aVar, long j);

    void onActivityPaused(c.d.b.a.c.a aVar, long j);

    void onActivityResumed(c.d.b.a.c.a aVar, long j);

    void onActivitySaveInstanceState(c.d.b.a.c.a aVar, hc hcVar, long j);

    void onActivityStarted(c.d.b.a.c.a aVar, long j);

    void onActivityStopped(c.d.b.a.c.a aVar, long j);

    void performAction(Bundle bundle, hc hcVar, long j);

    void registerOnMeasurementEventListener(b bVar);

    void resetAnalyticsData(long j);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setConsent(Bundle bundle, long j);

    void setConsentThirdParty(Bundle bundle, long j);

    void setCurrentScreen(c.d.b.a.c.a aVar, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(b bVar);

    void setInstanceIdProvider(c cVar);

    void setMeasurementEnabled(boolean z, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, c.d.b.a.c.a aVar, boolean z, long j);

    void unregisterOnMeasurementEventListener(b bVar);
}
