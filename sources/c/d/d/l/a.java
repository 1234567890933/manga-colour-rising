package c.d.d.l;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import c.d.d.h.c;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f10471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f10472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f10473d;

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    public a(Context context, String str, c cVar) {
        Context contextA;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            Object obj = b.i.c.a.f1379a;
            if (i >= 24 ? b.i.c.a.e.c(context) : false) {
                contextA = context;
            } else {
                contextA = i >= 24 ? b.i.c.a.e.a(context) : null;
            }
        } else {
            contextA = context;
        }
        this.f10470a = contextA;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f10471b = sharedPreferences;
        this.f10472c = cVar;
        boolean z = true;
        if (sharedPreferences.contains("firebase_data_collection_default_enabled")) {
            z = sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true);
        } else {
            try {
                PackageManager packageManager = contextA.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(contextA.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_data_collection_default_enabled")) {
                    z = applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        this.f10473d = new AtomicBoolean(z);
    }
}
