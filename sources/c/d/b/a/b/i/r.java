package c.d.b.a.b.i;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f3331a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("sLock")
    public static boolean f3332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f3333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f3334d;

    public static void a(Context context) {
        synchronized (f3331a) {
            if (f3332b) {
                return;
            }
            f3332b = true;
            try {
                Bundle bundle = c.d.b.a.b.l.b.a(context).a(context.getPackageName(), 128).metaData;
                if (bundle == null) {
                    return;
                }
                f3333c = bundle.getString("com.google.app.id");
                f3334d = bundle.getInt("com.google.android.gms.version");
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("MetadataValueReader", "This should never happen.", e2);
            }
        }
    }
}
