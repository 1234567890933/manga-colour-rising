package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import c.d.b.a.e.a.wh1;
import c.d.b.a.e.d.g;
import c.d.b.a.e.d.m;
import c.d.b.a.f.b.d7;
import c.d.d.f.b;
import c.d.d.k.c;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile FirebaseAnalytics f10819b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f10820a;

    public FirebaseAnalytics(g gVar) {
        Objects.requireNonNull(gVar, "null reference");
        this.f10820a = gVar;
    }

    @Keep
    public static FirebaseAnalytics getInstance(Context context) {
        if (f10819b == null) {
            synchronized (FirebaseAnalytics.class) {
                if (f10819b == null) {
                    f10819b = new FirebaseAnalytics(g.b(context, null, null, null, null));
                }
            }
        }
        return f10819b;
    }

    @Keep
    public static d7 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        g gVarB = g.b(context, null, null, null, bundle);
        if (gVarB == null) {
            return null;
        }
        return new b(gVarB);
    }

    @Keep
    public final String getFirebaseInstanceId() {
        try {
            return (String) wh1.a(c.e().d(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            throw new IllegalStateException(e2);
        } catch (ExecutionException e3) {
            throw new IllegalStateException(e3.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @Deprecated
    public final void setCurrentScreen(Activity activity, String str, String str2) {
        g gVar = this.f10820a;
        Objects.requireNonNull(gVar);
        gVar.f8962c.execute(new m(gVar, activity, str, str2));
    }
}
