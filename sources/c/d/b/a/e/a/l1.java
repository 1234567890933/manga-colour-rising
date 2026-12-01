package c.d.b.a.e.a;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class l1 extends ContentProvider {
    @Override // android.content.ContentProvider
    public final void attachInfo(final Context context, ProviderInfo providerInfo) {
        String str;
        Bundle bundle = null;
        try {
            bundle = c.d.b.a.b.l.b.a(context).a(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException e2) {
            e = e2;
            str = "Failed to load metadata: Package name not found.";
            b.v.c.p1(str, e);
        } catch (NullPointerException e3) {
            e = e3;
            str = "Failed to load metadata: Null pointer exception.";
            b.v.c.p1(str, e);
        }
        if (qc.f6843b == null) {
            qc.f6843b = new qc();
        }
        final qc qcVar = qc.f6843b;
        if (bundle == null) {
            b.v.c.n1("Metadata was null.");
        } else {
            try {
                final String str2 = (String) bundle.get("com.google.android.gms.ads.APPLICATION_ID");
                try {
                    Boolean bool = (Boolean) bundle.get("com.google.android.gms.ads.AD_MANAGER_APP");
                    try {
                        Boolean bool2 = (Boolean) bundle.get("com.google.android.gms.ads.DELAY_APP_MEASUREMENT_INIT");
                        try {
                            String str3 = (String) bundle.get("com.google.android.gms.ads.INTEGRATION_MANAGER");
                            if (str2 == null || str2.matches("^/\\d+~.+$")) {
                                if (bool == null || !bool.booleanValue()) {
                                    if (TextUtils.isEmpty(str3)) {
                                        throw new IllegalStateException("\n\n******************************************************************************\n* The Google Mobile Ads SDK was initialized incorrectly. AdMob publishers    *\n* should follow the instructions here:                                       *\n* https://googlemobileadssdk.page.link/admob-android-update-manifest         *\n* to add a valid App ID inside the AndroidManifest.                          *\n* Google Ad Manager publishers should follow instructions here:              *\n* https://googlemobileadssdk.page.link/ad-manager-android-update-manifest.   *\n******************************************************************************\n\n");
                                    }
                                    String strValueOf = String.valueOf(str3);
                                    b.v.c.h1(strValueOf.length() != 0 ? "The Google Mobile Ads SDK is integrated by ".concat(strValueOf) : new String("The Google Mobile Ads SDK is integrated by "));
                                }
                            } else {
                                if (!str2.matches("^ca-app-pub-[0-9]{16}~[0-9]{10}$")) {
                                    throw new IllegalStateException("\n\n******************************************************************************\n* Invalid application ID. Follow instructions here:                          *\n* https://googlemobileadssdk.page.link/admob-android-update-manifest         *\n* to find your app ID.                                                       *\n******************************************************************************\n\n");
                                }
                                b.v.c.h1(str2.length() != 0 ? "Publisher provided Google AdMob App ID in manifest: ".concat(str2) : new String("Publisher provided Google AdMob App ID in manifest: "));
                                if ((bool2 == null || !bool2.booleanValue()) && qcVar.f6844a.compareAndSet(false, true)) {
                                    new Thread(new Runnable(qcVar, context, str2) { // from class: c.d.b.a.e.a.oc

                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                        public final Context f6443b;

                                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                                        public final String f6444c;

                                        {
                                            this.f6443b = context;
                                            this.f6444c = str2;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Context context2 = this.f6443b;
                                            String str4 = this.f6444c;
                                            w2.a(context2);
                                            Bundle bundle2 = new Bundle();
                                            o2<Boolean> o2Var = w2.Z;
                                            ct2 ct2Var = ct2.j;
                                            bundle2.putBoolean("measurementEnabled", ((Boolean) ct2Var.f.a(o2Var)).booleanValue());
                                            if (((Boolean) ct2Var.f.a(w2.g0)).booleanValue()) {
                                                bundle2.putString("ad_storage", "denied");
                                                bundle2.putString("analytics_storage", "denied");
                                            }
                                            try {
                                                ((bt) b.v.c.n0(context2, "com.google.android.gms.ads.measurement.DynamiteMeasurementManager", pc.f6647a)).J0(new c.d.b.a.c.b(context2), new nc(c.d.b.a.e.d.g.b(context2, "FA-Ads", "am", str4, bundle2).f8963d));
                                            } catch (RemoteException | rm | NullPointerException e4) {
                                                b.v.c.z1("#007 Could not call remote method.", e4);
                                            }
                                        }
                                    }).start();
                                }
                            }
                        } catch (ClassCastException e4) {
                            throw new IllegalStateException("The com.google.android.gms.ads.INTEGRATION_MANAGER metadata must have a String value.", e4);
                        }
                    } catch (ClassCastException e5) {
                        throw new IllegalStateException("The com.google.android.gms.ads.DELAY_APP_MEASUREMENT_INIT metadata must have a boolean value.", e5);
                    }
                } catch (ClassCastException e6) {
                    throw new IllegalStateException("The com.google.android.gms.ads.AD_MANAGER_APP metadata must have a boolean value.", e6);
                }
            } catch (ClassCastException e7) {
                throw new IllegalStateException("The com.google.android.gms.ads.APPLICATION_ID metadata must have a String value.", e7);
            }
        }
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
