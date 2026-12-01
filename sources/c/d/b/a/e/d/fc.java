package c.d.b.a.e.d;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes.dex */
public abstract class fc extends s0 implements gc {
    public fc() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static gc asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof gc ? (gc) iInterfaceQueryLocalInterface : new ic(iBinder);
    }

    @Override // c.d.b.a.e.d.s0
    public final boolean X(int i, Parcel parcel, Parcel parcel2, int i2) {
        hc jcVar = null;
        hc jcVar2 = null;
        hc jcVar3 = null;
        b dVar = null;
        b dVar2 = null;
        b dVar3 = null;
        hc jcVar4 = null;
        hc jcVar5 = null;
        hc jcVar6 = null;
        hc jcVar7 = null;
        hc jcVar8 = null;
        hc jcVar9 = null;
        c fVar = null;
        hc jcVar10 = null;
        hc jcVar11 = null;
        hc jcVar12 = null;
        hc jcVar13 = null;
        hc jcVar14 = null;
        switch (i) {
            case 1:
                initialize(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), (e) v.a(parcel, e.CREATOR), parcel.readLong());
                break;
            case 2:
                logEvent(parcel.readString(), parcel.readString(), (Bundle) v.a(parcel, Bundle.CREATOR), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readLong());
                break;
            case 3:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) v.a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    jcVar = iInterfaceQueryLocalInterface instanceof hc ? (hc) iInterfaceQueryLocalInterface : new jc(strongBinder);
                }
                logEventAndBundle(string, string2, bundle, jcVar, parcel.readLong());
                break;
            case 4:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                c.d.b.a.c.a aVarH0 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                ClassLoader classLoader = v.f9206a;
                setUserProperty(string3, string4, aVarH0, parcel.readInt() != 0, parcel.readLong());
                break;
            case 5:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                ClassLoader classLoader2 = v.f9206a;
                boolean z = parcel.readInt() != 0;
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    jcVar14 = iInterfaceQueryLocalInterface2 instanceof hc ? (hc) iInterfaceQueryLocalInterface2 : new jc(strongBinder2);
                }
                getUserProperties(string5, string6, z, jcVar14);
                break;
            case 6:
                String string7 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    jcVar13 = iInterfaceQueryLocalInterface3 instanceof hc ? (hc) iInterfaceQueryLocalInterface3 : new jc(strongBinder3);
                }
                getMaxUserProperties(string7, jcVar13);
                break;
            case 7:
                setUserId(parcel.readString(), parcel.readLong());
                break;
            case 8:
                setConditionalUserProperty((Bundle) v.a(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case 9:
                clearConditionalUserProperty(parcel.readString(), parcel.readString(), (Bundle) v.a(parcel, Bundle.CREATOR));
                break;
            case 10:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    jcVar12 = iInterfaceQueryLocalInterface4 instanceof hc ? (hc) iInterfaceQueryLocalInterface4 : new jc(strongBinder4);
                }
                getConditionalUserProperties(string8, string9, jcVar12);
                break;
            case 11:
                ClassLoader classLoader3 = v.f9206a;
                setMeasurementEnabled(parcel.readInt() != 0, parcel.readLong());
                break;
            case 12:
                resetAnalyticsData(parcel.readLong());
                break;
            case 13:
                setMinimumSessionDuration(parcel.readLong());
                break;
            case 14:
                setSessionTimeoutDuration(parcel.readLong());
                break;
            case 15:
                setCurrentScreen(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readLong());
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    jcVar11 = iInterfaceQueryLocalInterface5 instanceof hc ? (hc) iInterfaceQueryLocalInterface5 : new jc(strongBinder5);
                }
                getCurrentScreenName(jcVar11);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    jcVar10 = iInterfaceQueryLocalInterface6 instanceof hc ? (hc) iInterfaceQueryLocalInterface6 : new jc(strongBinder6);
                }
                getCurrentScreenClass(jcVar10);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    fVar = iInterfaceQueryLocalInterface7 instanceof c ? (c) iInterfaceQueryLocalInterface7 : new f(strongBinder7);
                }
                setInstanceIdProvider(fVar);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    jcVar9 = iInterfaceQueryLocalInterface8 instanceof hc ? (hc) iInterfaceQueryLocalInterface8 : new jc(strongBinder8);
                }
                getCachedAppInstanceId(jcVar9);
                break;
            case ModuleDescriptor.MODULE_VERSION /* 20 */:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    jcVar8 = iInterfaceQueryLocalInterface9 instanceof hc ? (hc) iInterfaceQueryLocalInterface9 : new jc(strongBinder9);
                }
                getAppInstanceId(jcVar8);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    jcVar7 = iInterfaceQueryLocalInterface10 instanceof hc ? (hc) iInterfaceQueryLocalInterface10 : new jc(strongBinder10);
                }
                getGmpAppId(jcVar7);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    jcVar6 = iInterfaceQueryLocalInterface11 instanceof hc ? (hc) iInterfaceQueryLocalInterface11 : new jc(strongBinder11);
                }
                generateEventId(jcVar6);
                break;
            case 23:
                beginAdUnitExposure(parcel.readString(), parcel.readLong());
                break;
            case 24:
                endAdUnitExposure(parcel.readString(), parcel.readLong());
                break;
            case 25:
                onActivityStarted(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 26:
                onActivityStopped(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 27:
                onActivityCreated(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), (Bundle) v.a(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case 28:
                onActivityDestroyed(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 29:
                onActivityPaused(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 30:
                onActivityResumed(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 31:
                c.d.b.a.c.a aVarH1 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    jcVar5 = iInterfaceQueryLocalInterface12 instanceof hc ? (hc) iInterfaceQueryLocalInterface12 : new jc(strongBinder12);
                }
                onActivitySaveInstanceState(aVarH1, jcVar5, parcel.readLong());
                break;
            case 32:
                Bundle bundle2 = (Bundle) v.a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    jcVar4 = iInterfaceQueryLocalInterface13 instanceof hc ? (hc) iInterfaceQueryLocalInterface13 : new jc(strongBinder13);
                }
                performAction(bundle2, jcVar4, parcel.readLong());
                break;
            case 33:
                logHealthData(parcel.readInt(), parcel.readString(), c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    dVar3 = iInterfaceQueryLocalInterface14 instanceof b ? (b) iInterfaceQueryLocalInterface14 : new d(strongBinder14);
                }
                setEventInterceptor(dVar3);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    dVar2 = iInterfaceQueryLocalInterface15 instanceof b ? (b) iInterfaceQueryLocalInterface15 : new d(strongBinder15);
                }
                registerOnMeasurementEventListener(dVar2);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    dVar = iInterfaceQueryLocalInterface16 instanceof b ? (b) iInterfaceQueryLocalInterface16 : new d(strongBinder16);
                }
                unregisterOnMeasurementEventListener(dVar);
                break;
            case 37:
                initForTests(parcel.readHashMap(v.f9206a));
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    jcVar3 = iInterfaceQueryLocalInterface17 instanceof hc ? (hc) iInterfaceQueryLocalInterface17 : new jc(strongBinder17);
                }
                getTestFlag(jcVar3, parcel.readInt());
                break;
            case 39:
                ClassLoader classLoader4 = v.f9206a;
                setDataCollectionEnabled(parcel.readInt() != 0);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    jcVar2 = iInterfaceQueryLocalInterface18 instanceof hc ? (hc) iInterfaceQueryLocalInterface18 : new jc(strongBinder18);
                }
                isDataCollectionEnabled(jcVar2);
                break;
            case 41:
            default:
                return false;
            case 42:
                setDefaultEventParameters((Bundle) v.a(parcel, Bundle.CREATOR));
                break;
            case 43:
                clearMeasurementEnabled(parcel.readLong());
                break;
            case 44:
                setConsent((Bundle) v.a(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case 45:
                setConsentThirdParty((Bundle) v.a(parcel, Bundle.CREATOR), parcel.readLong());
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
