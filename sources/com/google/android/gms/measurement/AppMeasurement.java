package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import b.f.a;
import b.v.c;
import c.d.b.a.e.a.wh1;
import c.d.b.a.e.d.e;
import c.d.b.a.f.b.d7;
import c.d.b.a.f.b.e6;
import c.d.b.a.f.b.k7;
import c.d.b.a.f.b.ka;
import c.d.b.a.f.b.q6;
import c.d.b.a.f.b.t6;
import c.d.b.a.f.b.u3;
import c.d.b.a.f.b.v9;
import c.d.b.a.f.b.w4;
import c.d.b.a.f.b.w9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class AppMeasurement {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile AppMeasurement f10660d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w4 f10661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d7 f10662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10663c;

    public static class ConditionalUserProperty {

        @Keep
        public boolean mActive;

        @Keep
        public String mAppId;

        @Keep
        public long mCreationTimestamp;

        @Keep
        public String mExpiredEventName;

        @Keep
        public Bundle mExpiredEventParams;

        @Keep
        public String mName;

        @Keep
        public String mOrigin;

        @Keep
        public long mTimeToLive;

        @Keep
        public String mTimedOutEventName;

        @Keep
        public Bundle mTimedOutEventParams;

        @Keep
        public String mTriggerEventName;

        @Keep
        public long mTriggerTimeout;

        @Keep
        public String mTriggeredEventName;

        @Keep
        public Bundle mTriggeredEventParams;

        @Keep
        public long mTriggeredTimestamp;

        @Keep
        public Object mValue;

        public ConditionalUserProperty() {
        }

        public ConditionalUserProperty(Bundle bundle) {
            Objects.requireNonNull(bundle, "null reference");
            this.mAppId = (String) wh1.x(bundle, "app_id", String.class, null);
            this.mOrigin = (String) wh1.x(bundle, "origin", String.class, null);
            this.mName = (String) wh1.x(bundle, "name", String.class, null);
            this.mValue = wh1.x(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) wh1.x(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) wh1.x(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) wh1.x(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) wh1.x(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) wh1.x(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) wh1.x(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) wh1.x(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) wh1.x(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) wh1.x(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) wh1.x(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) wh1.x(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) wh1.x(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }

        public final Bundle a() {
            Bundle bundle = new Bundle();
            String str = this.mAppId;
            if (str != null) {
                bundle.putString("app_id", str);
            }
            String str2 = this.mOrigin;
            if (str2 != null) {
                bundle.putString("origin", str2);
            }
            String str3 = this.mName;
            if (str3 != null) {
                bundle.putString("name", str3);
            }
            Object obj = this.mValue;
            if (obj != null) {
                wh1.N(bundle, obj);
            }
            String str4 = this.mTriggerEventName;
            if (str4 != null) {
                bundle.putString("trigger_event_name", str4);
            }
            bundle.putLong("trigger_timeout", this.mTriggerTimeout);
            String str5 = this.mTimedOutEventName;
            if (str5 != null) {
                bundle.putString("timed_out_event_name", str5);
            }
            Bundle bundle2 = this.mTimedOutEventParams;
            if (bundle2 != null) {
                bundle.putBundle("timed_out_event_params", bundle2);
            }
            String str6 = this.mTriggeredEventName;
            if (str6 != null) {
                bundle.putString("triggered_event_name", str6);
            }
            Bundle bundle3 = this.mTriggeredEventParams;
            if (bundle3 != null) {
                bundle.putBundle("triggered_event_params", bundle3);
            }
            bundle.putLong("time_to_live", this.mTimeToLive);
            String str7 = this.mExpiredEventName;
            if (str7 != null) {
                bundle.putString("expired_event_name", str7);
            }
            Bundle bundle4 = this.mExpiredEventParams;
            if (bundle4 != null) {
                bundle.putBundle("expired_event_params", bundle4);
            }
            bundle.putLong("creation_timestamp", this.mCreationTimestamp);
            bundle.putBoolean("active", this.mActive);
            bundle.putLong("triggered_timestamp", this.mTriggeredTimestamp);
            return bundle;
        }
    }

    public AppMeasurement(w4 w4Var) {
        Objects.requireNonNull(w4Var, "null reference");
        this.f10661a = w4Var;
        this.f10662b = null;
        this.f10663c = false;
    }

    @Keep
    @Deprecated
    public static AppMeasurement getInstance(Context context) {
        d7 d7Var;
        if (f10660d == null) {
            synchronized (AppMeasurement.class) {
                if (f10660d == null) {
                    try {
                        d7Var = (d7) Class.forName("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                    } catch (ClassNotFoundException | Exception unused) {
                        d7Var = null;
                    }
                    if (d7Var != null) {
                        f10660d = new AppMeasurement(d7Var);
                    } else {
                        f10660d = new AppMeasurement(w4.b(context, new e(0L, 0L, true, null, null, null, null), null));
                    }
                }
            }
        }
        return f10660d;
    }

    @Keep
    public void beginAdUnitExposure(String str) {
        if (this.f10663c) {
            this.f10662b.g(str);
        } else {
            this.f10661a.A().v(str, this.f10661a.n.c());
        }
    }

    @Keep
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        if (this.f10663c) {
            this.f10662b.h(str, str2, bundle);
        } else {
            this.f10661a.s().R(str, str2, bundle);
        }
    }

    @Keep
    public void endAdUnitExposure(String str) {
        if (this.f10663c) {
            this.f10662b.t(str);
        } else {
            this.f10661a.A().y(str, this.f10661a.n.c());
        }
    }

    @Keep
    public long generateEventId() {
        return this.f10663c ? this.f10662b.c() : this.f10661a.t().t0();
    }

    @Keep
    public String getAppInstanceId() {
        return this.f10663c ? this.f10662b.b() : this.f10661a.s().g.get();
    }

    @Keep
    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        List<Bundle> listJ0;
        if (this.f10663c) {
            listJ0 = this.f10662b.d(str, str2);
        } else {
            e6 e6VarS = this.f10661a.s();
            if (e6VarS.n().y()) {
                e6VarS.l().f.a("Cannot get conditional user properties from analytics worker thread");
                listJ0 = new ArrayList<>(0);
            } else if (ka.a()) {
                e6VarS.l().f.a("Cannot get conditional user properties from main thread");
                listJ0 = new ArrayList<>(0);
            } else {
                AtomicReference atomicReference = new AtomicReference();
                e6VarS.f9757a.n().s(atomicReference, 5000L, "get conditional user properties", new q6(e6VarS, atomicReference, str, str2));
                List list = (List) atomicReference.get();
                if (list == null) {
                    e6VarS.l().f.b("Timed out waiting for get conditional user properties", null);
                    listJ0 = new ArrayList<>();
                } else {
                    listJ0 = w9.j0(list);
                }
            }
        }
        ArrayList arrayList = new ArrayList(listJ0 != null ? listJ0.size() : 0);
        Iterator<Bundle> it = listJ0.iterator();
        while (it.hasNext()) {
            arrayList.add(new ConditionalUserProperty(it.next()));
        }
        return arrayList;
    }

    @Keep
    public String getCurrentScreenClass() {
        if (this.f10663c) {
            return this.f10662b.a();
        }
        k7 k7Var = this.f10661a.s().f9757a.w().f9508c;
        if (k7Var != null) {
            return k7Var.f9534b;
        }
        return null;
    }

    @Keep
    public String getCurrentScreenName() {
        if (this.f10663c) {
            return this.f10662b.zza();
        }
        k7 k7Var = this.f10661a.s().f9757a.w().f9508c;
        if (k7Var != null) {
            return k7Var.f9533a;
        }
        return null;
    }

    @Keep
    public String getGmpAppId() {
        return this.f10663c ? this.f10662b.e() : this.f10661a.s().O();
    }

    @Keep
    public int getMaxUserProperties(String str) {
        if (this.f10663c) {
            return this.f10662b.w(str);
        }
        this.f10661a.s();
        c.f(str);
        return 25;
    }

    @Keep
    public Map<String, Object> getUserProperties(String str, String str2, boolean z) {
        u3 u3Var;
        String str3;
        if (this.f10663c) {
            return this.f10662b.f(str, str2, z);
        }
        e6 e6VarS = this.f10661a.s();
        if (!e6VarS.n().y()) {
            if (ka.a()) {
                u3Var = e6VarS.l().f;
                str3 = "Cannot get user properties from main thread";
            } else {
                AtomicReference atomicReference = new AtomicReference();
                e6VarS.f9757a.n().s(atomicReference, 5000L, "get user properties", new t6(e6VarS, atomicReference, str, str2, z));
                List<v9> list = (List) atomicReference.get();
                if (list != null) {
                    a aVar = new a(list.size());
                    for (v9 v9Var : list) {
                        aVar.put(v9Var.f9783c, v9Var.t());
                    }
                    return aVar;
                }
                e6VarS.l().f.b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            }
            return Collections.emptyMap();
        }
        u3Var = e6VarS.l().f;
        str3 = "Cannot get user properties from analytics worker thread";
        u3Var.a(str3);
        return Collections.emptyMap();
    }

    @Keep
    public void logEventInternal(String str, String str2, Bundle bundle) {
        if (this.f10663c) {
            this.f10662b.i(str, str2, bundle);
        } else {
            this.f10661a.s().H(str, str2, bundle);
        }
    }

    @Keep
    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        Objects.requireNonNull(conditionalUserProperty, "null reference");
        if (this.f10663c) {
            this.f10662b.I(conditionalUserProperty.a());
        } else {
            e6 e6VarS = this.f10661a.s();
            e6VarS.y(conditionalUserProperty.a(), e6VarS.f9757a.n.a());
        }
    }

    public AppMeasurement(d7 d7Var) {
        Objects.requireNonNull(d7Var, "null reference");
        this.f10662b = d7Var;
        this.f10661a = null;
        this.f10663c = true;
    }
}
